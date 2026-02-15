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
public class TasksBean {

    private Long id;

    private String title;

    private String description;

    private UserInfoBean assignedUser;

    private LocalDateTime dueDate;

    private String status;
}
