package josefdeempire.example.spring1;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

public class CustomerController {
    private static final String customerUrl = "http://127.0.0.1:8000/atm/api/customers/";
    private static final RestTemplate restTemplate = new RestTemplate();


    CustomerController(){}

    public static  void allCustomers(){
        CustomerDTO[] response = restTemplate.getForObject(customerUrl, CustomerDTO[].class);
        assert response != null;
        for(CustomerDTO customer : response){
            System.out.println("first_name: " + customer.getFirstName());
            System.out.println("last_name: " + customer.getLastName());
            System.out.println("username: " + customer.getUsername());
            System.out.println("phone_number: " + customer.getPhoneNumber());
            System.out.println("password: " + customer.getPassword());
        }
    }
    public static CustomerDTO getCustomer(int id){
        String getCustomerUrl = customerUrl + id + "/";
        return restTemplate.getForObject(getCustomerUrl, CustomerDTO.class);
    }

    public static void createCustomer(String first_name, String last_name, String username, String phone_number, String password) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        CustomerDTO newCustomer = new CustomerDTO(first_name, last_name, username, phone_number, password);

        // Debug the actual JSON you're sending
        String json = null;
        try {
            ObjectMapper mapper = new ObjectMapper();
            json = mapper.writeValueAsString(newCustomer);
            System.out.println("Sending JSON: " + json);
        } catch (Exception e) {
            e.printStackTrace();
        }
        HttpEntity<String> request = new HttpEntity<>(json, headers);

        ResponseEntity<String> res = restTemplate.postForEntity(customerUrl, request, String.class);
        System.out.println("Response: " + res.getBody());
        System.out.println("Status Code: " + res.getStatusCode());
        System.out.println("Status Text: " + res.getStatusCodeValue());
        System.out.println("Headers: " + res.getHeaders());
        System.out.println("Response Headers: " + res.getHeaders().toString());
        System.out.println("Response Headers Content Type: " + res.getHeaders().getContentType());
        System.out.println("Response Headers Content Length: " + res.getHeaders().getContentLength());
        System.out.println("Response Headers Location: " + res.getHeaders().getLocation());
        System.out.println("Response Headers Date: " + res.getHeaders().getDate());
        System.out.println("Response Headers Last Modified: " + res.getHeaders().getLastModified());
        System.out.println("Response Headers ETag: " + res.getHeaders().getETag());
        System.out.println("Response Headers Cache Control: " + res.getHeaders().getCacheControl());
        System.out.println("Response Headers Content Disposition: " + res.getHeaders().getContentDisposition());

    }

    public static void getCustomer(){
    }

    public static void deleteCustomer(int id){
        String deleteUrl = customerUrl + id + "/";
        restTemplate.delete(deleteUrl);
        System.out.println("Customer deleted.");
    }
}
