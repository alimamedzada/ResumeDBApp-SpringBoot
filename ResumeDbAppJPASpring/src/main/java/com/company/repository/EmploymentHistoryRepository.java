/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.repository;

import com.company.entity.EmploymentHistory;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Asus
 */
public interface EmploymentHistoryRepository extends JpaRepository<EmploymentHistory, Integer> {
        List<EmploymentHistory> findByUserId(Integer userId);

}
