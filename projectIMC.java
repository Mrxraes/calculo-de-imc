/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ex001; //nome da pasta

import java.util.Scanner; //scanner é a função de "ReadLine", vc declara ela para que seja possível criar varáveis de entrada


public class imc {
    // class deve ter o nome do arquivo
    public static void main(String[] args)  { //String[] args demarca as saidas
        System.out.print("Olá! Vamos calcular o seu IMS? ");
        var ler = new Scanner(System.in);
        String resposta = ler.next(); //"S" era maiusculo
        if (resposta.toLowerCase().equals("sim")) { // nao se usa "==" como comparativo em java, aqui eu digo "se resposta tudo minús
            //culo igual a "sim", faça isso
            System.out.println("Ótimo!");
            System.out.print("Digite seu peso: ");
            double peso = ler.nextDouble();
            System.out.print("Digite a sua altura: ");
            double altura = ler.nextDouble();
            double IMC = peso / Math.pow(altura, 2); // para potenciar em Java e c# é Math.Pow, esquece "**".
            System.out.println( "O seu IMC é" + IMC + "!"); // concatenar assim mesmo
            if (IMC > 18.5) {
                System.out.println("Seu IMC de" + IMC + " indica que está normal.");
            } else if(IMC > 24.9) {
                System.out.println("Seu IMC de" + IMC + " indica há sobrepeso.");
            } else if (IMC > 29.9) {
                System.out.println("Seu IMC de" + IMC + " indica há um nível de obesidade entre l e ll.");
            } else if (IMC > 40) {
            System.out.println("Seu IMC de" + IMC + " indica um nível de obesidade nível ll");
            }
        } else if (resposta.toLowerCase().equals("não")) {
            System.out.println("Resposta inválida...");
        } else {
            System.out.println("Fechando o programa");
        }
        
        ler.close();
    }
}
