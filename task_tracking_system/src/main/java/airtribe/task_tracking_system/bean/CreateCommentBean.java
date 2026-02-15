package airtribe.task_tracking_system.bean;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateCommentBean {
    private Long taskId;

    private String comment;

    private String fileName;

    private String base64FileData;
}
