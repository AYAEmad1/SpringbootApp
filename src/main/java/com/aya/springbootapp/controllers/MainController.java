/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aya.springbootapp.controllers;
import com.aya.springbootapp.Repositories.StudentRepository;
import com.aya.springbootapp.models.Student;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author islam-bilisim
 */
@RestController
public class MainController {

    @Autowired
    StudentRepository studentRepository;

    @RequestMapping("/")
    public String Index() {
        return String.format("%s", "JPA using Spring Boot");
    }

    @RequestMapping("/showAll")
    public String showAll() {
        List<Student> students = studentRepository.findAll();
        String str = "";
        for (Student s : students) {
            str += s.toString() + "<br>";
        }

        return str;

    }
    @PostMapping("/stusents")
    public Student addStudent(@RequestBody Student student){
        return studentRepository.save(student);
    }
    @GetMapping("/students/{id}")
    public Student getStudent(@PathVariable int id){
        return studentRepository.findById(id).orElse(null);
    }
    @PutMapping("/students/{id}")
    public Student updatStudent(@PathVariable int id,@RequestBody Student student){
        student.setId(id);
        return studentRepository.save(student);
    }
    @DeleteMapping("/students/{id}")
    public String deletedstudent(@PathVariable int id){
        studentRepository.deleteById(id);
        return"student deleted with id"+id;
    }
}
