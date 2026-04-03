package com.ra.controller;

import com.ra.model.Author;
import com.ra.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
public class AuthorController {
    @Autowired
    private AuthorService authorService;
    @GetMapping("/api/v1/authors")
    public ResponseEntity<?>  getAuthors(){
        List<Author> authors = authorService.findAll();
        return new ResponseEntity<>(authors, HttpStatus.OK);
    }

    @PostMapping("/api/v1/authors")
    public ResponseEntity<?> addAuthor(@RequestBody Author author){
        Author authorNew = authorService.add(author);
        return new ResponseEntity<>(authorNew, HttpStatus.CREATED);
    }

    @GetMapping("/api/v1/authors/{id}")
    public ResponseEntity<?> getAuthor(@PathVariable int id){
        Author author = authorService.findById(id);
        if(author == null){
            return new ResponseEntity<>("Khong tim thay ban ghi",HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(author, HttpStatus.OK);
    }
    @PutMapping("/api/v1/authors/{id}")
    public ResponseEntity<?> updateAuthor(@PathVariable int id, @RequestBody Author author){
        Author authorUpdate =  authorService.update(author,id);
        if(authorUpdate == null){
            return new ResponseEntity<>("Khong tim thay ban ghi",HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(authorUpdate, HttpStatus.OK);
    }
    @DeleteMapping("/api/v1/authors/{id}")
    public ResponseEntity<?> deleteAuthor(@PathVariable int id){
        authorService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
