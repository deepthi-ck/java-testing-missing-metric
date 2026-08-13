package com.testable.javatesting.repository;

import com.testable.javatesting.model.TaskItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;

public interface TaskItemRepository extends JpaRepository<TaskItem, Long> {

    @Query("select t from TaskItem t join fetch t.project where t.project.id = :projectId")
    List<TaskItem> findByProjectIdWithProject(@Param("projectId") Long projectId);

    @Query("select t from TaskItem t join fetch t.project where t.project.id in :projectIds")
    List<TaskItem> findByProjectIdInWithProject(@Param("projectIds") Collection<Long> projectIds);
}
