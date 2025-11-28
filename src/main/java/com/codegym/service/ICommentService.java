package com.codegym.service;

import com.codegym.model.Comment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ICommentService {

    Page<Comment> findAll(Pageable pageable);

    Comment save(Comment comment);
}
