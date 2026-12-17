package com.itshaala.controller;

import com.itshaala.model.Student;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/students") // top level url mapping
public class StudentController {

    //url : https://ops.itshaala.com/students/101

    @RequestMapping(value = "/{id}")
    public ModelAndView getStudentById(@PathVariable("id") int id) {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("studentById");
        Student student = new Student();
        student.setId(id);
        student.setName("Mayuresh");
        student.setAge(18);
        mv.addObject("studentById", student);
        return mv;
    }


    //url : https://ops.itshaala.com/students?gender=male&enrolled=yes&sort=asc
    @GetMapping
    public ModelAndView getAllStudents(
            @RequestParam("gender") String gender,
            @RequestParam("enrolled") String enrolled,
            @RequestParam("sort") String sort
    ) {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("getAllStudents");

        Student student = new Student();
        student.setId(101);
        student.setName("Mayuresh");
        student.setAge(18);
        mv.addObject("getAllStudents", student);

        mv.addObject("gender", gender);
        mv.addObject("enrolled", enrolled);
        mv.addObject("sort", sort);

        return mv;
    }


    //url : https://ops.itshaala.com/students
    @PostMapping
    public ModelAndView saveStudent(
            @ModelAttribute Student student
    ) {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("saveStudent");
        mv.addObject("saveStudent", student);
        return mv;
    }
}
