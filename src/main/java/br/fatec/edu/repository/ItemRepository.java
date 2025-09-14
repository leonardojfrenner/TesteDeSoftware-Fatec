package br.fatec.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.fatec.edu.model.Item;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {

}