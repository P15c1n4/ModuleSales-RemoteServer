package space.dev_sys.script.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import space.dev_sys.script.instance.UltimatesInstance;
import space.dev_sys.script.model.KeyModel;
import space.dev_sys.script.model.response.InternalJsonModel;
import space.dev_sys.script.model.response.ResponseModel;
import space.dev_sys.script.model.ultimateScript.UltimateModel;
import space.dev_sys.script.service.json.JsonService;
import space.dev_sys.script.service.security.EncryptService;

@Service
public class MakeCodeService {
    final String FAKE_RANDOM_KEY = "c62ee4fdf31b46d3b581d7a72f7e632156080034adb5cb1d3a90f3bfd05c196a";

    @Autowired
    EncryptService encryptService;
    @Autowired
    JsonService jsonService;
    @Autowired
    UltimatesInstance ultimatesInstance;

    public ResponseModel makeFakeCode(){
        return makeResponseModel(encryptService.makeFakeCode(), 1, FAKE_RANDOM_KEY);
    }

    public ResponseModel getResponseCodeAsModel(KeyModel keyModel){
        UltimateModel ultimateModel;

        if (keyModel.getConfirmed()) {
            ultimateModel = ultimatesInstance.getPaidUltimateModel(keyModel.getValidate_key());

        }else{
            ultimateModel = ultimatesInstance.getUltimateModel(keyModel.getType());

        }

        return makeResponseModel(ultimateModel.getCode(), keyModel.getPunished(), keyModel.getEncrypt_key());
    }

    public ResponseModel getSimpleValidationAsModel(KeyModel keyModel){
        return makeResponseModel("", keyModel.getPunished(), keyModel.getEncrypt_key());
    }

    private ResponseModel makeResponseModel(String code, int punished, String key) {
        InternalJsonModel internalJsonModel = new InternalJsonModel(code, punished);

        String internalJsonString = jsonService.toJson(internalJsonModel);
        String encryptedResponse = encryptService.encrypt(internalJsonString, key);

        return new ResponseModel(encryptedResponse);
    }

}
