package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/student")
public class StudentController {
    ArrayList <Student> students=new ArrayList<>();
    @PostMapping("/add")
    public ApiResponse add(@RequestBody Student student) {
        students.add(student);
        return new ApiResponse("Student added successfully") ;
    }
    @GetMapping("/get")
    public ArrayList<Student>getStudents(){
        return students;
    }
    @PutMapping("/update/{index}")
    public ApiResponse update(@PathVariable int index, @RequestBody Student student) {
        students.set(index, student);
        return new ApiResponse("Student updated successfully");
    }
    @DeleteMapping("/delete/{index}")
    public String delete (@PathVariable int index){
        students.remove(index);
        return "Deleted DOne";

    }
    @GetMapping("/honors")
    public ArrayList<Student> getHonorsStudents() {
        ArrayList<Student> honors = new ArrayList<>();
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getGPA() >= 4.5) {
                honors.add(students.get(i));
            }
        }
        return honors;
    }
    @GetMapping("/above-average")
    public ArrayList<Student> getAboveAverage() {
        double sum = 0;
        for (int i = 0; i < students.size(); i++) {
            sum = sum + students.get(i).getGPA();
        }
        double average = sum / students.size();
        ArrayList<Student> aboveAverage = new ArrayList<>();
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getGPA() > average) {
                aboveAverage.add(students.get(i));
            }
        }
        return aboveAverage;
    }


}
