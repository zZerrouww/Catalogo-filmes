package com.senai.filmesapi.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.filmesapi.entities.Filme;
import com.senai.filmesapi.repositories.FilmeRepository;

@Service
public class FilmeService {

	@Autowired
	private FilmeRepository repository;

	public Filme salvarFilme(Filme filme) {
		if (filme.getAnoLancamento() > 2025) {
		  throw new IllegalArgumentException("Seu filme não pode estar no futuro");
		}
		
		return repository.save(filme);
		
	}
	
	public List<Filme> listarTodos(){
		return repository.findAll();
		
	}
	
	public Filme buscarPorId(Long id) {
		Filme filme = repository.findById(id).orElse(null);
		return filme;
	}
	
	public Filme atualizar(Long id, Filme Novo) {
		Filme Antigo = repository.findById(id).get();
				
			Antigo.setTitulo(Novo.getTitulo());
			Antigo.setDiretor(Novo.getDiretor());
			Antigo.setGenero(Novo.getGenero());
			Antigo.setAnoLancamento(Novo.getAnoLancamento());
			Antigo.setAvalicao(Novo.getAvalicao());
			Antigo.setClassificacaoIndicativa(Novo.getClassificacaoIndicativa());
			Antigo.setSinopse(Novo.getSinopse());
			
			return repository.save(Novo);
	}
	
	public String deletar(Long id) {
		Filme filme = buscarPorId(id);
		
		repository.delete(filme);
		
		return "O filme com a ID" + id + "foi excluido.";
	}
	
}
