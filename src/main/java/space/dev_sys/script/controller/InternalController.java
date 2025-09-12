package space.dev_sys.script.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import space.dev_sys.script.instance.KeysInstance;
import space.dev_sys.script.instance.UltimatesInstance;

import java.util.Locale;

@Controller
public class InternalController {

    @Autowired
    UltimatesInstance ultimatesInstance;
    @Autowired
    KeysInstance keysInstance;

    @GetMapping("/")
    public void  home(Locale locale, HttpServletResponse httpServletResponse) {
        String URL = "https://sys-dev.space/en";

        if (locale.getLanguage().equals("pt")) {
            URL = "https://sys-dev.space/pt";
        }

        httpServletResponse.setHeader("Location", URL);
        httpServletResponse.setStatus(302);
    }

    @GetMapping("/pt")
    public String  homePt(){
        return "home_pt";
    }

    @GetMapping("/en")
    public String  homeEn() {
        return "home_en";
    }

    @GetMapping("/ultimate-reload")
    public ResponseEntity<String> ultimateReload(HttpServletRequest request){
        String clientIp = request.getRemoteAddr();

        if(!(clientIp.equals("127.0.0.1") || clientIp.equals("192.168.15.2"))){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("FORBIDDEN ( ͡° ͜ʖ ͡°)");
        }

        ultimatesInstance.reload();
        return ResponseEntity.ok("Ultimate Reloaded (¬‿¬)");
    }

    @GetMapping("/key-reload")
    public ResponseEntity<String> keyReload(HttpServletRequest request){
        String clientIp = request.getRemoteAddr();

        if(!(clientIp.equals("127.0.0.1") || clientIp.equals("192.168.15.2"))){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("FORBIDDEN ( ͡° ͜ʖ ͡°)");
        }

        keysInstance.reload();
        return ResponseEntity.ok("Keys Reloaded (¬‿¬)");
    }

    @GetMapping("/reload")
    public ResponseEntity<String> fullReload(HttpServletRequest request){
        String clientIp = request.getRemoteAddr();

        if(!(clientIp.equals("127.0.0.1") || clientIp.equals("192.168.15.2"))){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("FORBIDDEN ( ͡° ͜ʖ ͡°)");
        }

        keysInstance.reload();
        ultimatesInstance.reload();
        return ResponseEntity.ok("Keys/Ultimates Reloaded (¬‿¬)");
    }

}
