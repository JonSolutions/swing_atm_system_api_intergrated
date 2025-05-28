package josefdeempire.example.spring1;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.json.JSONObject;

import java.util.List;

public class LoginController {
    private static final String loginUrl = "http://127.0.0.1:8000/atm/api/token/";
    private static final RestTemplate restTemplate = new RestTemplate();

    LoginController(){}

    public static ResponseEntity<String> Login(String username, String password){
        org.springframework.http.HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        LoginDTO login = new LoginDTO(username, password);
        String json = null;
        try {
            json = new ObjectMapper().writeValueAsString(login);
            System.out.println("JSON: " + json);
        } catch (Exception e) {
            e.printStackTrace();
        }
        HttpEntity<String> request = new HttpEntity<>(json, headers);
        ResponseEntity<String> respo = restTemplate.postForEntity(loginUrl, request, String.class);
        System.out.println("Response: " + respo.getBody());
        System.out.println("Status Code: " + respo.getStatusCode());
        System.out.println("Status Text: " + respo.getStatusCode());
        System.out.println("Headers: " + respo.getHeaders());
        System.out.println("Response Headers: " + respo.getHeaders().toString());
        System.out.println("Response Headers Content Type: " + respo.getHeaders().getContentType());
        System.out.println("Response Headers Content Length: " + respo.getHeaders().getContentLength());
        System.out.println("Response Headers Location: " + respo.getHeaders().getLocation());
        System.out.println("Response Headers Date: " + respo.getHeaders().getDate());
        System.out.println("Response Headers Last Modified: " + respo.getHeaders().getLastModified());
        System.out.println("Response Headers ETag: " + respo.getHeaders().getETag());
        System.out.println("Response Headers Cache Control: " + respo.getHeaders().getCacheControl());
        System.out.println("Response Headers Content Disposition: " + respo.getHeaders().getContentDisposition());
        return respo;
    }
}
