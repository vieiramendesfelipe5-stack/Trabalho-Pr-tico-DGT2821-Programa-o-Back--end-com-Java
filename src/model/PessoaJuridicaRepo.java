package model;

import java.io.*;
import java.util.ArrayList;

public class PessoaJuridicaRepo {
    private ArrayList<PessoaJuridica> lista = new ArrayList<>();

    public void inserir(PessoaJuridica pj) { lista.add(pj); }

    public void alterar(PessoaJuridica pj) {
        PessoaJuridica antigo = obter(pj.getId());
        if (antigo != null) {
            antigo.setNome(pj.getNome());
            antigo.setCnpj(pj.getCnpj());
        }
    }

    public void excluir(int id) {
        PessoaJuridica pj = obter(id);
        if (pj != null) {
            lista.remove(pj);
        }
    }

    public PessoaJuridica obter(int id) {
        for (PessoaJuridica pj : lista) {
            if (pj.getId() == id) return pj;
        }
        return null;
    }

    public ArrayList<PessoaJuridica> obterTodos() { return lista; }

    public void persistir(String nomeArquivo) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomeArquivo))) {
            oos.writeObject(lista);
        }
    }

    @SuppressWarnings("unchecked")
    public void recuperar(String nomeArquivo) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomeArquivo))) {
            this.lista = (ArrayList<PessoaJuridica>) ois.readObject();
        }
    }
}