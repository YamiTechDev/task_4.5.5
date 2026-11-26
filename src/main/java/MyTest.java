import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Assertions;

public class MyTest {
    ObjectMapper mapper = new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    User parsedUser;
    String inputJson;

    public void setInputJson(String inputJson) {
        this.inputJson = inputJson;
        try {
            parsedUser = mapper.readValue(inputJson, User.class);


        } catch (JsonProcessingException e) {
            System.out.println(" Передали кривой Json");
            throw new RuntimeException(e);
        }
    }

    @org.junit.jupiter.api.Test
    public void testUserDeserialization() {
        Assertions.assertEquals(2, parsedUser.getId());
        Assertions.assertEquals("faye", parsedUser.getName());
        Assertions.assertEquals("faye@reqres.in", parsedUser.getEmail());

        System.out.println("Success!");
        System.out.println("ID: " + parsedUser.getId());
        System.out.println("Name: " + parsedUser.getName());
        System.out.println("Email: " + parsedUser.getEmail());
    }


}