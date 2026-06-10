package com.suabiblioteca.biblioteca.repository;

import com.suabiblioteca.biblioteca.entity.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LivroRepository extends JpaRepository<Livro,Long> {
    List<Livro> id(Long id);
    // o spring DATA JPA já traz feitos métodos  como save(), findAll(), deleteById()...
}
