package com.example.studentmanagement.controller;


import com.example.studentmanagement.MarkDTO;
import com.example.studentmanagement.enitity.Mark;
import com.example.studentmanagement.service.MarkService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:5173")

@RestController
@RequestMapping("/marks")
@RequiredArgsConstructor
public class MarkController {

    private final MarkService markService;

    // single
    @PostMapping("/{studentId}")
    public Mark addMark(@PathVariable Long studentId,
                        @RequestBody Mark mark) {
        return markService.addMark(studentId, mark);
    }

    // ✅ bulk insert
    @PostMapping("/bulk/{studentId}")
    public List<Mark> addMultiple(@PathVariable Long studentId,
                                  @RequestBody List<MarkDTO> dtos) {
        return markService.addMultipleMarks(studentId, dtos);
    }

    @GetMapping("/student/{studentId}")
    public List<Mark> getMarks(@PathVariable Long studentId) {
        return markService.getStudentMarks(studentId);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        markService.deleteMark(id);
    }
}