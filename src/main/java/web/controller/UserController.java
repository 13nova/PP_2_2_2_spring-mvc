package web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import web.model.User;
import web.service.UserService;

@Controller
@RequestMapping("/users") // Базовый путь для всех методов в этом контроллере
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // 1. Показать всех пользователей (READ)
    @GetMapping()
    public String showAllUsers(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "users"; // Имя HTML файла users.html
    }

    // 2. Показать форму для создания (CREATE - часть 1)
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("user", new User());
        return "user-form";
    }

    // 3. Показать форму для редактирования (UPDATE - часть 1)
    @GetMapping("/edit")
    public String showEditForm(@RequestParam("id") Long id, Model model) {
        model.addAttribute("user", userService.getUserById(id));
        return "user-form";
    }

    // 4. Сохранить пользователя (CREATE/UPDATE - часть 2)
    @PostMapping("/save")
    public String saveUser(@RequestParam(value = "id", required = false) Long id,
                           @RequestParam("name") String name,
                           @RequestParam("email") String email,
                           @RequestParam("age") int age) {
        User user = new User(id, name, email, age);
        userService.saveUser(user);
        return "redirect:/users"; // После сохранения возвращаемся к списку
    }

    // 5. Удалить пользователя (DELETE)
    @PostMapping("/delete")
    public String deleteUser(@RequestParam("id") Long id) {
        userService.deleteUser(id);
        return "redirect:/users";
    }
}
