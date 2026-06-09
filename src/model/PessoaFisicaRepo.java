package model;

import java.io.*;
import java.util.ArrayList;

public class PessoaFisicaRepo {
    private ArrayList<PessoaFisica> lista = new ArrayList<>();

    public void inserir(PessoaFisica pf) { lista.add(pf); }

    public void alterar(PessoaFisica pf) {
        PessoaFisica antigo = obter(pf.getId());
        if (antigo != null) {
            antigo.setNome(pf.getNome());
            antigo.setCpf(pf.getCpf());
            antigo.setIdade(pf.getIdade());
        }
    }

    public void excluir(int id) {
        PessoaFisica pf = obter(id);
        if (pf != null) {
            lista.remove(pf);
        }
    }

    public PessoaFisica obter(int id) {
        for (PessoaFisica pf : lista) {
            if (pf.getId() == id) return pf;
        }
        return null;
    }

    public ArrayList<PessoaFisica> obterTodos() { return lista; }

    public void persistir(String nomeArquivo) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomeArquivo))) {
            oos.writeObject(lista);
        }
    }

    @SuppressWarnings("unchecked")
    public void recuperar(String nomeArquivo) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomeArquivo))) {
            this.lista = (ArrayList<PessoaFisica>) ois.readObject();
        }
    }
}