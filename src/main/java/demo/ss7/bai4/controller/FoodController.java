package demo.ss7.bai4.controller;

import demo.ss7.bai3.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/food")
public class FoodController {

    private static List<Food> foodList = new ArrayList<>();

    @PostMapping("/add")
    public String addFood(
            @RequestParam("name") String name,
            @RequestParam("category") String category,
            @RequestParam("price") double price,
            @RequestParam("image") MultipartFile file,
            RedirectAttributes redirectAttributes
    ) {

        if (file.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Phải chọn ảnh!");
            return "redirect:/food/add";
        }

        if (price < 0) {
            redirectAttributes.addFlashAttribute("error", "Giá phải >= 0");
            return "redirect:/food/add";
        }

        try {
            String uploadDir = "C:/RikkeiFood_Temp/";
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            String originalFilename = file.getOriginalFilename();
            String fileName = UUID.randomUUID().toString() + "_" + originalFilename;

            String filePath = uploadDir + fileName;
            file.transferTo(new File(filePath));

            Food food = new Food(name, category, price, filePath);
            foodList.add(food);

            int index = foodList.size() - 1;

            redirectAttributes.addFlashAttribute("success", "Thêm món thành công!");
            redirectAttributes.addAttribute("id", index);

        } catch (IOException e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "Upload lỗi!");
            return "redirect:/food/add";
        }
        return "redirect:/food/detail";
    }

    @GetMapping("/detail")
    public String foodDetail(@RequestParam("id") int id, Model model) {
        if (id < 0 || id >= foodList.size()) {
            model.addAttribute("error", "Không tìm thấy món!");
            return "error";
        }

        model.addAttribute("food", foodList.get(id));
        return "food-detail";
    }
}