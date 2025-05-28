package josefdeempire.example.spring1;

import com.fasterxml.jackson.annotation.JsonProperty;

public class WithdrawDTO {
    @JsonProperty("account_id")
    private int accountId;
    @JsonProperty("withdraw_amount")
    private double withdrawAmount;
    WithdrawDTO(int accountId, double withdrawAmount){
        this.accountId = accountId;
        this.withdrawAmount = withdrawAmount;
    }

    public int getCustomerId(){return accountId;}
    public void setCustomerId(int accountId){this.accountId = accountId;}

    public double getWithdrawAmount(){return withdrawAmount;}
    public void setWithdrawAmount(int withdrawAmount){this.withdrawAmount = withdrawAmount;}
}
