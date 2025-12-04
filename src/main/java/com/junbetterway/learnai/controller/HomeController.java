package com.junbetterway.learnai.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * @author junbetterway
 */
@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "/index";
    }

}
