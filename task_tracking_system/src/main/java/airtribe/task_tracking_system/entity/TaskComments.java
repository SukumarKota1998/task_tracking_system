package airtribe.task_tracking_system.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "task_comments")
public class TaskComments {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "task_id")
    private Tasks task;

    private String comment;

    private String attachmentPath;

    @ManyToOne
    @JoinColumn(name = "commented_user_id")
    private Users users;

    private LocalDateTime created;
}
