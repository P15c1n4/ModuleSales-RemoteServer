package space.dev_sys.script.instance;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;
import space.dev_sys.script.model.KeyModel;
import space.dev_sys.script.model.ultimateScript.UltimateModel;
import space.dev_sys.script.service.json.JsonService;
import space.dev_sys.script.utils.UTILS;

import java.util.HashMap;

@Component
@DependsOn("keysInstance")
public class UltimatesInstance {
    UltimateModel ultimateNinjaModel;
    UltimateModel ultimateBrawlerModel;
    UltimateModel ultimateLancerModel;
    UltimateModel ultimateValkyrieModel;
    UltimateModel ultimateSlayerModel;

    HashMap<String, UltimateModel> paidUltimates;

    @Autowired
    JsonService jsonService;
    @Autowired
    KeysInstance keysInstance;

    public UltimatesInstance() {
    }

    @PostConstruct
    public void init() {
        reload();
    }

    public UltimateModel getPaidUltimateModel(String key) {
        return paidUltimates.get(key);
    }

    //TODO - REFATORAR, (CODIGO LEGADO) NÃO É MAIS NECESSARIO
    public UltimateModel getUltimateModel(String type) {
        String invalidTypeMsg = "Ultimate model TYPE: '"+ type +"' not found, return empty UltimateModel from UltimatesInstance!";

        if(type == null){
            UTILS.printAlertConsole(invalidTypeMsg);
            return new UltimateModel();
        }

        switch (type) {
            case "ninja":
                return ultimateNinjaModel;

            case "brawler":
                return ultimateBrawlerModel;

            case "lancer":
                return ultimateLancerModel;

            case "valkyrie":
                return ultimateValkyrieModel;

            case "slayer":
                return ultimateSlayerModel;

            default:
                UTILS.printAlertConsole(invalidTypeMsg);
                return new UltimateModel();
        }

    }

    public void reload(){
        loadGenericUltimates();
        loadPaidUltimates();
        UTILS.printOkConsole("Reloaded Ultimates models!");
    }

    //TODO - REFATORAR, (CODIGO LEGADO) NÃO É MAIS NECESSARIO
    private void loadGenericUltimates(){
        ultimateNinjaModel = jsonService.loadUltimateModel("ninja");
        ultimateBrawlerModel = jsonService.loadUltimateModel("brawler");
        ultimateLancerModel = jsonService.loadUltimateModel("lancer");
        ultimateValkyrieModel = jsonService.loadUltimateModel("valkyrie");
        ultimateSlayerModel = jsonService.loadUltimateModel("slayer");

    }

    private void loadPaidUltimates(){
        HashMap<String, UltimateModel> newPaidUltimates = new HashMap<>();

        for (KeyModel keyModel : keysInstance.getKeys().values()){
            String path = keyModel.getPath();

            if(path.isEmpty()){
                continue;
            }

            newPaidUltimates.put(keyModel.getValidate_key(), jsonService.loadPaidUltimateModelByPath(path));
        }

        paidUltimates = newPaidUltimates;
    }
}
