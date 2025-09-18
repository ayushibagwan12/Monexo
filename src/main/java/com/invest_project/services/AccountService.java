package com.invest_project.services;

import com.invest_project.entites.Account;
import com.invest_project.repository.AccountDao;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountService {
    @Autowired
    private AccountDao accountDao;


    public  Account addAccount(Account account) {
        return accountDao.save(account);
    }

}
