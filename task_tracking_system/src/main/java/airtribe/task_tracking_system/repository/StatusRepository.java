package airtribe.task_tracking_system.repository;

import airtribe.task_tracking_system.entity.Status;
import airtribe.task_tracking_system.enums.StatusEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StatusRepository extends JpaRepository<Status, Long> {

    List<Status> findByStatusCodeIn(List<StatusEnum> statusCodes);


}
