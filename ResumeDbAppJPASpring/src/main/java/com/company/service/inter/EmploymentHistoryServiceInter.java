/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.service.inter;

import com.company.entity.EmploymentHistory;
import java.util.List;

/**
 *
 * @author Asus
 */
public interface EmploymentHistoryServiceInter {

    List<EmploymentHistory> getAllByUserId(Integer userId);

    boolean addEmploymentHistory(EmploymentHistory emp);

    boolean updateEmploymentHistory(EmploymentHistory emp);

    boolean removeEmploymentHistory(Integer id);
}
