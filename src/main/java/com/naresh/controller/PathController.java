package com.naresh.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@Controller
public class PathController {
	//http://localhost:8484/SubbuTechTalkApp/getInfo/Kishore/PythonFullStack
		@GetMapping("/getInfo/{name}/{course}")
		public String getSomeInfo(@PathVariable("name")String n,@PathVariable("course")String c,Model model) {
			String info="Hello "+n+" I hope you are learning this "+c+" course";
			model.addAttribute("msg", info);
			return "home";
		}
}
