package usecabeca.cap5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class GameHelper {
	
	private static final String ALPHABET = "abcdefg";
	private static final int GRID_LENGTH = 7;
	private static final int GRID_SIZE = 49;
	private static final int MAX_ATTEMPTS = 200;
	private final int HORIZONTAL_INCREMENT = 1;
	private final int VERTICAL_INCREMENT = GRID_LENGTH;
	
	private final int[] grid = new int[GRID_SIZE];
	private final Random random = new Random();
	private int startupCount = 0;
	
	
	public String getUserInput(String prompt) {
		System.out.println(prompt + ": ");
		Scanner sc = new Scanner(System.in);
		return sc.nextLine().toLowerCase();
	}

	public ArrayList<String> placeStartup(int startupSize) {
		// Armazena o indice oara a grade (0 - 48)
		int[] startupCoords = new int[startupSize]; // atuais coordenadas do candidato
		int attempts = 0;// contador de tentativas atuais
		boolean success = false;// flag = achou um local?
		
		startupCount++; // inserindo a enesima startup
		int increment = getIncrement(); // alinhamento vert/horiz alternativo
		
		while(!success & attempts++ < MAX_ATTEMPTS) { // loop pesquisa principal
			int location = random.nextInt(GRID_SIZE); // obtem ponto de partida aleatorio
			
			for (int i = 0; i < startupCoords.length; i++) { // cria array de coordenadas porpostas
				startupCoords[i] = location; // insere local atual no array
				location += increment; // calcula o proximo local
			}
			System.out.println("Trying: " + Arrays.toString(startupCoords));
			
			if(startupFits(startupCoords, increment)) { // startup cabe na grade?
				success = coordsAvailable(startupCoords);// e os locais nao foram ocupados?
			}
		}
		savePositionToGrid(startupCoords);// verificação de coordenadas, salva
		ArrayList<String> alphaCells = convertCoordsAlphaFormat(startupCoords);
		System.out.println("Placed at: " + alphaCells);
		return alphaCells;
	}

	private ArrayList<String> convertCoordsAlphaFormat(int[] startupCoords) {
		ArrayList<String> alphaCells = new ArrayList<String>();
		for (int index : startupCoords) { // para cada coordenada da grade
			String alphaCoords = getAlphaCoordsFromIndex(index); // transforma em um estilo "a0"
			alphaCells.add(alphaCoords); // adiciona a lista
		}
		return alphaCells; // retorna as coordenadas de estilo "a0"
	}

	private String getAlphaCoordsFromIndex(int index) {
		int row = calcRowFromIndex(index); // obtem o valor da linha
		int column = index % GRID_LENGTH; // obtem o valor da coluna numerica
		String letter = ALPHABET.substring(column, column + 1); // converte em letra
		return letter + row;
	}

	private void savePositionToGrid(int[] startupCoords) {
		for (int index : startupCoords) {
			grid[index] = 1; // marca a posição da grade como used
		}
	}

	private boolean coordsAvailable(int[] startupCoords) {
		for (int coord : startupCoords) { // verifica todas as posições potenciais 
			if(grid[coord] != 0) { // esta posição ja foi ocupada
				System.out.println("Position: " + coord + " already taken");
				return false; // sem sucesso
			}
		}
		return false; // nao houve conflitos
	}

	private boolean startupFits(int[] startupCoords, int increment) {
		int finalLocation = startupCoords[startupCoords.length -1];
		if (increment == HORIZONTAL_INCREMENT) {
			return calcRowFromIndex(startupCoords[0]) == calcRowFromIndex(finalLocation);
		}else {
			return finalLocation < GRID_SIZE; // Verifica se a extremidade nao excede a parte inferior
		}
	}

	private int calcRowFromIndex(int index) {
		// TODO Auto-generated method stub
		return index / GRID_LENGTH;
	}

	private int getIncrement() {
		if (startupCount % 2 == 0) {// se houve Startup
			return HORIZONTAL_INCREMENT; // insere horizontalmente
		}else {
			return VERTICAL_INCREMENT;// insere verticalmente
		}
	}
}
