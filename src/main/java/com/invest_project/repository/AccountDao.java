package com.invest_project.repository;

import com.invest_project.entites.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountDao extends JpaRepository<Account,Integer> {


}
