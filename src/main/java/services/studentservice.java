/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;

import com.aya.springbootapp.Repositories.StudentRepository;
import com.aya.springbootapp.models.Student;
import java.util.List;

/**
 *
 * @author islam-bilisim
 */
public class studentservice {
    private final StudentRepository repo;

    public studentservice(StudentRepository repo) {
        this.repo = repo;
    }
   public List<Student> getAll(){
      return repo.findAll();
       
   }
   public Student getbyId(int id){
       return repo.findById(id).orElse(null);
   }
    public Student save(Student s){
        return repo.save(s);
    }
    public void delete (int id){
        repo.deleteById(id);
    }
}
