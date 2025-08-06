package secureUserApp.ExceptionsAdvice;


import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import secureUserApp.ApiResponse.APIResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {



    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<APIResponse> handleUserNotFound(UsernameNotFoundException ex1){
        APIResponse apiResponse1 = new APIResponse(
                null,
                400,
                ex1.getMessage(),
                401,
                false
        );
        return ResponseEntity.ok(apiResponse1);

    }


    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<APIResponse> badCredentials(BadCredentialsException ex2){
        APIResponse apiResponse2 = new APIResponse(
                null,
                400,
                ex2.getMessage(),
                401,
                false
        );
        return ResponseEntity.ok(apiResponse2);
    }

}
