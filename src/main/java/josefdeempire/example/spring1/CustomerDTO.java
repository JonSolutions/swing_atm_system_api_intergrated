package josefdeempire.example.spring1;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CustomerDTO {
    @JsonProperty("first_name")
    private  String firstName;
    @JsonProperty("last_name")
    private  String lastName;
    @JsonProperty("username")
    private  String username;
    @JsonProperty("phone_number")
    private  String phoneNumber;
    @JsonProperty("password")
    private  String password;

    // Constructors
    public CustomerDTO() {}

    public CustomerDTO(String firstName, String lastName, String username, String phoneNumber, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.phoneNumber = phoneNumber;
        this.password = password;
    }

    // Getters and Setters
    public  String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {this.firstName = firstName;}

    public  String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public  String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }

    public  String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public  String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
}

