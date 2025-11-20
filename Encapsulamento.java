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
public class Encapsulamento {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Pessoa p = new Pessoa();

        p.setNome("Julia");
        p.setIdade(25);
        p.setCpf("123.456.789-00");

        p.apresentar();

        System.out.println("CPF: " + p.getCpf());
    }
    
}
