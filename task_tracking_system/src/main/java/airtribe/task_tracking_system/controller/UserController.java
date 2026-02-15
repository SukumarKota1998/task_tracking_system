package airtribe.task_tracking_system.controller;

import airtribe.task_tracking_system.bean.ResponseBean;
import airtribe.task_tracking_system.bean.UpdateUserBean;
import airtribe.task_tracking_system.bean.UserInfoBean;
import airtribe.task_tracking_system.service.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@Tag(name = "User API's", description = "APIs related to User details")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/me")
    public ResponseEntity<ResponseBean> getUserDetails() {
        UserInfoBean user = userService.getUserDetails();
        return new ResponseEntity<>(new ResponseBean("User details fetched successfully", user), HttpStatus.OK);
    }

    @PutMapping()
    public ResponseEntity<ResponseBean> updateUserDetails(@RequestBody UpdateUserBean userBean) {
        UserInfoBean user = userService.updateUserDetails(userBean);
        return new ResponseEntity<>(new ResponseBean("User details updated successfully", user), HttpStatus.OK);
    }

}
