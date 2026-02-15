package airtribe.task_tracking_system.service;

import airtribe.task_tracking_system.bean.UpdateUserBean;
import airtribe.task_tracking_system.bean.UserInfoBean;
import airtribe.task_tracking_system.entity.Users;
import airtribe.task_tracking_system.exceptions.ResourceNotFoundException;
import airtribe.task_tracking_system.repository.UsersRepository;
import airtribe.task_tracking_system.utils.TokenUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UsersRepository usersRepository;

    public UserInfoBean getUserDetails() {
        String email = TokenUtils.getEmailIdFromToken();

        Optional<Users> userOptional = usersRepository.findByEmailIdAndActiveTrue(email);

        if (userOptional.isPresent()) {
            return getUserInfoBean(userOptional.get());
        }

        throw new ResourceNotFoundException("User not found with email: " + email);
    }

    private UserInfoBean getUserInfoBean(Users user) {
        UserInfoBean userInfoBean = new UserInfoBean();
        userInfoBean.setFirstName(user.getFirstName());
        userInfoBean.setLastName(user.getLastName());
        userInfoBean.setDisplayName(user.getDisplayName());
        userInfoBean.setEmailId(user.getEmailId());
        userInfoBean.setContactNumber(user.getContactNumber());
        userInfoBean.setAddress(user.getAddress());
        userInfoBean.setRole(user.getRole());
        return userInfoBean;
    }

    @Transactional
    public UserInfoBean updateUserDetails(UpdateUserBean userBean) {
        String email = TokenUtils.getEmailIdFromToken();

        Optional<Users> userOptional = usersRepository.findByEmailIdAndActiveTrue(email);

        if (userOptional.isPresent()) {
            Users user = userOptional.get();
            user.setFirstName(userBean.getFirstName());
            user.setLastName(userBean.getLastName());
            user.setDisplayName(userBean.getFirstName() + " " + userBean.getLastName());
            user.setContactNumber(userBean.getContactNumber());
            user.setAddress(userBean.getAddress());
            return getUserInfoBean(user);
        }

        throw new ResourceNotFoundException("User not found with email: " + email);
    }
}
