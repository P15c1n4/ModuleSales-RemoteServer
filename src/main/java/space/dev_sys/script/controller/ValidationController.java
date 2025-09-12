package space.dev_sys.script.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import space.dev_sys.script.dto.SimpleCheckDto;
import space.dev_sys.script.instance.KeysInstance;
import space.dev_sys.script.model.KeyModel;
import space.dev_sys.script.model.response.ResponseModel;
import space.dev_sys.script.service.ValidationService;

@RestController
public class ValidationController {

    @Autowired
    ValidationService validationService;
    @Autowired
    KeysInstance keysInstance;

    @PostMapping("/api/v1/check")
    public ResponseEntity<ResponseModel> simpleCheck(@Valid @RequestBody SimpleCheckDto simpleCheckDto, HttpServletRequest request) {
        String clientIp = request.getHeader("CF-Connecting-IP");
        String userAgent = request.getHeader("User-Agent");

        KeyModel keyModel = keysInstance.getKeyModelByBase64(simpleCheckDto.key());
        ResponseModel responseModel = validationService.simpleCheckProcess(simpleCheckDto.content(), keyModel, clientIp, userAgent);

        return ResponseEntity.ok(responseModel);
    }
}
