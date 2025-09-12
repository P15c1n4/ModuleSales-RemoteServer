package space.dev_sys.script.model.ultimateScript;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class UltimateModel {

    @JsonProperty("code")
    String code;

    public UltimateModel(String code) {
        this.code = code;
    }

    public UltimateModel() {
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}
