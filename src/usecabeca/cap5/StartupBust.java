package usecabeca.cap5;

import java.util.ArrayList;
import java.util.Iterator;

public class StartupBust {
	// Declara e inicializa as variaveis necessarias
	private GameHelper helper = new GameHelper();
	private ArrayList<SimpleStartup> startups = new ArrayList<SimpleStartup>();
	private int numOfGuesses = 0;
	
	private void setUpGame() {
		// obtem entradas do usuario
		SimpleStartup one = new SimpleStartup();
		one.setName("poniez");
		SimpleStartup two = new SimpleStartup();
		two.setName("hacqi");
		SimpleStartup three = new SimpleStartup();
		three.setName("cabista");
		startups.add(one);
		startups.add(two);
		startups.add(three);
		
		// printa instruções
		System.out.println("YOUR GOAL IS TO SINK THREE STARTUPS");
		System.out.println("PONIEZ, HACQI, CABISTA");
		System.out.println("TRY TO SINK ALL IN THE FEWST NUMBER OF GUESSES");
		
		for (SimpleStartup startup : startups) { // repete para cada startup na lista
			ArrayList<String> newlocation = helper.placeStartup(3); // cria tres objetos Startup, lhes fornece nomes e os insere no ArrayList
			startup.setLocationCells(newlocation); 
			// Chame método setter nesta Startup para fornecer o local que acabou
			// de ser obtido do auxiliar
		}
	}
	

	private void startPlaying() {
		while(!startups.isEmpty()) { // Desde que a lista de startup não esteja vazia
			String userGuess = helper.getUserInput("Enter a guess"); // solicita auxiliar um local para a Startup
			checkUserGuess(userGuess); // chama metodo check
		}
		finishGame(); // chama metodo finishGame
	}


	private void checkUserGuess(String userGuess) {
		numOfGuesses++; //incrementa o numero de palpites que o usuario fez
		String result = "miss"; // define a variavel local "result"  assumindo que o palpite do usuario sera um erro
		
		for (SimpleStartup startupTest : startups) {
			result = startupTest.checkYourself(numOfGuesses);// avalia o palpite do usuario procurando por um acerto ou abate
			
			if(result.equals("hit")) { // sai antes do loop
				break;
			}
			if(result.equals("kill")) {
				startups.remove(startupTest); // Esta foi abatida entao remove da lista e sai do loop
				break;
			}
		}
		
		System.out.println(result);// exibe resultado
	}
	
	private void finishGame() { // printa mensagem  contando como usuario saiu no jogo
		System.out.println("All startups are dead! Your stock is now worthless");
		if(numOfGuesses <= 18) {
			System.out.println("It only took you " + numOfGuesses + " guesses");
			System.out.println("You got out before your options sank.");
		}else {
			System.out.println("Took you long enough. " + numOfGuesses + " guesses");
			System.out.println("Fish are dancing with your options");
		}
	}
	
	public static void main(String[] args) {
		StartupBust game = new StartupBust(); // cria objeto game
		game.setUpGame(); // configura jogo
		game.startPlaying(); // solicita ao objeto game para iniciar o loop ´principal do jogo
	}
}
