package com.studyplanner.repository;
import com.studyplanner.model.Task;
import com.studyplanner.model.user;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUser(user user);
}