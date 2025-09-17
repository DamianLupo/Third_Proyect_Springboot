package com.spring_exceptions.exceptions.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api/division")
public class Operations {
    @GetMapping
    public String divide(@RequestParam (name = "numerador") String numeradorStr,
    @RequestParam (name = "denominador") String denominadorStr) {
        try {
           int numerador = Integer.parseInt(numeradorStr);
           int denominador = Integer.parseInt(denominadorStr);
           int resultado = numerador / denominador;
           return "Resultado: "+ resultado;
        } catch (ArithmeticException e) {
            throw e;
        }catch(NumberFormatException e){
            throw e;
        }
    }
    
}
@RestController
class Null_P_E {
    @GetMapping("nullvalue")
    public String nullValue() {
        String nullvalue= null;
        nullvalue.length();
        return "Valor nulo";
    }
    
}
