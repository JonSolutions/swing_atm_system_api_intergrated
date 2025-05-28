package josefdeempire.example.spring1;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import static com.josef.LoginFrame.accessToken;
import static com.josef.LoginFrame.currentUser_id;

public class AccountController {
    private static final String accountUrl = "http://127.0.0.1:8000/atm/api/accounts/";
    private static final RestTemplate restTemplate = new RestTemplate();
    public static int currentAccountId;
    public static double currentAccountBalance;
    AccountController(){}

    public static AccountDTO getAccountBalance(int account_id){
            String getCustomerUrl = accountUrl + account_id + "/";
            return restTemplate.getForObject(getCustomerUrl, AccountDTO.class);
    }

    public static void getAccountIdBalance(){
        // Set headers with Bearer token
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + accessToken);

        HttpEntity<String> entity = new HttpEntity<>(headers);

        // Make GET request
        ResponseEntity<String> response = restTemplate.exchange(
                accountUrl,
                HttpMethod.GET,
                entity,
                String.class
        );

        String responseBody = response.getBody();
        System.out.println("Response: " + response.getBody());
        JSONArray jsonArray = new JSONArray(responseBody);
        JSONObject matchedAccount = null;

        for (int i = 0; i < jsonArray.length(); i++) {
            JSONObject account = jsonArray.getJSONObject(i);
            if (account.getInt("customer_id") == currentUser_id) {
                matchedAccount = account;
                break;
            }
        }

        if (matchedAccount != null) {
            currentAccountBalance = matchedAccount.getDouble("account_amount");
            currentAccountId = matchedAccount.getInt("id");
            // Use balance or pass to GUI
        } else {
            System.out.println("No account found for user ID: " + currentUser_id);
//
//            JSONObject firstAccount = jsonArray.getJSONObject(currentUser_id);
//        currentAccountId = firstAccount.getInt("id");
//        currentAccountBalance = firstAccount.getDouble("account_amount");
//        System.out.println("Current Account ID: " + currentAccountId);
        // Print response (you can parse JSON with org.json or Jackson)
    }
  }
}
