package br.com.sistema.produtos.repository;

import br.com.sistema.produtos.model.Produto;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.ArrayList;
@Repository
public class ProdutoRepository {
    private final List<Produto> produtos = new ArrayList<>();

    public List<Produto> listarTodos() {
        return produtos;
    }

    public void salvar(Produto produto) {
        produtos.add(produto);
    }

    public Produto buscarPorId(Long id) {
        for (Produto produto : produtos) {
            if (produto.getId().equals(id)) {
                return produto;
            }
        }
        
        return null;
    }
}
