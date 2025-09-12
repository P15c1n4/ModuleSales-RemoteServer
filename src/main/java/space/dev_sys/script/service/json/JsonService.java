package space.dev_sys.script.service.json;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import space.dev_sys.script.model.AuthContentModel;
import space.dev_sys.script.model.KeyModel;
import space.dev_sys.script.model.PlayerStatusModel;
import space.dev_sys.script.model.response.InternalJsonModel;
import space.dev_sys.script.model.ultimateScript.UltimateModel;
import space.dev_sys.script.service.AuthService;
import space.dev_sys.script.utils.UTILS;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Optional;


@Service
public class JsonService {
    ObjectMapper mapper = new ObjectMapper();

    @Value("${app.keyPath}")
    private String keyPath;

    //TODO - REFATORAR, (CODIGO LEGADO) NÃO É MAIS NECESSARIO
    @Value("${app.ultNinjaPath}")
    private String ultimateNinjaPath;

    @Value("${app.ultBrawlerPath}")
    private String ultimateBrawlerPath;

    @Value("${app.ultLancerPath}")
    private String ultimateLancerPath;

    @Value("${app.ultValkyriePath}")
    private String ultimateValkyriePath;

    @Value("${app.ultSlayerPath}")
    private String ultimateSlayerPath;

    public UltimateModel loadUltimateModel(String type){
        Optional<UltimateModel> ultimateModelOptional = Optional.empty();

        if(type.equals("ninja")){
            ultimateModelOptional = loadUltimateCodeFromJson(ultimateNinjaPath);
        }
        if(type.equals("brawler")){
            ultimateModelOptional = loadUltimateCodeFromJson(ultimateBrawlerPath);
        }
        if(type.equals("lancer")){
            ultimateModelOptional = loadUltimateCodeFromJson(ultimateLancerPath);
        }
        if(type.equals("valkyrie")){
            ultimateModelOptional = loadUltimateCodeFromJson(ultimateValkyriePath);
        }
        if(type.equals("slayer")){
            ultimateModelOptional = loadUltimateCodeFromJson(ultimateSlayerPath);
        }
        if (ultimateModelOptional.isEmpty()) {
            UTILS.printErrorConsole("Ultimate type not fund to make model: '" + type + "'", null);
            throw new RuntimeException();
        }

        return ultimateModelOptional.get();
    }

    public UltimateModel loadPaidUltimateModelByPath(String path){
        Optional<UltimateModel> ultimateModelOptional = loadUltimateCodeFromJson(path);

        if (ultimateModelOptional.isEmpty()) {
            UTILS.printErrorConsole("Paid Ultimate Path not fund to make model PATH: '" + path + "'", null);
            throw new RuntimeException();
        }

        return ultimateModelOptional.get();
    }

    private Optional<UltimateModel> loadUltimateCodeFromJson(String path){
        UltimateModel ultimateModel;

        try {
            ultimateModel = mapper.readValue(new FileInputStream(path), UltimateModel.class);
        } catch (IOException e) {
            UTILS.printErrorConsole("Error reading ultimate .json: (path): '" + path + "'", e.getMessage());
            throw new RuntimeException();
        }

        return Optional.of(ultimateModel);
    }


    public HashMap<String, KeyModel> loadKeyModel(){
        HashMap<String, KeyModel> keys = new HashMap<>();
        JsonNode keyModelNode;

        try {
            JsonNode keyModelNodeRoot = mapper.readTree(new FileInputStream(keyPath));
            keyModelNode = keyModelNodeRoot.get("keys_v1");

        } catch (IOException e) {
            UTILS.printErrorConsole("Error reading keys.json.", e.getMessage());
            throw new RuntimeException();
        }

        try {
            if(keyModelNode.isEmpty()) {
                UTILS.printErrorConsole("No keys found in path: '" + keyPath + "'", null);
                return keys;
            }

            KeyModel[] keyModels = mapper.treeToValue(keyModelNode, KeyModel[].class);

            for (KeyModel keyModel : keyModels) {
                keys.put(keyModel.getValidate_key(), keyModel);
            }

        }catch (Exception e){
            UTILS.printErrorConsole("Error create hashMap List of keys.json." +e.getMessage(), e.getMessage());
            throw new RuntimeException();
        }

        return keys;
    }

    //TODO - REFATORAR USAR GENERIC (FUNÇÃO DUPLICADA)
    public AuthContentModel makeAuthContentModel(String authContentModelJson) {
        AuthContentModel authContentModel = new AuthContentModel();

        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        mapper.configure(DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT, true);

        try {
            authContentModel = mapper.readValue(authContentModelJson, AuthContentModel.class);

        } catch (Exception e) {
            UTILS.printErrorConsole("Error create AuthContentModel. \nJSON STRING RECEIVED: " + authContentModel, e.getMessage());
        }

        return authContentModel;
    }

    public PlayerStatusModel makePlayerStatusModel(String playersStatusJson) {
        PlayerStatusModel playerStatusModel = new PlayerStatusModel();

        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        mapper.configure(DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT, true);

        try {
            playerStatusModel = mapper.readValue(playersStatusJson, PlayerStatusModel.class);

        } catch (Exception e) {
            UTILS.printErrorConsole("Error create PlayerStatusModel. \nJSON STRING RECEIVED: " + playersStatusJson, e.getMessage());
        }

        return playerStatusModel;
    }


    public String toJson(InternalJsonModel internalJsonModel){
        try {
            return mapper.writeValueAsString(internalJsonModel);

        } catch (JsonProcessingException e) {
            UTILS.printErrorConsole("Error writing makeJsonModel as String.", e.getMessage());
            throw new RuntimeException();
        }
    }
}
