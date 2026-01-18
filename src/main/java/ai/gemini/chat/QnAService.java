package ai.gemini.chat;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Service
public class QnAService {
    //Access API KEY and URL
    @Value("${gemini.api.key}")
    private String GEMINI_API_KEY;
    @Value("${gemini.api.url}")
    private String GEMINI_URL;

    private final WebClient webClient;
    public QnAService() {
        this.webClient = WebClient.builder().build();
    }

    public String getAnswer(String question) {

        //Contruct request payload
        Map<String,Object> requestBody = Map.of(
                "contents", new Object[]
                        {
                        Map.of("parts",new Object[]
                                {
                                Map.of("text",question)
                                })
                        }
        );
        //API call
            String response = webClient.post().uri(GEMINI_URL+GEMINI_API_KEY)
            .header("Content-Type","application/json")
            .bodyValue(requestBody).retrieve()
            .bodyToMono(String.class)
            .block();
        //Return response
        return response;
    }
}
