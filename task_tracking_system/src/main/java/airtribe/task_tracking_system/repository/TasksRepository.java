package airtribe.task_tracking_system.repository;

import airtribe.task_tracking_system.entity.Tasks;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TasksRepository extends JpaRepository<Tasks, Long> {

    List<Tasks> findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String title, String description);
}
