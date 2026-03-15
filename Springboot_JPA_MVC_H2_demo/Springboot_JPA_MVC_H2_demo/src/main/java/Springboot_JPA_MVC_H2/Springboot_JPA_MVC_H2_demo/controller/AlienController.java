package Springboot_JPA_MVC_H2.Springboot_JPA_MVC_H2_demo.controller;

import Springboot_JPA_MVC_H2.Springboot_JPA_MVC_H2_demo.dao.AlienRepo;
import Springboot_JPA_MVC_H2.Springboot_JPA_MVC_H2_demo.model.Alien;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import java.util.List;

import java.util.List;
import java.util.Optional;

@RestController
public class AlienController {
    @Autowired
    AlienRepo alienRepo;
    @RequestMapping("/")
    public String index(){

        return "index.html";
    }

    @RequestMapping("/addAlien")
    public ModelAndView addAlien(Alien alien){
        ModelAndView mv=new ModelAndView("addAlien");
        alienRepo.save(alien);
        System.out.println(alien);
        mv.addObject("alien",alien);
        return mv;
    }

    @RequestMapping("/getAlien")
    public ModelAndView getAlien(@RequestParam int aid){
        ModelAndView mv=new ModelAndView("getAlien");
        Alien alien=alienRepo.findById(aid).orElse(new Alien());
        System.out.println(alienRepo.findBytech("Java"));
        System.out.println(alienRepo.findByAidGreaterThan(aid));
        System.out.println(alienRepo.findbyTechSorted("Java"));
        mv.addObject("alien",alien);
        return mv;

    }
    @PostMapping(path="/addAliens")
    public Alien addAliens(@RequestBody Alien alien){
        alienRepo.save(alien);
        return alien;
    }

    @RequestMapping(path = "/aliens")

    public List<Alien> aliens(){
        return alienRepo.findAll();
    }

    @RequestMapping(path="/aliens/{aid}")

    public Optional<Alien> getAlienById(@PathVariable("aid") int aid){
        return alienRepo.findById(aid);
    }

    @RequestMapping("/deleteAlien")
    public ModelAndView deleteAlien(@RequestParam int aid){
        ModelAndView mv=new ModelAndView("deleteAlien");
        alienRepo.deleteById(aid);
        Iterable<Alien> alien=alienRepo.findAll();

        mv.addObject("aid",aid);
        mv.addObject("alien",alien);
        return mv;

    }

    @DeleteMapping(path="/deleteAliens/{aid}")
    public String deleteAliens(@PathVariable int aid){

        alienRepo.deleteById(aid);
        return "Deleted";
    }




}
