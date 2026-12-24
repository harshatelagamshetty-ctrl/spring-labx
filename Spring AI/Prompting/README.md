# Spring AI – Prompting Methods

This project demonstrates two ways of providing prompts to an LLM using Spring AI and `ChatClient`.

## 1. Structured Prompting using SystemMessage and UserMessage

Spring AI allows us to create structured prompts using different message types.

- **SystemMessage:** Defines the AI's role, behaviour and instructions.
- **UserMessage:** Contains the actual query or request from the user.
- **Prompt:** Combines multiple messages into a single prompt.

### Example

```java
Message systemMessage = new SystemMessage(
    "You are an expert Java programming tutor."
);

Message userMessage = new UserMessage(
    "Explain Dependency Injection in Spring Boot."
);

Prompt prompt = new Prompt(List.of(systemMessage, userMessage));

return chatClient.prompt(prompt)
        .call()
        .content();
```

## 2. External Prompting using PromptTemplate

Spring AI allows us to store prompts in external `.st` files instead of hardcoding them inside Java classes.

**File location:**

`src/main/resources/prompts/recipe.st`

### Example recipe.st

```text
You are an expert chef.

Suggest a recipe using the following ingredient: {ingredient}

Provide the recipe name, ingredients, preparation time
and step-by-step cooking instructions.
```

### Java Implementation

```java
@Value("classpath:/prompts/recipe.st")
public Resource resource;

@GetMapping("/external-prompt-file")
public String externalPromptFile(@RequestParam String ingredient) {

    PromptTemplate promptTemplate = new PromptTemplate(resource);

    Prompt prompt = promptTemplate.create(
        Map.of("ingredient", ingredient)
    );

    return chatClient.prompt(prompt)
            .call()
            .content();
}
```

### How it works

1. Loads the external prompt file using `Resource`.
2. `PromptTemplate` processes the prompt.
3. `Map.of()` supplies dynamic values for placeholders.
4. `create()` generates the final Prompt.
5. `ChatClient` sends the prompt to the LLM.

<img width="1197" height="833" alt="image" src="https://github.com/user-attachments/assets/fbb20c50-fcfa-46ce-b30a-f138e94088af" />


## Key Takeaway

| Approach | Purpose |
|---|---|
| SystemMessage + UserMessage | Creates structured prompts using different message roles. |
| PromptTemplate | Creates reusable prompts with dynamic placeholders. |

Both approaches allow us to communicate with LLMs through Spring AI's `ChatClient`.
