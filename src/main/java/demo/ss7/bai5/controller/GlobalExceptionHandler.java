package demo.ss7.bai5.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;

public class GlobalExceptionHandler {
    @ExceptionHandler(IllegalStateException.class)
    public String handleFileTooLarge(IllegalStateException exception, Model model) {
        if(exception.getMessage() != null && exception.getMessage().contains("exceeds maximum size")) {
            model.addAttribute("error", "File quá lớn.");
            return "error-file";
        }

        model.addAttribute("error", "Lỗi hệ thống");
        return "error";
    }
}
