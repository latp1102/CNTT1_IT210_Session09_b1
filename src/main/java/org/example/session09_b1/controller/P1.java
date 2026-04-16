package org.example.session09_b1.controller;

public class P1 {
    // HttpServletRequest chỉ sống trong 1 request duy nhất
    // Khi redirect:
    //Server trả HTTP 302 Redirect
    //Browser gửi request mới
    //HttpServletRequest cũ bị hủy
    // request.getAttribute("myCart") ở /checkout luôn = null.
}
