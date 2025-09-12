package space.dev_sys.script.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;

@JsonIgnoreProperties(ignoreUnknown = true)
public class KeyModel {
    @JsonProperty("user")
    String user;
    @JsonProperty("type")
    String type;
    @JsonProperty("end")
    Long end;
    @JsonProperty("confirmed")
    Boolean confirmed;
    @JsonProperty("account")
    ArrayList<String> account;
    @JsonProperty("confirmed_pc")
    Boolean confirmedPc;
    @JsonProperty("mac")
    ArrayList<String> mac;
    @JsonProperty("black_list_name")
    ArrayList<String> blackList;
    @JsonProperty("black_list_acc")
    ArrayList<String> black_listAcc;
    @JsonProperty("validate_key")
    String validate_key;
    @JsonProperty("encrypt_key")
    String encrypt_key;
    @JsonProperty("punished")
    Integer punished;
    @JsonProperty("path")
    String path;

    public KeyModel() {
    }

    public KeyModel(String user, String type, Long end, Boolean confirmed, ArrayList<String> account, Boolean confirmedPc, ArrayList<String> mac, ArrayList<String> blackList, ArrayList<String> black_listAcc, String validate_key, String encrypt_key, Integer punished, String path) {
        this.user = user;
        this.type = type;
        this.end = end;
        this.confirmed = confirmed;
        this.account = account;
        this.confirmedPc = confirmedPc;
        this.mac = mac;
        this.blackList = blackList;
        this.black_listAcc = black_listAcc;
        this.validate_key = validate_key;
        this.encrypt_key = encrypt_key;
        this.punished = punished;
        this.path = path;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Long getEnd() {
        return end;
    }

    public void setEnd(Long end) {
        this.end = end;
    }

    public Boolean getConfirmed() {
        return confirmed;
    }

    public void setConfirmed(Boolean confirmed) {
        this.confirmed = confirmed;
    }

    public ArrayList<String> getAccount() {
        return account;
    }

    public void setAccount(ArrayList<String> account) {
        this.account = account;
    }

    public ArrayList<String> getBlackList() {
        return blackList;
    }

    public void setBlackList(ArrayList<String> blackList) {
        this.blackList = blackList;
    }

    public ArrayList<String> getBlack_listAcc() {
        return black_listAcc;
    }

    public void setBlack_listAcc(ArrayList<String> black_listAcc) {
        this.black_listAcc = black_listAcc;
    }

    public String getValidate_key() {
        return validate_key;
    }

    public void setValidate_key(String validate_key) {
        this.validate_key = validate_key;
    }

    public String getEncrypt_key() {
        return encrypt_key;
    }

    public void setEncrypt_key(String encrypt_key) {
        this.encrypt_key = encrypt_key;
    }

    public Integer getPunished() {
        return punished;
    }

    public void setPunished(Integer punished) {
        this.punished = punished;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public Boolean getConfirmedPc() {
        return confirmedPc;
    }

    public void setConfirmedPc(Boolean confirmedPc) {
        this.confirmedPc = confirmedPc;
    }

    public ArrayList<String> getMac() {
        return mac;
    }

    public void setMac(ArrayList<String> mac) {
        this.mac = mac;
    }
}