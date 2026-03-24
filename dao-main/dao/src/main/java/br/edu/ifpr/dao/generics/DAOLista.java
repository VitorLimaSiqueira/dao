package br.edu.ifpr.dao.generics;

import java.util.ArrayList;
import java.util.List;

import br.edu.ifpr.dao.Produto;

public class DAOLista<T> implements GenericDAO<T> {
    private List<T> lista;

    public DAOLista() {
        this.lista = new ArrayList<>();
    }

    @Override
    public void inserir(T object) {
       lista.add(object);
    }

    @Override
    public List<T> listar() {
       return lista;
    }

    @Override
    public T buscarPorId(int id) {
        for (T object : lista) {
            if (object instanceof Produto){
                Produto p = (Produto) object;
                if(p.getId() == id){
                    return object;
                }
            }
        }
        return null;
    }

    @Override
    public void remover(int id) {
        T object = buscarPorId(id);
        if (object != null) {
            lista.remove(object);
        }
    }

}
