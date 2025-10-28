package com.shreesolar.repository;

import com.shreesolar.entity.Project;
import com.shreesolar.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    List<Project> findByCustomer(User customer);
    List<Project> findByAssignedStaff(User staff);
}

