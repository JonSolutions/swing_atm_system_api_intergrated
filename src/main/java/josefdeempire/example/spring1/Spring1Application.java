package josefdeempire.example.spring1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;

import static josefdeempire.example.spring1.CustomerController.*;
import static josefdeempire.example.spring1.CustomerDTO.*;
import static josefdeempire.example.spring1.DepositController.createDeposit;
import static josefdeempire.example.spring1.LoginController.Login;
import static josefdeempire.example.spring1.SendController.createSend;
import static josefdeempire.example.spring1.WithdrawController.createWithdraw;


@SpringBootApplication
public class Spring1Application {
    public static void main(String[] args) {
//        SpringApplication.run(Spring1Application.class, args);
//        allCustomers();
//        createCustomer("joseph", "joseph", "springspring12", "12345678", "12345678");
////        deleteCustomer(1);
//        createDeposit(2, 1000);
//        Login("admin", "admin");
//        createWithdraw(2, 100);
//        createSend(2, 100.0, 2);
    }
}
