package space.dev_sys.script.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import space.dev_sys.script.dto.AuthDto;
import space.dev_sys.script.model.response.ResponseModel;
import space.dev_sys.script.service.AuthService;

@RestController
public class AuthController {

    @Autowired
    AuthService authService;

    @PostMapping("/api/v1/auth")
    public ResponseEntity<ResponseModel> auth(@Valid @RequestBody AuthDto authDto, HttpServletRequest request) {

        return ResponseEntity.ok(authService.authenticationProcess(authDto.key(), authDto.content(), request));
    }
}
