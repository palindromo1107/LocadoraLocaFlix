package service;

import java.util.List;

import dao.FilmeDao;
import model.Filme;

public class FilmeService {

    private FilmeDao filmeDao;

    public FilmeService() {
        this.filmeDao = new FilmeDao();
    }

    public void cadastrarfilme(Filme filme) {
        validarfilme(filme);
        try {
            filmeDao.salvar(filme);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao salvar filme", e);
        }
    }

    public List<Filme> listarfilmes() {
        try {
            return filmeDao.listar();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao listar os filmes", e);
        }
    }

    public Filme buscarfilmePorId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Erro ao buscar filme");
        }
        try {
            return filmeDao.buscar(id);
        } catch (Exception e) {
            throw new RuntimeException("Id não encontrado", e);
        }
    }

    public void removerfilme(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        try {
            filmeDao.remover(id);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao excluir o filme", e);
        }
    }

    public void atualizar (Filme filme) {
        validarfilme(filme);
        try {
            filmeDao.atualizar(filme);
            System.out.println("Filme atualizado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao atualizar o filme!");
        }
    }

    // ===== regras privadas =====

    private void validarfilme(Filme filme) {
        if (filme == null) {
            throw new IllegalArgumentException("filme não pode ser nulo");
        }

        if (filme.getNome() == null || filme.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome obrigatório");
        }

        if (filme.getGenero() == null || filme.getGenero().isBlank()) {
            throw new IllegalArgumentException("Genero obrigatorio");
        }

        if (filme.getDiretor() == null || filme.getDiretor().isBlank()) {
            throw new IllegalArgumentException("Diretor obrigatorio");
        }
    }
}