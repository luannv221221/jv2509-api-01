package com.ra.service;

import com.ra.model.Author;

import java.util.List;

public interface AuthorService {
    List<Author> findAll();
    Author add(Author author);
    Author findById(int id);
    Author update(Author author,int id);
    void delete(int id);
}
