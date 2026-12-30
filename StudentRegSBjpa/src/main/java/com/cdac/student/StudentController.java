package com.cdac.student;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class StudentController {
	
	@Autowired
	private StudentDAO dao;
	
	
	@GetMapping("/")
	public String loginPage()
	{
		return "login";
	}
	
	@PostMapping("/login")
	public String login(@RequestParam String username, @RequestParam String password, Model model)
	{
		if(username.equals("admin") && password.equals("admin"))
		{
			return "redirect:/save";
		}
		
		model.addAttribute("error","Invalid Credentials !!");
		
		return "login";
	}
	
	
	@GetMapping("/search")
	public String searchPage()
	{
	    return "search";
	}

	@PostMapping("/search")
	public String searchStudent(@RequestParam int id, Model model)
	{
	    Student s = dao.getStudentById(id);

	    if(s != null)
	    {
	        model.addAttribute("student", s);
	    }
	    else
	    {
	        model.addAttribute("msg", "Student Not Found !!");
	    }

	    return "search";
	}
	
	@GetMapping("/save")
	public String home()
	{
		return "index";
	}
	
	@PostMapping("/save")
	public String saveStudent(Student s, Model model)
	{
		int result = dao.insertStudent(s);
		
		if (result > 0)
		{
			model.addAttribute("msg", "Student Registered Successfully !");
		}
		
		else
			
		{
			model.addAttribute("msg","Student Registration Failed !!");
		}
		
		return "success";
	}
	
	
	@GetMapping("/view")
	public String viewStudents(Model model)
	{
		List<Student> students = dao.getAllStudents();
		
		model.addAttribute("students",students);
		
		return "view";
	}

}
