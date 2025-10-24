package com.senai.filmesapi.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.senai.filmesapi.entities.Filme;
import com.senai.filmesapi.services.FilmeService;

@RestController
@RequestMapping("/filmes")
public class FilmeController {

	@Autowired
	private FilmeService service;
	
	@PostMapping
	public Filme cadastrar(@RequestBody Filme filme) {
		return service.salvarFilme(filme);
	}
	
	@GetMapping
	public List<Filme> listar(){
		return service.listarTodos();
	}
	
	@GetMapping
	public Filme buscarPorId(@PathVariable Long id) {
		return service.buscarPorId(id);
	}
	
	@PostMapping("/{id}")
	public Filme atualizar(@PathVariable Long id, @RequestBody Filme filme) {
		return service.atualizar(id, filme);
	}
	
	@DeleteMapping("/{id}")
	public String deletar(@PathVariable Long id) {
		return service.deletar(id);
	}
	
}
