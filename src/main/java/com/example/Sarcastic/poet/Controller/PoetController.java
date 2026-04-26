package com.example.Sarcastic.poet.Controller;



import com.example.Sarcastic.poet.Dto.AiResponse;
import com.example.Sarcastic.poet.Dto.PoemResponse;
import com.example.Sarcastic.poet.Service.AiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/poem")
@RequiredArgsConstructor
public class PoetController {

    private final AiService aiService;

    @PostMapping(
            consumes = MediaType.TEXT_PLAIN_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public AiResponse generate(@RequestBody String prompt) {
        System.out.println("Prompt: "+prompt);
        AiResponse response = aiService.generateResponse(prompt);
        System.out.println("Response:"+response);
        return response;
    }
}
