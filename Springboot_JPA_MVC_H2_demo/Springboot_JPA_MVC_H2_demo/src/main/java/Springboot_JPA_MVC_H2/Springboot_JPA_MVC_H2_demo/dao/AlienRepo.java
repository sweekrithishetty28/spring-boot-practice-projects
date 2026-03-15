package Springboot_JPA_MVC_H2.Springboot_JPA_MVC_H2_demo.dao;

import Springboot_JPA_MVC_H2.Springboot_JPA_MVC_H2_demo.model.Alien;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface AlienRepo extends JpaRepository<Alien,Integer> {
    List<Alien> findBytech(String tech);
    List<Alien> findByAidGreaterThan(int aid);


    @Query("from Alien where tech=?1 order by aname")
    List<Alien> findbyTechSorted(String tech);
}
