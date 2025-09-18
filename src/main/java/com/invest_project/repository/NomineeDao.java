package com.invest_project.repository;

import com.invest_project.entites.Nominee;
import com.invest_project.entites.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface NomineeDao extends JpaRepository<Nominee,Integer> {
    @Query("SELECT COALESCE(SUM(n.nomineeShare), 0) " +
            "FROM Nominee n WHERE n.user = :user")
    Integer totalSharesByUser(@Param("user") User user);
}
