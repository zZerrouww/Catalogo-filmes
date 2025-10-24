package com.senai.filmesapi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.senai.filmesapi.entities.Filme;

public interface FilmeRepository extends JpaRepository<Filme, Long>{


	
}
