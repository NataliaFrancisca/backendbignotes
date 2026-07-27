package br.com.nat.fundamentos.relacionamentos;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private List<ItemPedido> itens = new ArrayList<>();

    public void add(ItemPedido item){
        this.itens.add(item);
    }

    public List<ItemPedido> getItens() {
        return itens;
    }
}
