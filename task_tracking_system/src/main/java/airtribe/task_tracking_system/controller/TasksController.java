package airtribe.task_tracking_system.controller;

import airtribe.task_tracking_system.bean.CreateCommentBean;
import airtribe.task_tracking_system.bean.CreateTaskBean;
import airtribe.task_tracking_system.bean.ResponseBean;
import airtribe.task_tracking_system.bean.TasksBean;
import airtribe.task_tracking_system.enums.StatusEnum;
import airtribe.task_tracking_system.service.TasksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TasksController {

    @Autowired
    private TasksService tasksService;

    @PostMapping()
    public ResponseEntity<ResponseBean> createNewTask(@RequestBody CreateTaskBean createTaskBean) {
        TasksBean newTask = tasksService.createTask(createTaskBean);
        return ResponseEntity.ok(new ResponseBean("Task created successfully", newTask));
    }

    @GetMapping("/me")
    public ResponseEntity<ResponseBean> getMyTasks(@RequestParam(name = "Status", required = false) List<StatusEnum> statusEnums) {
        List<TasksBean> tasks = tasksService.getAllTasksByStatus(statusEnums);
        return ResponseEntity.ok(new ResponseBean("Fetched tasks successfully", tasks));
    }

    @PutMapping("/{taskId}/mark-complete")
    public ResponseEntity<ResponseBean> markTaskAsComplete(@PathVariable Long taskId) {
        tasksService.markTaskAsComplete(taskId);
        return ResponseEntity.ok(new ResponseBean("Task marked as complete successfully", null));
    }

    @GetMapping()
    public ResponseEntity<ResponseBean> getTasksByTitleOrDescription(@RequestParam("title") String title,
                                                                     @RequestParam("description") String description) {
        List<TasksBean> tasks = tasksService.getAllTasksByTitleOrDescription(title, description);
        return ResponseEntity.ok(new ResponseBean("Fetched tasks successfully", tasks));
    }

    @PostMapping("/comment")
    public ResponseEntity<ResponseBean> comment(@RequestBody CreateCommentBean commentBean) throws Exception{
        tasksService.createComment(commentBean);
        return ResponseEntity.ok(new ResponseBean("Task created successfully", null));
    }
}
