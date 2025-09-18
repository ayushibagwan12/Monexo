package com.invest_project.services;

import com.invest_project.entites.Nominee;
import com.invest_project.repository.NomineeDao;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NomineeService {
    @Autowired
    private NomineeDao nomineeDao;
    public Nominee addNominee(Nominee nominee) {
        Integer totalShare = nomineeDao.totalSharesByUser(nominee.getUser());
        totalShare = totalShare == null ? 0 : totalShare;

        if (totalShare + nominee.getNomineeShare() > 100) {
            throw new RuntimeException("Total nominee share exceeds 100%");
        }
        return nomineeDao.save(nominee);
    }
}
