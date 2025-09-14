package br.fatec.edu.util;

import br.fatec.edu.model.Item;

public class ValidadoresUtils {


    public static boolean validarItem(Item item) {
        if (item == null) {
            return false;
        }
        return validarNome(item.getNome()) && validarPreco(item.getPreco());
    }

    public static boolean validarNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            return false;
        }
        if (nome.trim().length() < 3) {
            return false;
        }
        return true;
    }

    public static boolean validarPreco(Double preco) {
        if (preco == null || preco <= 0) {
            return false;
        }
        return true;
    }
    public static boolean validarDescricao(String descricao) {
        if (descricao == null) {
            return true;
        }
        if (descricao.length() > 255) {
            return false;
        }
        return true;
    }
}