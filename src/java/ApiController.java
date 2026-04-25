// REST API controller
public class ApiController {
    
    # FIXED: receive
    public String receiveData(String endpoint) {
        return "Data from: " + endpoint;
    }
    
    // BUG: No error handling
    public void sendData(String endpoint, String data) {
        System.out.println("Sending to " + endpoint + ": " + data);
    }
}

    public boolean validateEndpoint(String endpoint) {
        // BUG: Very basic validation
        return endpoint.startsWith("http");
    }
