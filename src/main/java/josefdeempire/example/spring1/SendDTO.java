package josefdeempire.example.spring1;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SendDTO {
    @JsonProperty("account_id")
    private int accountId;
    @JsonProperty("send_amount")
    private double sendAmount;
    @JsonProperty("receiver_id")
    private int receiverId;
    SendDTO(int accountId, double sendAmount, int receiverId){
        this.accountId = accountId;
        this.sendAmount = sendAmount;
        this.receiverId = receiverId;
    }

    public int getCustomerId(){return accountId;}
    public void setCustomerId(int accountId){this.accountId = accountId;}

    public double getSendAmount(){return sendAmount;}
    public void setSendAmount(int sendAmount){this.sendAmount = sendAmount;}

    public int getRecipientId(){return receiverId;}
    public void setRecipientId(int receiverId){this.receiverId = receiverId;}
}
