package com.example.Student_Management.controller;

import com.example.Student_Management.dto.StudentDto;
import com.example.Student_Management.service.StudentService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/Students")
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    public ResponseEntity<List<StudentDto>> getAllStudents(){

        List<StudentDto> Studnet =  studentService.getAllStudents();
        return ResponseEntity.ok(Studnet);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable Long id){
        StudentDto student = studentService.getStudentById(id);
        return ResponseEntity.ok(student);
    }

    @PostMapping
    public ResponseEntity<StudentDto> createStudent(@Valid @RequestBody StudentDto studentDto){
        StudentDto savedStudent = studentService.createStudent(studentDto);
        return  new ResponseEntity<>(savedStudent,HttpStatus.CREATED);
    }

    @PutMapping ("/{id}")
    public ResponseEntity<StudentDto>  updateStudent(@PathVariable Long id, @Valid @RequestBody StudentDto studentDto){
        StudentDto updatedStudent = studentService.updateStudent(id, studentDto);
        return ResponseEntity.ok(updatedStudent);
    }

    @PatchMapping ("/{id}")
    public ResponseEntity<StudentDto> partialUpdateStudent(@PathVariable Long id ,  @RequestBody StudentDto studentDto){
        StudentDto updatedStudent = studentService.partialUpdateStudent(id, studentDto);
        return ResponseEntity.ok(updatedStudent);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}
