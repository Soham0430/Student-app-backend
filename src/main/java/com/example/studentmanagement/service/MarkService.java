package com.example.studentmanagement.service;

import com.example.studentmanagement.MarkDTO;
import com.example.studentmanagement.enitity.Mark;
import com.example.studentmanagement.enitity.Student;
import com.example.studentmanagement.exceptionalhandling.ResourceNotFoundException;
import com.example.studentmanagement.repository.MarkRepository;
import com.example.studentmanagement.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MarkService {

    private final MarkRepository markRepository;
    private final StudentRepository studentRepository;

    // single mark
    public Mark addMark(Long studentId, Mark mark) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found with id: " + studentId));
        mark.setStudent(student);
        return markRepository.save(mark);
    }

    // ✅ bulk marks
    public List<Mark> addMultipleMarks(Long studentId, List<MarkDTO> dtos) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found with id: " + studentId));
        List<Mark> marks = dtos.stream().map(dto -> {
            Mark m = new Mark();
            m.setSubject(dto.getSubject());
            m.setScore(dto.getScore());
            m.setStudent(student);
            return m;
        }).collect(Collectors.toList());

        return markRepository.saveAll(marks);
    }

    public List<Mark> getStudentMarks(Long studentId) {
        return markRepository.findByStudentId(studentId);
    }

    public void deleteMark(Long id) {
        markRepository.deleteById(id);
    }
}