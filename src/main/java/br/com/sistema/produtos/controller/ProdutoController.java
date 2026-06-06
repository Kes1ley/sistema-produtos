package br.com.sistema.produtos.controller;

import br.com.sistema.produtos.model.Produto;
import br.com.sistema.produtos.service.ProdutosService;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.ui.Model;


@Controller
public class ProdutoController {
    private final ProdutosService service;

    public ProdutoController(ProdutosService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String listarProdutos(Model model) {
        model.addAttribute("produtos", service.listarTodos());
        return "index";
    }
    
    @GetMapping("/novo")
    public String novoProduto(Model model) {
        model.addAttribute("produto", new Produto());
        return "formulario";
    }

    @PostMapping("/salvar")
    public String salvarProduto(Produto produto) {
        service.salvarProduto(produto);
        return "redirect:/";
    }
}
