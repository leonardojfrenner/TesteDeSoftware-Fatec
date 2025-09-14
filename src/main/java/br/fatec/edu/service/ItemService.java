package br.fatec.edu.service;

import br.fatec.edu.model.Item;
import br.fatec.edu.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemService {

    @Autowired
    private ItemRepository itemRepository;

    public List<Item> listarTodos() {
        return itemRepository.findAll();
    }

    public Optional<Item> buscarPorId(Long id) {
        return itemRepository.findById(id);
    }

    public Item criar(Item item) {
        return itemRepository.save(item);
    }

    public Optional<Item> atualizar(Long id, Item itemDetalhes) {
        Optional<Item> itemExistente = itemRepository.findById(id);

        if (itemExistente.isPresent()) {
            Item item = itemExistente.get();
            item.setNome(itemDetalhes.getNome());
            item.setPreco(itemDetalhes.getPreco());
            item.setDescricao(itemDetalhes.getDescricao());
            return Optional.of(itemRepository.save(item));
        } else {
            return Optional.empty();
        }
    }

    public boolean deletar(Long id) {
        Optional<Item> itemExistente = itemRepository.findById(id);

        if (itemExistente.isPresent()) {
            itemRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}