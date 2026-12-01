import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

public class CreateUserRequest {
    private String name;
    private String job;

    public String getName() {
        return name;
    }

    public String getJob() {
        return job;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setJob(String job) {
        this.job = job;
    }

    public static String buildRequestBody(String name, String job) throws JsonProcessingException {
        CreateUserRequest worker = new CreateUserRequest();
        worker.setName(name);
        worker.setJob(job);
        ObjectMapper mapper = new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        String jsonWorker = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(worker);
        return jsonWorker;
    }

    public static void main(String[] args) throws JsonProcessingException {
        System.out.println(buildRequestBody("Vasya", "Codding"));


    }
}

