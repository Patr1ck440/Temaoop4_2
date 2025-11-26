package ro.emanuel.controller;

import java.sql.SQLException;
import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import ro.emanuel.dao.DulapDAO;

import ro.emanuel.pojo.Dulap;

@Controller
public class DulapController {
	
	@GetMapping("/dulap")
	public ModelAndView detaliiDulap(int id) throws ClassNotFoundException, SQLException {
		ModelMap map = new ModelMap();
		Dulap dbdulap = DulapDAO.getDulapById(id);
		
		if(dbdulap != null) {
			map.put( "dulap" , dbdulap );
			return new ModelAndView("dulap", map);
		}
		
		map.put("errMsg", "Dulap cu id " + id + " nu a fost gasita");
		
		
		return new ModelAndView("error", map);
	}
	
	
	@GetMapping("/all")
	public ModelAndView allDulap() throws ClassNotFoundException, SQLException {
		ModelMap map = new ModelMap();
		ArrayList<Dulap> mese=DulapDAO.getAll();
		
		map.put("listaDulap", mese);
		
		return new ModelAndView("listadulap", map);
	}
	
	@GetMapping("/create")
	public ModelAndView createMese(Model model) {
		Dulap m = new Dulap();
		model.addAttribute("obj", m);
		
		return new ModelAndView("create", "model", model);
	}
	
	@PostMapping("/create")
	public ModelAndView createMese(@ModelAttribute Dulap x) throws ClassNotFoundException, SQLException {
		//operatia de save
		
		DulapDAO.create(x);
			
		return new ModelAndView("redirect:/all");
	}
	}
