package lista_02.questao02;

public class Main {
    public static void main(String[] args) {
	    PostFoto foto = new PostFoto("Ana Luiza", "Lindo dia!!", "Sepia");
	    PostVideo video = new PostVideo("Rebeca", "Intercâmbio!!");
	    PostVideo video2 = new PostVideo("Rebeca", "Show ontem!!", 120); //construtor completo
	    
	    foto.curtir();
	    foto.curtir();
	    
	    video.curtir();
	    
	    video2.curtir();
	    video2.curtir();
	    video2.curtir();
	    
	    System.out.println("Curtidas Foto: " + foto.getCurtidas());
	    System.out.println("Curtidas Video: "+ video.getCurtidas());
	    System.out.println("Curtidas Video 2: "+ video2.getCurtidas());
	    
	    System.out.println("\n=== ENGAJAMENTO ===");
	    System.out.println("FOTO: " + foto.engajamento());
	    System.out.println("VIDEO: " + video.engajamento());
	    System.out.println("VIDEO 2: " + video2.engajamento());
	    
	    //anuncia quem teve mais engajamento
	    Post[] posts = {foto, video, video2};
	    Post vencedor = posts[0];
	    boolean empate = false;
	    
	    for(int i = 1; i < posts.length; i++){
	        if(posts[i].engajamento() > vencedor.engajamento()){
	            vencedor = posts[i];
	            empate = false;
	        } else if(posts[i].engajamento() == vencedor.engajamento()){
	            empate = true;
	        }
	    }
	    
	    if(empate){
	        System.out.println("\nHouve empate no maior engajamento!");
	    } else{
	        System.out.println("\nMais engajamento: " + vencedor.getTexto()
	            + " (" + vencedor.engajamento() + " pontos)");
	    }
	}
}
