package demo.ss7.bai1.controller;

import demo.ss7.bai1.model.RestaurantProfile;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RestaurantController {
    @PostMapping("/merchant/update-profile")
    public String updateProfile(RestaurantProfile profile) {
        System.out.println("Tên quán " + profile.getName());
        return "success";
    }
}
