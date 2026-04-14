package demo.ss7.bai5.controller;

import demo.ss7.bai5.model.Combo;
import org.codehaus.groovy.tools.shell.IO;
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
@RequestMapping("/combo")
public class ComboController {
    private static List<Combo> comboList = new ArrayList<>();

    @PostMapping("/add")
    public String addCombo(
            @RequestParam("name") String name,
            @RequestParam(value = "items", required = false) List<String> items,
            @RequestParam("banner")MultipartFile file,
            Model model
            ) {
        if(items == null || items.size() < 2) {
            model.addAttribute("error", "Combo phải 2 món trở lên");
            return "combo-add";
        }
        if(file.isEmpty()) {
            model.addAttribute("error", "Không có upload banner");
            return "combo-add";
        }

        try {
            String uploadDir = "C:/RikkeiFood_Temp/";
            File dir = new File(uploadDir);
            if(!dir.exists()) dir.mkdir();

            String filePath = uploadDir + System.currentTimeMillis() + "_" + file.getOriginalFilename();
            file.transferTo(new File(filePath));

            Combo combo = new Combo(name, items, filePath);
            comboList.add(combo);

            System.out.println("Tạo combo thành công!");
        } catch (IOException e) {
            e.printStackTrace();
            model.addAttribute("error", "Lỗi upload");
            return "combo-add";
        }
        return "redirect:/combo/add";
    }
}
