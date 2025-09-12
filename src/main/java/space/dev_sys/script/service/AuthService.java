package space.dev_sys.script.service;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import space.dev_sys.script.infra.CustomIllegalArgumentException;
import space.dev_sys.script.instance.KeysInstance;
import space.dev_sys.script.model.AuthContentModel;
import space.dev_sys.script.model.KeyModel;
import space.dev_sys.script.model.response.ResponseModel;

import space.dev_sys.script.service.json.JsonService;
import space.dev_sys.script.service.security.EncryptService;
import space.dev_sys.script.utils.UTILS;

@Service
public class
AuthService {
    String ANSI_RESET = "\u001B[0m";
    String ANSI_RED = "\u001B[31m";

    @Autowired
    MakeCodeService makeCodeService;
    @Autowired
    KeysInstance keysInstance;
    @Autowired
    JsonService jsonService;
    @Autowired
    EncryptService encryptService;

    public ResponseModel authenticationProcess(String keyBase64, String content, HttpServletRequest request)  {
        String key = UTILS.decodeBase64(keyBase64);

        KeyModel keyModel = keysInstance.getKeyModel(key);

        if(keyModel == null){
            UTILS.printAlertConsole("KEY not valid. sending fake Code.");
            return makeCodeService.makeFakeCode();
        }

        if(keyModel.getConfirmedPc() != null) {
            if(keyModel.getConfirmedPc()) {
                String decodedContent = encryptService.decrypt(content, keyModel.getEncrypt_key());
                AuthContentModel authContentModel = jsonService.makeAuthContentModel(decodedContent);

                printAuthVerification(keyModel, authContentModel, request);

                checkList(authContentModel, keyModel);

            }else{
                printAuthVerification(keyModel, new AuthContentModel(), request);

            }
        }

        return makeCodeService.getResponseCodeAsModel(keyModel);
    }

    private void checkList(AuthContentModel authContentModel, KeyModel keyModel) {

        if(keyModel.getConfirmedPc()){
            boolean notMach = true;

            for(String checkMac : keyModel.getMac()){
                if (authContentModel.getMac().contains(checkMac)) {
                    notMach = false;
                    break;
                }
            }

            if (notMach) {
                UTILS.printAlertConsole("Mac not match. Returning ERROR 400");
                throw new CustomIllegalArgumentException("", HttpStatus.BAD_REQUEST);
            }
        }
    }

    private void printAuthVerification(KeyModel keyModel,AuthContentModel authContentModel, HttpServletRequest request){
        String clientIp = request.getHeader("CF-Connecting-IP");
        String userAgent = request.getHeader("User-Agent");

        StringBuilder out = new StringBuilder();

        out.append("Type: ").append(ANSI_RED).append("Auth *").append(ANSI_RESET)
                .append("\n")
                .append("FromIP: ").append(clientIp)
                .append("\n")
                .append("Agent: ").append(userAgent)
                .append("\n")
                .append("Mac: ").append(authContentModel.getMac())
                .append("\n")
                .append("KeyUser: ").append(keyModel.getUser());

        UTILS.printOkConsole(out.toString());

    }

}
