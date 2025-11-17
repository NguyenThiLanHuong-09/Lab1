package poly.edu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class LoginController {
//Link: http://localhost:8080/
    @RequestMapping("/login/{action}")
    public String login(Model model, @PathVariable("action") String action) {
        String title = switch (action) {
            case "form" -> "Đăng nhập";
            case "success" -> "Đăng nhập thành công";
            case "failure" -> "Sai thông tin đăng nhập";
            case "exit" -> "Đăng xuất thành công";
            default -> "Lỗi truy cập";
        };

        model.addAttribute("message", title);

        if (action.equals("form")) {
            return "login";
        }

        return "page";
    }
}