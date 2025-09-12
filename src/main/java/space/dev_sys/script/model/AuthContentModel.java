package space.dev_sys.script.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;

public class AuthContentModel {

    @JsonProperty("ultimate")
    String ultimate;
    @JsonProperty("mac")
    ArrayList<String> mac;
    @JsonProperty("cpu")
    String cpu;

    public AuthContentModel() {
    }

    public AuthContentModel(String ultimate, ArrayList<String> mac, String cpu) {
        this.ultimate = ultimate;
        this.mac = mac;
        this.cpu = cpu;
    }

    public String getUltimate() {
        return ultimate;
    }

    public void setUltimate(String ultimate) {
        this.ultimate = ultimate;
    }

    public String getCpu() {
        return cpu;
    }

    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    public ArrayList<String> getMac() {
        return mac;
    }

    public void setMac(ArrayList<String> mac) {
        this.mac = mac;
    }
}
