/* Program: pokemon VGC Team Builder
* Programmer: Gavin Chen
* Date: December 1, 2026
* Description: Loads the most used pokemon of a format from a CSV file and recommends a team of six
* I agree to abide by the Academic Honesty Agreement
*/

import java.util.ArrayList;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		//asks the user to choose which regulation file to read
		System.out.println("Choose a regulation:");
		System.out.println("1. M-A");
		System.out.println("2. M-B");
		System.out.println("3. M-C");
		System.out.println("4. M-D");
		System.out.print("Enter 1, 2, 3, or 4: ");

		String regulationChoice = sc.nextLine();
		String fileName = "";

		if (regulationChoice.equals("1")) {
			fileName = "champions_reg_ma_top30.csv";
		} else if (regulationChoice.equals("2")) {
			fileName = "champions_reg_mb_top30.csv";
		} else if (regulationChoice.equals("3")) {
			fileName = "champions_reg_mc_top30.csv";
		} else if (regulationChoice.equals("4")) {
			fileName = "champions_reg_md_top30.csv";
		} else {
			System.out.println("Please run the program again and enter 1, 2, 3, or 4.");
		}

		//reads the selected regulation's CSV
		ArrayList<Pokemon> pokemonList = PokemonCsvReader.readPokemon(fileName);

		//creates the objects used to build and score a team
		TeamBuilder builder = new TeamBuilder();

		//displays the action menu with the 3 options
		System.out.println("Pokemon VGC Team Builder");
		System.out.println("1. Build a recommended team");
		System.out.println("2. View the Pokemon in the CSV");
		System.out.println("3. Exit");
		System.out.print("Enter 1, 2, or 3: ");

		String choice = sc.nextLine().trim();

		//does the action based on the user's choice
		if (choice.equals("1")) {
			showRecommendedTeam(builder, pokemonList);
		} else if (choice.equals("2")) {
			showPokemonList(pokemonList);
		} else if (choice.equals("3")) {
			System.out.println("Goodbye!");
		} else {
			System.out.println("Please run the program again and enter 1, 2, or 3.");
		}
	}

	//builds a team and prints its pokemon, roles, and suggested moves
	private static void showRecommendedTeam(TeamBuilder builder, ArrayList<Pokemon> pokemonList) {
		ArrayList<Pokemon> team = builder.buildBestTeam(pokemonList);

		System.out.println("Recommended Team: ");

		for (Pokemon pokemon : team) {
			System.out.println();
			System.out.println(pokemon.getName());
			System.out.println("Role(s): " + builder.getRoleDescription(pokemon));
			System.out.println("Suggested moves: " + builder.recommendMoves(pokemon));
		}
	}

	//prints the pokemon, stats, and moves that were read from the CSV
	private static void showPokemonList(ArrayList<Pokemon> pokemonList) {
		System.out.println();
		System.out.println("Pokemon in the CSV: ");

		for (int i = 0; i < pokemonList.size(); i++) {
			Pokemon pokemon = pokemonList.get(i);

			System.out.println();
			System.out.println((i + 1) + ". " + pokemon.getName());
			System.out.println("HP: " +pokemon.getHp() + ", Atk: " + pokemon.getAtk() + ", Def: "+ pokemon.getDef() + ", SpA: " + pokemon.getSpa()
			+ ", SpD: "+ pokemon.getSpd() + ", Spe: "+ pokemon.getSpe());
			System.out.println("Moves: " + pokemon.getMoves());
		}
	}
}