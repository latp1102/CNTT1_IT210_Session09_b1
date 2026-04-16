package org.example.session09_b1.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CartController {
    @PostMapping("/add-to-cart")
    public String addToCart(@RequestParam("productId") String productId, HttpSession session) {
        List<String> cart = (List<String>) session.getAttribute("myCart");
        if (cart==null){
            cart = new ArrayList<>();
        }
        cart.add(productId);
        session.setAttribute("myCart", cart);
        return "redirect:/checkout";
    }
    @GetMapping("/checkout")
    public String viewCheckout(HttpSession session, Model model) {
        List<String> cart = (List<String>) session.getAttribute("myCart");
        if(cart==null || cart.isEmpty()){
            model.addAttribute("message", "giỏ hàng trống");
        }else {
            model.addAttribute("message", "bạn có"+cart.size()+" sản phẩm");
        }
        return "checkout-page";
    }
}
