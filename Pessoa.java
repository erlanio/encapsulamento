/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package encapsulamento;

/**
 *
 * @author Erlanio Freire
 */
public class Pessoa {

    // Atributos encapsulados
    private String nome;        // somente a classe pode acessar
    private int idade;          // somente a classe pode acessar
    protected String cpf;       // classe e subclasses podem acessar

    // Getter e Setter para nome
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    // Getter e Setter para idade
    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        if (idade >= 0) {
            this.idade = idade;
        }
    }

    // Getter e Setter para cpf
    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    // Método público
    public void apresentar() {
        System.out.println("Nome: " + nome + " | Idade: " + idade);
    }
}
