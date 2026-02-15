package airtribe.task_tracking_system.service;

import airtribe.task_tracking_system.bean.CreateCommentBean;
import airtribe.task_tracking_system.bean.CreateTaskBean;
import airtribe.task_tracking_system.bean.TasksBean;
import airtribe.task_tracking_system.bean.UserInfoBean;
import airtribe.task_tracking_system.constants.CommonConstants;
import airtribe.task_tracking_system.entity.Status;
import airtribe.task_tracking_system.entity.TaskComments;
import airtribe.task_tracking_system.entity.Tasks;
import airtribe.task_tracking_system.entity.Users;
import airtribe.task_tracking_system.enums.StatusEnum;
import airtribe.task_tracking_system.repository.StatusRepository;
import airtribe.task_tracking_system.repository.TasksRepository;
import airtribe.task_tracking_system.repository.UsersRepository;
import airtribe.task_tracking_system.utils.CommonUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class TasksService {

    @Autowired
    private TasksRepository tasksRepository;

    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private StatusRepository statusRepository;

    public TasksBean createTask(CreateTaskBean bean) {
        Optional<Users> userOptional = usersRepository.findByEmailIdAndActiveTrue(bean.getAssignedUserEmailId());
        Optional<Status> statusOptional = statusRepository.findById(CommonConstants.STATUS_IDS.CREATED);

        if (userOptional.isPresent() && statusOptional.isPresent()) {
            Users assignedUser = userOptional.get();
            Tasks task = new Tasks();
            task.setTitle(bean.getTitle());
            task.setDescription(bean.getDescription());
            task.setDueDate(bean.getDueDate());
            task.setUser(assignedUser);
            task.setStatus(statusOptional.get());
            task.setActive(CommonConstants.TRUE);
            return convertToTasksBean(tasksRepository.save(task));
        }

        if (userOptional.isEmpty()) {
            throw new RuntimeException("Assigned user not found with email: " + bean.getAssignedUserEmailId());
        }

        throw new RuntimeException("Status was not found for id: " + CommonConstants.STATUS_IDS.CREATED);

    }

    private TasksBean convertToTasksBean(Tasks task) {
        TasksBean tasksBean = new TasksBean();
        tasksBean.setId(task.getId());
        tasksBean.setTitle(task.getTitle());
        tasksBean.setDescription(task.getDescription());
        tasksBean.setDueDate(task.getDueDate());
        tasksBean.setAssignedUser(getUserInfoBean(task.getUser()));
        tasksBean.setStatus(task.getStatus().getName());
        return tasksBean;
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

    public List<TasksBean> getAllTasksByStatus(List<StatusEnum> statusEnums) {
        List<Status> statuses = statusRepository.findByStatusCodeIn(statusEnums);

        if (statuses.isEmpty()) {
            throw new RuntimeException("No statuses found for the provided status enums");
        }

        List<TasksBean> tasks = new ArrayList<>();
        for (Status status : statuses) {
            for (Tasks task : status.getTasks()) {
                TasksBean tasksBean = new TasksBean();
                tasksBean.setStatus(status.getName());
                tasksBean.setTitle(task.getTitle());
                tasksBean.setDescription(task.getDescription());
                tasksBean.setDueDate(task.getDueDate());
                tasksBean.setAssignedUser(getUserInfoBean(task.getUser()));
                tasks.add(tasksBean);
            }
        }
        return tasks;
    }

    @Transactional
    public void markTaskAsComplete(Long taskId) {
        Optional<Tasks> taskOptional = tasksRepository.findById(taskId);

        if (taskOptional.isPresent()) {
            Tasks task = taskOptional.get();
            Optional<Status> completedStatusOptional = statusRepository.findById(CommonConstants.STATUS_IDS.COMPLETED);

            if (completedStatusOptional.isPresent()) {
                task.setStatus(completedStatusOptional.get());
                return;
            }
            throw new RuntimeException("Completed status not found");
        }
        throw new RuntimeException("Task not found with id: " + taskId);
    }

    public List<TasksBean> getAllTasksByTitleOrDescription(String title, String description) {
        List<Tasks> tasks = tasksRepository.findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
                title, description);
        List<TasksBean> tasksBeans = new ArrayList<>();
        for (Tasks task : tasks) {
            tasksBeans.add(convertToTasksBean(task));
        }
        return tasksBeans;
    }

    public void createComment(CreateCommentBean commentBean) throws Exception {
        Users user = CommonUtils.getLoggedInUserDetails();
        Tasks task = tasksRepository.findById(commentBean.getTaskId())
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + commentBean.getTaskId()));

        TaskComments taskComments = new TaskComments();
        taskComments.setTask(task);
        taskComments.setComment(commentBean.getComment());
        if (Objects.nonNull(commentBean.getFileName()) && Objects.nonNull(commentBean.getBase64FileData())) {
            String filePath = CommonUtils.saveFileInLocal(commentBean.getFileName(), commentBean.getBase64FileData());
            taskComments.setAttachmentPath(filePath);
        }
        taskComments.setCreated(LocalDateTime.now(ZoneOffset.UTC));
        taskComments.setUsers(user);
    }
}
