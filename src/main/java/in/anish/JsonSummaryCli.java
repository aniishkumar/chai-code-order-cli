package in.anish;
import java.util.Map;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
public class JsonSummaryCli {
    public static void main(String[] args) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        Map<String,Object> summary = Map.of(
             "course","Backend engineering",
                "platform","udemy",
                "lesson" , 500
        );

        String json= objectMapper.writeValueAsString(summary);
        System.out.println(json);
    }
}


