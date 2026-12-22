package lista_01.questao04;

import java.util.Scanner;

public class Main {
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		Jogador Jogador[] = new Jogador[5];
		
		for(int i=0; i<5; i++){
		    Jogador[i] = new Jogador(); //pra instaciar cada objeto
		    
		    //atribuição de valores
		    System.out.print("Nickname - Jogador " + (i+1) + ":");
		    Jogador[i].nickname = sc.nextLine();
		    System.out.print("Abates - Jogador " + (i+1) + ":");
		    Jogador[i].abates = sc.nextInt();
		    System.out.print("Dano causado - Jogador " + (i+1) + ":");
		    Jogador[i].danoCausado = sc.nextDouble();
		    sc.nextLine(); //pra n dar erro na leitura da proxima string
		}
		
		
		double maiorPontuacao = 0; //pra saber quem é o MVP
		//a formula pra isso vai ser abates x 100 + dano x 0.5
        Jogador MVP = null;
		
		//esse loop vai só fazer os prints de cada um e procurar pela maior pontuação pra definir o MVP
		for(int i=0; i<5; i++){
		    double pontuacao = (Jogador[i].abates * 100) + (Jogador[i].danoCausado * 0.5);
		    
		    if(pontuacao > maiorPontuacao){
		        maiorPontuacao = pontuacao;
		        MVP = Jogador[i];
		    }
		    System.out.println("\n=== PLACAR JOGADOR " + (i+1) + " ===");
		    System.out.println("Nickname: " + Jogador[i].nickname);
		    System.out.println("Abates: " + Jogador[i].abates);
		    System.out.println("Dano Causado: " + Jogador[i].danoCausado + "\n");
		}
		
		System.out.printf("MVP: " + MVP.nickname + " - " + maiorPontuacao + " PONTOS");
		sc.close();
	}
}
