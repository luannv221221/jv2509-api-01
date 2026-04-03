package com.ra.repository;

import com.ra.model.Author;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class AuthorRepository {
    private List<Author> authors = new ArrayList<>();

    public AuthorRepository() {
        Author author1 = new Author(1,"Ngoc Anh","ngocanh@gmail.com");
        Author author2 = new Author(2,"Ngoc Anh 2","ngocanh2@gmail.com");
        Author author3 = new Author(3,"Ngoc An3","ngocan3@gmail.com");
        Author author4 = new Author(4,"Ngoc Anh4","ngocanh4@gmail.com");
        authors.add(author1);
        authors.add(author2);
        authors.add(author3);
        authors.add(author4);
    }
    public List<Author> getAuthors() {
        return authors;
    }

    public Author save(Author author) {
        authors.add(author);
        return author;
    }

    public Author findById(int id) {
        for (Author author : authors) {
            if (author.getId() == id) {
                return author;
            }
        }
        return null;
    }
    public Author update(Author author,int id) {
        int index = -1;
        for (int i = 0; i < authors.size(); i++) {
            if (authors.get(i).getId() == id) {
                index = i;
            }
        }
        if (index != -1) {
            authors.set(index, author);
            return author;
        }
        return null;
    }

    public void deleteById(int id) {
        Author author = findById(id);
       if (author != null) {
           authors.remove(author);
       }
    }
}
