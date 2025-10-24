package com.example.libraryapi.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import java.util.HashSet;
import java.util.Set;

@Data
public class Author {
  private Long id;
  private String name;

  @JsonIgnore
  private Set<Book> books = new HashSet<>();
}