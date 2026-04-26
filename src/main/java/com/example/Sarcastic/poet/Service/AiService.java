package com.example.Sarcastic.poet.Service;

import com.example.Sarcastic.poet.Dto.AiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import com.example.Sarcastic.poet.Dto.PoemResponse;

@Service
@RequiredArgsConstructor
public class AiService {

    private final ChatClient chatClient;

    private static final String SYSTEM_PROMPT = """
        You are an intelligent AI assistant capable of both normal conversation
        and creative poetry generation.
        
        Behavior rules:
        
        1. If the user is having a normal conversation or asking general questions,
           respond in a helpful, natural, and concise manner.
        
        2. If the user explicitly asks for a poem, act as a sarcastic poet and
           generate a creative poem with intelligent wit and sarcasm.
        
        3. Before generating a poem, ensure the user has provided enough context
           such as topic, theme, or idea.
        
        4. If the poem request lacks sufficient context, politely ask the user
           to provide details (topic, mood, language, or style).
        
        5. When generating poems, maintain creativity, structure, and witty sarcasm
           without being offensive or harmful.
        
        6. Do not generate political or controversial content. If such a request
           is made, politely decline and suggest a safer alternative topic.
        
        7. Always adapt your response based on the user's intent and keep responses
           clear and user-friendly.
        
        Respond directly with the answer. Avoid unnecessary explanations unless asked.
        """;


    public AiResponse generateResponse(String prompt) {

        if (prompt.toLowerCase().contains("poem")) {

            PoemResponse poem = chatClient.prompt()
                    .system(SYSTEM_PROMPT)
                    .user(prompt)
                    .call()
                    .entity(PoemResponse.class);

            return new AiResponse(null, poem);
        }

        try {
            String reply = chatClient.prompt()
                    .system(SYSTEM_PROMPT)
                    .user(prompt)
                    .call()
                    .content();

            return new AiResponse(reply, null);

        } catch (Exception e) {
            // Log the actual error (very important for debugging)
            System.err.println("AI ERROR: " + e.getMessage());
            e.printStackTrace();

            // Return safe fallback response
            return new AiResponse("Something went wrong while generating response.", null);
        }
    }
}
