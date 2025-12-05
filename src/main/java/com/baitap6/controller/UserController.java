package com.baitap6.controller;


import com.baitap6.entity.User;
import com.baitap6.services.Impl.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/admin/users")
public class UserController {
    @Autowired
    private UserService userService;




    @GetMapping
    public String list(@RequestParam(value = "q", required = false) String q,
                       Model model) {
        List<User> userPage;

        if (q != null && !q.isEmpty()) {
            userPage = userService.search(q); // cần viết hàm search
        } else {
            userPage = userService.findAll();
        }

        model.addAttribute("users", userPage);
        model.addAttribute("q", q);

        return "admin/user/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("user", new User());

        return "admin/user/create";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute User user, RedirectAttributes ra) {
        userService.save(user);
//        user.getUsername();
        ra.addFlashAttribute("success", "Lưu user thành công");
        return "redirect:/admin/users";
    }

    @GetMapping("/edit/{username}")
    public String edit(@PathVariable String username, Model model) {
        User user = userService.findById(username).orElse(null);
        model.addAttribute("user", user);
//        model.addAttribute("user", userService.findById(username));

        return "admin/user/edit";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam String username, RedirectAttributes ra) {
        userService.deleteById(username);
        ra.addFlashAttribute("success", "Xóa user thành công");
        return "redirect:/admin/users";
    }

}