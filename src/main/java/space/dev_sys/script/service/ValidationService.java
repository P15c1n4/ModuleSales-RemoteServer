package space.dev_sys.script.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import space.dev_sys.script.infra.CustomIllegalArgumentException;
import space.dev_sys.script.model.KeyModel;
import space.dev_sys.script.model.PlayerStatusModel;
import space.dev_sys.script.model.response.ResponseModel;
import space.dev_sys.script.service.json.JsonService;
import space.dev_sys.script.service.security.EncryptService;
import space.dev_sys.script.utils.UTILS;

@Service
public class ValidationService {
    String ANSI_RESET = "\u001B[0m";
    String ANSI_YELLOW = "\u001B[33m";

    @Autowired
    MakeCodeService makeCodeService;
    @Autowired
    EncryptService encryptService;
    @Autowired
    JsonService jsonService;

    public ResponseModel simpleCheckProcess(String content, KeyModel keyModel, String clientIp, String userAgent) {

        UTILS.printOkConsole("Type: " + ANSI_YELLOW + "SimpleCheck *" + ANSI_RESET + "\nFromIP: " + clientIp + "\nAgent: " + userAgent);

        if(keyModel == null){
            UTILS.printAlertConsole("Key not found. Returning ERROR 400");
            throw new CustomIllegalArgumentException("", HttpStatus.BAD_REQUEST);
        }

        PlayerStatusModel playerStatusModel = checkPlayerStatusAsModel(content, keyModel.getEncrypt_key());

        UTILS.printPlayerStatusConsole(playerStatusModel.toString());
        checkList(keyModel, playerStatusModel);

        return makeCodeService.getSimpleValidationAsModel(keyModel);
    }

     private PlayerStatusModel checkPlayerStatusAsModel(String playersStatusEncodeBase64, String key) {
        String playerStatusString = encryptService.decrypt(playersStatusEncodeBase64, key);

        return jsonService.makePlayerStatusModel(playerStatusString);
    }

    private void checkList(KeyModel keyModel, PlayerStatusModel playerStatusModel){
        if(keyModel.getConfirmed()){
            if (playerStatusModel.getAccount() == null) {
                UTILS.printAlertConsole("Account not found. Returning ERROR 400");
                throw new CustomIllegalArgumentException("", HttpStatus.BAD_REQUEST);
            }

            if(!keyModel.getAccount().contains(playerStatusModel.getAccount())){
                UTILS.printAlertConsole("Account not matched. Returning ERROR 400");
                throw new CustomIllegalArgumentException("", HttpStatus.BAD_REQUEST);
            }
        }

       if(keyModel.getConfirmedPc()){
           boolean notMach = true;

            if (playerStatusModel.getMac() == null) {
                UTILS.printAlertConsole("Mac not found. Returning ERROR 400");
                throw new CustomIllegalArgumentException("", HttpStatus.BAD_REQUEST);
            }

           for(String checkMac : keyModel.getMac()){
               if (playerStatusModel.getMac().contains(checkMac)) {
                   notMach = false;
                   break;
               }
           }

           if (notMach) {
               UTILS.printAlertConsole("Mac not match. Returning ERROR 400");
               throw new CustomIllegalArgumentException("", HttpStatus.BAD_REQUEST);
           }
        }

        if (keyModel.getEnd() <= System.currentTimeMillis() && keyModel.getEnd() != 0L){
            UTILS.printAlertConsole("Key expired. Returning ERROR 403");
            throw new CustomIllegalArgumentException("", HttpStatus.FORBIDDEN);
        }

        if (keyModel.getBlack_listAcc().contains(playerStatusModel.getAccount())) {
            UTILS.printAlertConsole("Account in black list. Returning ERROR 403");
            throw new CustomIllegalArgumentException("", HttpStatus.FORBIDDEN);
        }

        if (keyModel.getBlackList().contains(playerStatusModel.getName())) {
            UTILS.printAlertConsole("Character in black list. Returning ERROR 403");
            throw new CustomIllegalArgumentException("", HttpStatus.FORBIDDEN);
        }

    }

}
