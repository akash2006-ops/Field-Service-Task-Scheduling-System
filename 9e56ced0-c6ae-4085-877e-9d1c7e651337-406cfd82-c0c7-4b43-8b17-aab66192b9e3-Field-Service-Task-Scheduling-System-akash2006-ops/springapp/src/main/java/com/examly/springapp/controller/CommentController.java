package com.examly.springapp.controller;

import com.examly.springapp.model.Comment;
import com.examly.springapp.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
public class CommentController {
  
  @Autowired
  private CommentService commentService;
  
  @PostMapping
  public ResponseEntity<Comment> createComment(@RequestBody Comment comment) {
    Comment savedComment = commentService.saveComment(comment);
    return new ResponseEntity<>(savedComment, HttpStatus.CREATED);
  }
  
  @GetMapping
  public ResponseEntity<List<Comment>> getAllComments() {
    List<Comment> comments = commentService.getAllComments();
    return new ResponseEntity<>(comments, HttpStatus.OK);
  }
  @GetMapping("/{id}")
  public String getCommentById(@PathVariable Long id) {
    return "Comment " + id;
  }
  @PutMapping("/{id}")
  public ResponseEntity<Comment> updateComment(@PathVariable Long id, @RequestBody Comment comment) {
    comment.setId(id);
    Comment updatedComment = commentService.updateComment(comment);
    return new ResponseEntity<>(updatedComment, HttpStatus.OK);
  }
  
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteComment(@PathVariable Long id) {
    commentService.deleteComment(id);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }
}
