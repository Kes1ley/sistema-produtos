package br.com.sistema.produtos.service;

import org.springframework.stereotype.Service;
import br.com.sistema.produtos.model.Produto;
import br.com.sistema.produtos.repository.ProdutoRepository;

import java.util.List;


@Service
public class ProdutosService {
    private final ProdutoRepository repository;

    public ProdutosService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public List<Produto> listarTodos() {
        return repository.listarTodos();
    }

    public void salvarProduto(Produto produto) {
        repository.salvar(produto);
    }

    public Produto buscarProdutoPorId(Long id) {
        return repository.buscarPorId(id);
    }

}


