package utilities;

import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class GetJsonTestData {

    private GetJsonTestData() {
    }

    public static Map<String, Integer> getExpectedSlideData() {

        try {
            Map<String, Integer> slideData =new LinkedHashMap<>();
            ObjectMapper mapper = new ObjectMapper();
            InputStream inputStream =GetJsonTestData.class.getClassLoader().getResourceAsStream("testdata/slides.json");
            JsonNode rootNode =mapper.readTree(inputStream);
            JsonNode titles =rootNode.get("slideTitles");
            JsonNode durations =rootNode.get("slideDurations");
            for (int i = 0; i < titles.size(); i++) {
                slideData.put(titles.get(i).asText(),durations.get(i).asInt());
            }
            return slideData;
        } catch (Exception exception) {
            throw new RuntimeException(
                    "Failed to load slides.json",exception);
        }
    }
}