/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.service.impl;

import com.company.entity.EmploymentHistory;
import com.company.repository.EmploymentHistoryRepository;
import com.company.service.inter.EmploymentHistoryServiceInter;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Asus
 */
@Service
@Transactional
public class EmploymentHistoryServiceImpl implements EmploymentHistoryServiceInter {

    @Autowired
    private EmploymentHistoryRepository employmentHistoryRepository;

    @Override
    public List<EmploymentHistory> getAllByUserId(Integer userId) {
        return employmentHistoryRepository.findByUserId(userId);
    }

    @Override
    public boolean addEmploymentHistory(EmploymentHistory emp) {
        employmentHistoryRepository.save(emp);
        return true;
    }

    @Override
    public boolean updateEmploymentHistory(EmploymentHistory emp) {
        if (emp.getId() != null && employmentHistoryRepository.existsById(emp.getId())) {
            employmentHistoryRepository.save(emp);
            return true;
        }
        return false;
    }

    @Override
    public boolean removeEmploymentHistory(Integer id) {
        employmentHistoryRepository.deleteById(id);
        return true;
    }

}
