package demo.ss7.bai3.controller;

import demo.ss7.bai3.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/food")
public class FoodController {
    private static List<Food> foodList = new ArrayList<>();

    @PostMapping("/add")
    public String addFood(
            @RequestParam("name") String name,
            @RequestParam("category") String category,
            @RequestParam("price") double price,
            @RequestParam("image")MultipartFile file,
            Model model
            ) {
        if(file.isEmpty()) {
            model.addAttribute("error", "Ảnh không được rỗng");
            return "food-add";
        }
        String originalFilename = file.getOriginalFilename();
        String extention = originalFilename.substring(originalFilename.lastIndexOf(".")).toLowerCase();

        if(!(extention.equals(".jpg") || extention.equals(".png") || extention.equals(".jpeg"))) {
            model.addAttribute("error", "File ảnh sai định dạng");
            return "food-add";
        }

        if(price < 0) {
            model.addAttribute("error", "Giá phải > 0");
            return "food-add";
        }
        try {
            String uploadDir = "C:/RikkeiFood_Temp/";
            File dir = new File(uploadDir);
            if(!dir.exists()) dir.mkdir();

            String filePath = uploadDir + System.currentTimeMillis() + "_" + originalFilename;
            file.transferTo(new File(filePath));

            Food food = new Food(name, category, price, filePath);
            foodList.add(food);

            System.out.println("Thêm món thành công!");
        } catch (IOException e) {
            e.printStackTrace();
            model.addAttribute("error", "Upload file thất bại!");
            return "food-add";
        }
        return "redirect:/food/add";
    }
}
