package data_cookie.session09bt03.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ThemeController {
    @GetMapping("/")
    public String home(
            @CookieValue(value = "theme", defaultValue = "light") String theme,
            Model model
    ) {
        if (!theme.equals("dark") && !theme.equals("light")) {
            theme = "light";
        }

        model.addAttribute("theme", theme);
        return "home";
    }

    @PostMapping("/change-theme")
    public String changeTheme(
            @RequestParam("theme") String theme,
            HttpServletResponse response
    ) {
        if (!theme.equals("dark") && !theme.equals("light")) {
            theme = "light";
        }

        Cookie cookie = new Cookie("theme", theme);
        cookie.setMaxAge(60 * 60 * 24 * 30);
        cookie.setPath("/");
        cookie.setHttpOnly(true);

        response.addCookie(cookie);

        return "redirect:/";
    }
}
