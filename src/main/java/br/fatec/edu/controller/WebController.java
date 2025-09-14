package br.fatec.edu.controller;

import br.fatec.edu.model.Item;
import br.fatec.edu.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/itens")
public class WebController {

    @Autowired
    private ItemService itemService;

    // Método para listar todos os itens (já existe)
    @GetMapping
    public String listarItens(Model model) {
        List<Item> itens = itemService.listarTodos();
        model.addAttribute("itens", itens);
        return "gerencia";
    }

    // Método para exibir o formulário de cadastro (já existe)
    @GetMapping("/cadastro")
    public String exibirFormularioDeCadastro(Model model) {
        model.addAttribute("item", new Item());
        return "cadastro";
    }

    // Método para salvar um novo item (já existe)
    @PostMapping("/salvar")
    public String salvarItem(@ModelAttribute("item") Item item) {
        itemService.criar(item);
        return "redirect:/itens"; // Redireciona para a página de gerenciamento
    }

    @GetMapping("/editar/{id}")
    public String exibirFormularioDeEdicao(@PathVariable("id") Long id, Model model) {
        Optional<Item> item = itemService.buscarPorId(id);
        if (item.isPresent()) {
            model.addAttribute("item", item.get());
            return "editar";
        }
        return "redirect:/itens";
    }

    // Método para processar a atualização
    @PostMapping("/atualizar/{id}")
    public String atualizarItem(@PathVariable("id") Long id, @ModelAttribute("item") Item item) {
        itemService.atualizar(id, item);
        return "redirect:/itens";
    }

    // Método para deletar um item
    @GetMapping("/deletar/{id}")
    public String deletarItem(@PathVariable("id") Long id) {
        itemService.deletar(id);
        return "redirect:/itens";
    }
}