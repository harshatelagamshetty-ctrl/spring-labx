package com.SpringAI.demo.rag;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.ai.document.Document;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Citation {
    String title;
    String source;
    String text;
    String score;
    public Citation(Document document){
        String title=document.getMetadata().getOrDefault("title","Unknown").toString();
        String source=document.getMetadata().getOrDefault("source","Unknown").toString();
        String text;
        if(document.getText().toString().length()>200) text=document.getText().toString().substring(0,200)+"...";
        else text=document.getText().toString();
        String score=document.getScore().toString();
        this.title=title;
        this.source=source;
        this.text=text;
        this.score=score;
    }
}
