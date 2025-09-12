package space.dev_sys.script.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PlayerStatusModel {
    @JsonProperty("type")
    String type;
    @JsonProperty("account")
    String account;
    @JsonProperty("mac")
    ArrayList<String> mac;
    @JsonProperty("name")
    String name;
    @JsonProperty("class")
    String userClass;
    @JsonProperty("playerId")
    Integer playerId;
    @JsonProperty("ultimate")
    String ultimate;
    @JsonProperty("dungeon")
    Boolean inDungeon;
    @JsonProperty("zone")
    Integer zone;
    @JsonProperty("cpu")
    String cpu;

    public PlayerStatusModel() {
    }

    public PlayerStatusModel(String type, String account, ArrayList<String> mac, String name, String userClass, Integer playerId, String ultimate, Boolean inDungeon, Integer zone, String cpu) {
        this.type = type;
        this.account = account;
        this.mac = mac;
        this.name = name;
        this.userClass = userClass;
        this.playerId = playerId;
        this.ultimate = ultimate;
        this.inDungeon = inDungeon;
        this.zone = zone;
        this.cpu = cpu;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getAccount() {
        return account;
    }

    public ArrayList<String> getMac() {
        return mac;
    }

    public void setMac(ArrayList<String> mac) {
        this.mac = mac;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUserClass() {
        return userClass;
    }

    public void setUserClass(String userClass) {
        this.userClass = userClass;
    }

    public Integer getPlayerId() {
        return playerId;
    }

    public void setPlayerId(Integer playerId) {
        this.playerId = playerId;
    }

    public String getUltimate() {
        return ultimate;
    }

    public void setUltimate(String ultimate) {
        this.ultimate = ultimate;
    }

    public Boolean getInDungeon() {
        return inDungeon;
    }

    public void setInDungeon(Boolean inDungeon) {
        this.inDungeon = inDungeon;
    }

    public Integer getZone() {
        return zone;
    }

    public void setZone(Integer zone) {
        this.zone = zone;
    }

    public String getCpu() {
        return cpu;
    }

    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    @Override
    public String toString() {
        String ANSI_GREEN = "\u001B[32m";
        String ANSI_RESET = "\u001B[0m";
        String ANSI_YELLOW = "\u001B[33m";
        String ANSI_CYAN   = "\u001B[36m";

        StringBuilder text = new StringBuilder();

        if (type != null && type.equals("Arbiter")) {
            text.append("Type: ").append(ANSI_YELLOW).append(type).append(ANSI_RESET)
                    .append("\n")
                    .append("Account: ").append(account)
                    .append("\n")
                    .append("Mac: ").append(mac)
                    .append("\n")
                    .append("Ultimate: ").append(ANSI_CYAN).append(ultimate).append(ANSI_RESET);

            return text.toString();
        }

        text.append("Type: ").append(ANSI_YELLOW).append(type).append(ANSI_RESET)
                .append("\n")
                .append("Account: ").append(account)
                .append("\n")
                .append("Mac: ").append(mac)
                .append("\n")
                .append("PlayerName: ").append(ANSI_GREEN).append(name).append(ANSI_RESET)
                .append("\n")
                .append("Class: ").append(userClass)
                .append("\n")
                .append("InDungeon: ").append(inDungeon)
                .append("\n")
                .append("ZoneID: ").append(zone)
                .append("\n")
                .append("PlayerID: ").append(playerId)
                .append("\n")
                .append("Ultimate: ").append(ANSI_CYAN).append(ultimate).append(ANSI_RESET)
                .append("\n")
                .append("CPU: ").append(cpu);
        return text.toString();
    }

}
