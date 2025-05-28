package josefdeempire.example.spring1;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DepositDTO {
    @JsonProperty("account_id")
    private int accountId;
    @JsonProperty("deposit_amount")
    private double depositAmount;
    DepositDTO(int accountId, double depositAmount){
        this.accountId = accountId;
        this.depositAmount = depositAmount;
    }

    public int getCustomerId(){return accountId;}
    public void setCustomerId(int accountId){this.accountId = accountId;}

    public double getDepositAmount(){return depositAmount;}
    public void setDepositAmount(int depositAmount){this.depositAmount = depositAmount;}
}
