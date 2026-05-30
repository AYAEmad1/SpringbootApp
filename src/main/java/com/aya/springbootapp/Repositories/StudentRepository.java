/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.aya.springbootapp.Repositories;

import org.springframework.data.repository.support.Repositories.*;
import services.*;
import com.aya.springbootapp.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author islam-bilisim
 */
public interface StudentRepository extends JpaRepository<Student , Integer>{
    
}
