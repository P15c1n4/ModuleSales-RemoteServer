package space.dev_sys.script.infra;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalRestExceptionHandler {


    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleAllExceptions(Exception ex) {
        return new ResponseEntity<>("Error", HttpStatus.SERVICE_UNAVAILABLE);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Object> handleIllegalArgumentExceptionExceptions(Exception ex) {
       return new ResponseEntity<>("Error", HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(CustomIllegalArgumentException.class)
    public ResponseEntity<Object> handleCustomHttpException(CustomIllegalArgumentException ex) {
        return new ResponseEntity<>(ex.getMessage(), ex.getStatus());
    }


    //IMPLEMENTAR O SISTEMA ANT FLOOD COM TOO MANY REQUESTS (429)
}
