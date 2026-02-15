package airtribe.task_tracking_system.bean;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UpdateUserBean {
    private String firstName;

    private String lastName;

    private String displayName;

    private String contactNumber;

    private String address;
}
