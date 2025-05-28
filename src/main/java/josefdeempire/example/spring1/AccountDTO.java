package josefdeempire.example.spring1;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AccountDTO {
        @JsonProperty("customer_id")
        private int customerId;
        @JsonProperty("account_amount")
        private double accountAmount;
        AccountDTO(int customerId, double accountAmount){
            this.customerId = customerId;
            this.accountAmount = accountAmount;
        }

        public int getCustomerId(){return customerId;}
        public void setCustomerId(int customerId){this.customerId = customerId;}

        public double getDepositAmount(){return accountAmount;}
        public void setDepositAmount(int accountAmount){this.accountAmount = accountAmount;}


}
