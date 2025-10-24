package com.example.libraryapi.model;

import lombok.Data;
import java.util.HashSet;
import java.util.Set;

@Data
public class Book {
  private Long id;
  private String title;
  private String isbn;

  private Author author;

  private Set<Category> categories = new HashSet<>();

  private User borrowedBy;
}