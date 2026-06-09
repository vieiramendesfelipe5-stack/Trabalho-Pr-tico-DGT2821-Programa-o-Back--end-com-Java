package model;

public class PessoaFisica extends Pessoa {
    private String cpf;
    private int status; // idade

    public PessoaFisica() {}

    public PessoaFisica(int id, String nome, String cpf, int idade) {
        super(id, nome);
        this.cpf = cpf;
        this.status = idade; // Atributo idade solicitado no roteiro
    }

    @Override
    public void exibir() {
        super.exibir();
        System.out.println("CPF: " + cpf);
        System.out.println("Idade: " + status);
    }

    // Getters e Setters
    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public int getIdade() { return status; }
    public void setIdade(int idade) { this.status = idade; }
}