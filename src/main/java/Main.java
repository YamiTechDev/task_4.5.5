
public class Main {
    public static void main(String[] args) {
        String inputJson = "{\"id\": 2, \"name\": \"faye\",\"email\": {\"email\": \"faye@reqres.in\"} }";

        MyTest test = new MyTest();
        test.setInputJson(inputJson);
        test.testUserDeserialization();
    }
}
