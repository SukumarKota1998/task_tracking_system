package airtribe.task_tracking_system.controller;

import airtribe.task_tracking_system.bean.ResponseBean;
import airtribe.task_tracking_system.bean.UserCreateBean;
import airtribe.task_tracking_system.entity.Users;
import airtribe.task_tracking_system.service.AuthService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@Tag(name = "Authentication API's", description = "APIs related to User Authentication")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ResponseBean> registerUser(@Valid @RequestBody UserCreateBean userBean) {
        Users user = authService.registerUser(userBean);
        return new ResponseEntity<ResponseBean>(
                new ResponseBean("User Created successfully", user), HttpStatus.OK);
    }

    @PostMapping("/logins")
    public ResponseEntity<ResponseBean> login(@RequestParam String emailId,
                                              @RequestParam String password) {
        String token = authService.login(emailId, password);
        return new ResponseEntity<ResponseBean>(
                new ResponseBean("Logged successfully", token), HttpStatus.OK);
    }
}
