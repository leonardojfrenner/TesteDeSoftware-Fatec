package br.fatec.edu.util;

import br.fatec.edu.model.Item;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ValidadoresUtilsTest {

    @Test
    void testValidarNomeComNomeValido() {
        assertTrue(ValidadoresUtils.validarNome("Produto Teste"));
    }

    @Test
    void testValidarNomeComNomeNulo() {
        assertFalse(ValidadoresUtils.validarNome(null));
    }

    @Test
    void testValidarNomeComNomeVazio() {
        assertFalse(ValidadoresUtils.validarNome(""));
    }

    @Test
    void testValidarNomeComNomeApenasComEspacos() {
        assertFalse(ValidadoresUtils.validarNome("   "));
    }

    @Test
    void testValidarNomeComNomeCurto() {
        assertFalse(ValidadoresUtils.validarNome("ab")); // menos de 3 caracteres
    }

    // --- Testes para o método validarPreco() ---
    @Test
    void testValidarPrecoComPrecoValido() {
        assertTrue(ValidadoresUtils.validarPreco(10.50));
    }

    @Test
    void testValidarPrecoComPrecoNulo() {
        assertFalse(ValidadoresUtils.validarPreco(null));
    }

    @Test
    void testValidarPrecoComPrecoIgualAZero() {
        assertFalse(ValidadoresUtils.validarPreco(0.0));
    }

    @Test
    void testValidarPrecoComPrecoNegativo() {
        assertFalse(ValidadoresUtils.validarPreco(-5.0));
    }

    // --- Testes para o método validarItem() ---
    @Test
    void testValidarItemComItemValido() {
        Item item = new Item("Produto Valido", 100.0, "Descrição");
        assertTrue(ValidadoresUtils.validarItem(item));
    }

    @Test
    void testValidarItemComItemNulo() {
        assertFalse(ValidadoresUtils.validarItem(null));
    }

    @Test
    void testValidarItemComNomeInvalido() {
        Item item = new Item(null, 50.0, "Descrição");
        assertFalse(ValidadoresUtils.validarItem(item));
    }

    @Test
    void testValidarItemComPrecoInvalido() {
        Item item = new Item("Produto", -10.0, "Descrição");
        assertFalse(ValidadoresUtils.validarItem(item));
    }
}