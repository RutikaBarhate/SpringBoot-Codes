package Fifteen.in.Controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import Fifteen.in.Binding.Student;
import Fifteen.in.Entity.StudentEntity;
import Fifteen.in.Repository.StudentRepository;

import org.springframework.ui.Model;


@Controller
public class StudentController 
{
	@Autowired
	private StudentRepository Repo;
	
	//method to lead student form
	@GetMapping("/") 
	public String loadForm(Model model)
	{
		loadFormData(model);
		
		return "index";
	}


	private void loadFormData(Model model) {
		List<String> courseList = new ArrayList<>();
		courseList.add("Java");
		courseList.add("Dot Net");
		courseList.add("Spring Boot");
		courseList.add("AWS");
		
		List<String> timingList = new ArrayList<>();
		timingList.add("Morning");
		timingList.add("Afternoon");
		timingList.add("Evening");
		
		model.addAttribute("courses", courseList);
		model.addAttribute("timings", timingList);
		
		Student student = new Student();
		model.addAttribute("student", student );
	}
	
	
	//method to save student form data
	
	@PostMapping("/save")
	public String handleSubmit(Student s, Model model)
	{
		System.out.println(s);
		
		StudentEntity entity = new StudentEntity();
		BeanUtils.copyProperties(s, entity);
		entity.setTimings(Arrays.toString(s.getTimings()));
		Repo.save(entity);
		
		model.addAttribute("msg", "Student Saved");
		
		
		
		loadFormData(model);
		
		
		return "index";
	}
	
	//method to display save student data
	
	@GetMapping("/viewStudents")
	public String getStudentsData(Model model) {
		
		// logic to fetch and send students data 
		
		List<StudentEntity> studentsList = Repo.findAll();
		
		model.addAttribute("students", studentsList);
		
		return "data";
	}

}
