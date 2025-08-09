package gt.edu.miumg.semana5;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Samuel
 */

@RestController
@RequestMapping ("/appi/hola_Controlador")
public class hola_Controlador {
    
        @GetMapping 
        public String hello (){
            return "App ok";
        }
    }
   
