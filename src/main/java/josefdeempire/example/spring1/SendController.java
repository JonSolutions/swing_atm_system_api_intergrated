package josefdeempire.example.spring1;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import static com.josef.LoginFrame.accessToken;
import static josefdeempire.example.spring1.AccountController.currentAccountId;


public class SendController {
    private static final String sendUrl = "http://127.0.0.1:8000/atm/api/sends/";
    private static final RestTemplate restTemplate = new RestTemplate();
    SendController(){}

    public static void createSend(double send_amount, int recipient_id){
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + accessToken);

        SendDTO send = new SendDTO(currentAccountId, send_amount, recipient_id);
        String json = null;
        try {
            json = new com.fasterxml.jackson.databind.ObjectMapper().writeValueAsString(send);
            System.out.println("JSON: " + json);
        } catch (Exception e) {
            e.printStackTrace();
        }
        HttpEntity<String> request = new HttpEntity<>(json, headers);
        ResponseEntity<String> respo = restTemplate.postForEntity(sendUrl, request, String.class);
        System.out.println("Response: " + respo.getBody());
        System.out.println("Status Code: " + respo.getStatusCode());
        System.out.println("Status Text: " + respo.getStatusCodeValue());
        System.out.println("Headers: " + respo.getHeaders());
        System.out.println("Response Headers: " + respo.getHeaders().toString());
        System.out.println("Response Headers Content Type: " + respo.getHeaders().getContentType());
        System.out.println("Response Headers Content Length: " + respo.getHeaders().getContentLength());
        System.out.println("Response Headers Location: " + respo.getHeaders().getLocation());
        System.out.println("Response Headers Date: " + respo.getHeaders().getDate());
        System.out.println("Response Headers Last Modified: " + respo.getHeaders().getLastModified());
        System.out.println("Response Headers ETag: " + respo.getHeaders().getETag());
        System.out.println("Response Headers Cache Control: " + respo.getHeaders().getCacheControl());
    }
}
