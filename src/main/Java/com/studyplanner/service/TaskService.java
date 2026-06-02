package com.studyplanner.service;

import com.studyplanner.dto.TaskDTO;
import com.studyplanner.model.Task;
import com.studyplanner.model.user;
import com.studyplanner.repository.TaskRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class TaskService {

    @Autowired
    private TaskRepository repo;

    @Autowired
    private AuthService auth;

    // CREATE TASK
    public Task create(TaskDTO dto) {

        user user = auth.getCurrentUser();

        Task t = new Task();

        t.setTitle(dto.title);
        t.setSubject(dto.subject);
        t.setPriority(dto.priority);
        t.setEstimatedHours(dto.estimatedHours);
        t.setDeadline(dto.deadline);
        t.setStatus("PENDING");
        t.setUser(user);

        return repo.save(t);
    }

    // GET ALL TASKS
    public List<Task> getAll() {

        return repo.findByUser(auth.getCurrentUser());
    }

    // DELETE TASK
    public void delete(Long id) {

        repo.deleteById(id);
    }

    // PRIORITY SCORE
    private int priority(String p) {

        if ("HIGH".equalsIgnoreCase(p)) return 3;

        if ("MEDIUM".equalsIgnoreCase(p)) return 2;

        return 1;
    }

    // GENERATE SMART SCHEDULE
    public Object generate(int hoursPerDay) {

        List<Task> tasks =
                repo.findByUser(auth.getCurrentUser());

        List<Task> pending =
                new ArrayList<>();

        // FILTER PENDING TASKS
        for (Task t : tasks) {

            if ("PENDING".equalsIgnoreCase(t.getStatus())) {

                pending.add(t);
            }
        }

        // NO TASKS
        if (pending.isEmpty()) {

            return Map.of(
                    "message",
                    "No pending tasks available"
            );
        }

        // SORT TASKS
        pending.sort((a, b) -> {

            int p =
                    Integer.compare(
                            priority(b.getPriority()),
                            priority(a.getPriority())
                    );

            if (p != 0) return p;

            return a.getDeadline()
                    .compareTo(b.getDeadline());
        });

        LocalDate today =
                LocalDate.now();

        // REMAINING HOURS
        Map<Task, Integer> remaining =
                new LinkedHashMap<>();

        for (Task t : pending) {

            remaining.put(
                    t,
                    t.getEstimatedHours()
            );
        }

        // FIND LAST DEADLINE
        LocalDate lastDeadline =
                today;

        for (Task t : pending) {

            if (t.getDeadline().isAfter(lastDeadline)) {

                lastDeadline =
                        t.getDeadline();
            }
        }

        // FINAL RESULT
        List<Map<String, Object>> result =
                new ArrayList<>();

        // LOOP DAYS
        for (
                LocalDate date = today;
                !date.isAfter(lastDeadline);
                date = date.plusDays(1)
        ) {

            int freeHours =
                    hoursPerDay;

            // LOOP TASKS
            for (Task t : pending) {

                if (freeHours <= 0) break;

                int left =
                        remaining.get(t);

                // TASK FINISHED
                if (left <= 0) continue;

                // SKIP IF DEADLINE PASSED
                if (date.isAfter(t.getDeadline())) {
                    continue;
                }

                // SPLIT HOURS SMARTLY
                int assign =
                        Math.min(
                                left,
                                Math.max(2, freeHours / 2)
                        );

                // CREATE ROW
                Map<String, Object> row =
                        new HashMap<>();

                row.put("title", t.getTitle());
                row.put("subject", t.getSubject());
                row.put("priority", t.getPriority());
                row.put("date", date.toString());
                row.put("hours", assign);

                result.add(row);

                // UPDATE REMAINING
                remaining.put(
                        t,
                        left - assign
                );

                freeHours -= assign;
            }
        }

        // RETURN GENERATED CALENDAR
        return result;
    }
}