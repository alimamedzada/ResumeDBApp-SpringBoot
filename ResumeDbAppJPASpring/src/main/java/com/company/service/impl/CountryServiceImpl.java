/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.service.impl;

import com.company.entity.Country;
import com.company.repository.CountryRepository;
import com.company.service.inter.CountryServiceInter;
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
public class CountryServiceImpl implements CountryServiceInter {

    @Autowired
    private CountryRepository countryRepository;

    @Override
    public List<Country> getAllCountry() {
        return countryRepository.findAll();
    }

    @Override
    public boolean addCountry(Country c) {
        if (c == null) {
            return false;
        }
        countryRepository.save(c);
        return true;
    }

    @Override
    public boolean removeCountry(Integer id) {
        if (id == null || !countryRepository.existsById(id)) {
            return false;
        }
        countryRepository.deleteById(id);
        return true;
    }

    @Override
    public boolean updateCountry(Country c) {
        if (c.getId() != null && countryRepository.existsById(c.getId())) {
            countryRepository.save(c);
            return true;
        }
        return false;
    }
}
