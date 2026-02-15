package airtribe.task_tracking_system.bean;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserInfoBean {

    private String firstName;

    private String lastName;

    private String DisplayName;

    private String emailId;

    private String contactNumber;

    private String role;

    private String address;

    private Boolean isVerified;

    private Boolean active;

    private LocalDateTime createdAt;
}
