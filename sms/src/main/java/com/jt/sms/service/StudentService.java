package com.jt.sms.service;

import java.rmi.StubNotFoundException;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.jt.sms.dto.StudentDTO;
import com.jt.sms.entity.Student;
import com.jt.sms.exception.StudentNotFoundException;
import com.jt.sms.repository.StudentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    
    public List<Student> getStudents(){
        return studentRepository.findAll();
    }

    public Student getStudentById(String id){
        // var existingStudent = studentRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Student not found with id: "+id));

        var existingStudent = studentRepository.findById(id)
            .orElseThrow(() -> new StudentNotFoundException("Student not found with id: "+id));

        return existingStudent;
    }

    public StudentDTO saveStudent(Student newStudent) {
        var savedStudent =  studentRepository.save(newStudent);

        var studentDTO = new StudentDTO();
        BeanUtils.copyProperties(savedStudent, studentDTO);
        
        return studentDTO;
    }

    public void deleteStudentById(String id) {
        var existingStudent = getStudentById(id);
        studentRepository.delete(existingStudent);
    }

    public Student updateStudentById(String studentId, Student student) {
        getStudentById(studentId);
        student.setStudentId(studentId);
        return studentRepository.save(student);
    }

}