package ra.edu.ex05.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import ra.edu.ex05.model.TourDto;

@Controller
@RequestMapping("/tour")
public class TourController {

    // Endpoint mở trang nhập thông tin tour
    @GetMapping("/create")
    public String showTourCreatePage(Model model) {
        model.addAttribute("tour", new TourDto());
        return "create-tour";
    }

    // Endpoint tiếp nhận dữ liệu gửi từ form
    @PostMapping("/create")
    public String handleTourCreate(
            @Valid @ModelAttribute("tour") TourDto tourDto,
            BindingResult bindingResult) {

        // Giữ người dùng ở lại form nếu có lỗi định dạng hoặc lỗi nghiệp vụ
        if (bindingResult.hasErrors()) {
            return "create-tour"; // Thymeleaf tự hiển thị lại dữ liệu đã nhập
        }

        // Bước lưu dữ liệu xuống CSDL được xử lý ở lớp service/repository
        return "redirect:/tour/success";
    }
}