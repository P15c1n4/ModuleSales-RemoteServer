package space.dev_sys.script.instance;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import space.dev_sys.script.model.KeyModel;
import space.dev_sys.script.service.json.JsonService;
import space.dev_sys.script.utils.UTILS;

import java.util.HashMap;

@Component
public class KeysInstance {
    HashMap<String, KeyModel> keys;

    @Autowired
    JsonService jsonService;

    @PostConstruct
    public void init() {
        load();
    }

    public KeysInstance() {
    }

    public HashMap<String, KeyModel> getKeys() {
        return keys;
    }

    public KeyModel getKeyModelByBase64(String base64Key) {
        String key = UTILS.decodeBase64(base64Key);

        return getKeyModel(key);
    }

    public KeyModel getKeyModel(String key) {
        return keys.get(key);
    }

    public void reload(){
        load();
    }

    private void load(){
        keys = jsonService.loadKeyModel();
        UTILS.printOkConsole("Reloaded key models!");
    }

}
