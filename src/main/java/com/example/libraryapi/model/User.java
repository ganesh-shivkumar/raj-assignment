package com.example.libraryapi.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.Data;
import java.util.HashSet;
import java.util.Set;

@Data
public class User {
  private Long id;
  private String name;

  @JsonManagedReference
  private Profile profile;

  private Set<Book> borrowedBooks = new HashSet<>();
}