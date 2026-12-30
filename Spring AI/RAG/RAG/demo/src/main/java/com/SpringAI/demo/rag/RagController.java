package com.SpringAI.demo.rag;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.*;

@RestController
@RequestMapping("/api/rag")
public class RagController {
    private final VectorStore vectorStore;
    private final ChatClient chatClient;

    public RagController(VectorStore vectorStore, ChatClient.Builder builder) {
        this.vectorStore = vectorStore;
        this.chatClient = builder.build();
    }

    private static final String RAG_PROMPT = """
        You are a helpful assistant. Answer the question using ONLY the information provided \
        in the context below. If the answer is not in the context, say \
        "I don't have that information in my knowledge base."
        Be concise and factual.

        Context:
        ---
        {context}
        ---

        Question: {question}
        """;
    @PostMapping("/ingest")
    @PostConstruct
    public IngestResult ingest() throws IOException {
        PathMatchingResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        Resource[] resources= resolver.getResources("classpath:/rag/*.txt");
        List<Document> documents = new ArrayList<>();
        for (Resource resource : resources) {

            String filename = resource.getFilename();
            String content = resource.getContentAsString(StandardCharsets.UTF_8);
            String source = extractMetaValue(content, "SOURCE");
            String title=extractMetaValue(content, "TITLE");

            String id = UUID.nameUUIDFromBytes(
                    filename.getBytes(StandardCharsets.UTF_8)
            ).toString();
            Document document=Document.builder()
                    .id(id)
                    .text(content)
                    .metadata(
                            Map.of(
                                    "source",source,
                                    "title",title,
                                    "filename",filename
                            )
                    ).build();
            documents.add(document);
        }
        vectorStore.add(documents);
        List<String> titles=new ArrayList<>();
        for(Document document:documents){
            String title= document.getMetadata().get("title").toString();
            titles.add(title);
        }
        return new IngestResult(titles.size(),titles);
    }

    private String extractMetaValue(String content, String prefix) {
        String[] lines = content.split("\n");
        for (String line : lines) {
            if (line.startsWith(prefix)) {
                return line.substring(prefix.length()).trim();
            }
        }
        return "unknown";
    }

    @GetMapping("/search")
    public List<SearchResult> search(
            @RequestParam String query,
            @RequestParam(defaultValue = "4") String topK
    ){
        SearchRequest searchRequest=SearchRequest.builder()
                .topK(Integer.parseInt(topK))
                .query(query).build();
        List<Document>docs= vectorStore.similaritySearch(searchRequest);
        List<SearchResult> results=new ArrayList<>();
        for(Document doc:docs){
            SearchResult searchResult=new SearchResult(doc);
            results.add(searchResult);
        }
        return results;
    }

    @GetMapping("/ask")
    public RagAnswer ask(
            @RequestParam String question,
            @RequestParam(defaultValue = "4") String topK
    ){
        // 1. Retrieve most relevant documents
        List<Document> contextDocs=vectorStore.similaritySearch(
                SearchRequest.builder()
                        .query(question)
                        .topK(Integer.parseInt(topK))
                        .build()
        );

        // 2. Build the context
        String context="";
        for(Document doc:contextDocs){
            String title=doc.getMetadata().get("title").toString();
            context=context+"["+title+"]\n"+doc.getText()+"\n\n----\n\n";
        }
        String finalContext = context;

        // 3. Call the model with grounded prompt
        String answer=chatClient.prompt()
                .user(u->
                        u.text(RAG_PROMPT)
                                .param("context", finalContext)
                                .param("question",question))
                .call()
                .content();

        // 4. Build a citation list and the answer
        List<Citation> citations=new ArrayList<>();
        for(Document doc:contextDocs){
            citations.add(new Citation(doc));
        }
        return new RagAnswer(question,answer,citations);
    }
}
