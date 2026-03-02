/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.service.inter;

import com.company.entity.Country;
import java.util.List;

/**
 *
 * @author Asus
 */
public interface CountryServiceInter {

    public List<Country> getAllCountry();

    public boolean addCountry(Country c);

    public boolean removeCountry(Integer id);

    public boolean updateCountry(Country c);
}
