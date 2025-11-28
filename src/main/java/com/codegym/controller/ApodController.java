package com.codegym.controller;

import com.codegym.model.Comment;
import com.codegym.service.IApodService;
import com.codegym.service.ICommentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/apod")
public class ApodController {

    @Autowired
    private IApodService apodService;

    @Autowired
    private ICommentService commentService;

    @GetMapping("")
    public String show(
            Model model,
            @RequestParam(name = "page", defaultValue = "0") int page
    ) {

        Pageable pageable = PageRequest.of(page, 5, Sort.by("createdAt").descending());
        Page<Comment> comments = commentService.findAll(pageable);

        model.addAttribute("apod", apodService.getTodayApod());
        model.addAttribute("comments", comments);

        return "index";
    }

    @PostMapping("/comment")
    public String addComment(@ModelAttribute Comment c) {

        c.setCreatedAt(java.time.LocalDateTime.now());
        commentService.save(c);

        return "redirect:/apod";
    }
}
