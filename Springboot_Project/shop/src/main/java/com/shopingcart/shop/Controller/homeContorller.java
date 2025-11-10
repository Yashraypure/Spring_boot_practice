package com.shopingcart.shop.Controller;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class homeContorller {

    @RequestMapping("/")
    @ResponseBody
    public String greet(){
       return  "welcome";
    }

}
