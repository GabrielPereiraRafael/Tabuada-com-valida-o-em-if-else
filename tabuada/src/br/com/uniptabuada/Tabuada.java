package br.com.uniptabuada;

import java.util.Scanner;

public class Tabuada {

    public static void main(String[] args) {

        int num = 0;
        int produto = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Programa de tabuada!");
        System.out.println("Escolha um o numero de uma tabuada: ");
        num = scanner.nextInt();
        
        if(num<0){
            System.out.println("O programa nao pode fazer multiplicacoes por numeros negativos");
        }else{

        //System.out.println("numero" + num);
        
        for(int x=1; x<=10; x++){
            produto = num*x;
        System.out.println(num + "X" + x + " = " + produto);
        
        scanner.close();
        }
    }
    }

}
