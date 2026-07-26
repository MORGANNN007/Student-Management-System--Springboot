package com.example.Student_Management.service;

import com.example.Student_Management.dto.StudentDto;
import com.example.Student_Management.entity.Student;
import com.example.Student_Management.exception.RescourceNotFoundException;
import com.example.Student_Management.repository.StudentRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class StudentServiceImpl implements StudentService{

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getAllStudents() {
           List<Student> students = studentRepository.findAll();

           return students.stream()
                   .map(student -> modelMapper.map(student,StudentDto.class))
                    .collect(Collectors.toList());
    }

    @Override
    public StudentDto getStudentById(Long id) {

        Student student = studentRepository.findById(id)
                          .orElseThrow(()-> new RescourceNotFoundException("Student Not found with id "+ id))  ;
                          return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto createStudent(StudentDto studentDto) {
        Student student = modelMapper.map(studentDto, Student.class);
        Student savedStudent = studentRepository.save(student);
        return modelMapper.map(savedStudent, StudentDto.class);
    }

    @Override
    public StudentDto updateStudent(Long id, StudentDto studentDto) {
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new RescourceNotFoundException("Student Not Found with the id " + id));

        existingStudent.setName(studentDto.getName());
        existingStudent.setAge(studentDto.getAge());
        existingStudent.setEmail(studentDto.getEmail());

        Student updatedStudent = studentRepository.save(existingStudent);

        return modelMapper.map(updatedStudent, StudentDto.class);
    }

    @Override
    public StudentDto partialUpdateStudent(Long id, StudentDto studentDto) {
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new RescourceNotFoundException("Student Not Found With id " + id));

        if (studentDto.getName() != null) {
            existingStudent.setName(studentDto.getName());
        }

        if (studentDto.getAge() != null) {
            existingStudent.setAge(studentDto.getAge());
        }

        if (studentDto.getEmail() != null) {
            existingStudent.setEmail(studentDto.getEmail());
        }

        Student updatedStudent = studentRepository.save(existingStudent);

        return modelMapper.map(updatedStudent, StudentDto.class);
    }

    @Override
    public void deleteStudent(Long id) {
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new RescourceNotFoundException("Student Not Present With Id " + id));

        studentRepository.delete(existingStudent);
    }
}
