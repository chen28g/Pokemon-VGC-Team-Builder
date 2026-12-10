import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class PokemonCsvReader {

	//the FileReader and BufferedReader is based on a source listed in README.md
	//this code was not my own
	public static ArrayList<Pokemon> readPokemon(String fileName) {
		//this list will hold each pokemon created from a row in the CSV
		ArrayList<Pokemon> pokemonList = new ArrayList<>();

		//FileReader opens the file
		//BufferedReader can read it one line at a time
		try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {

			//skips the first line because it contains the headings, not info about the pokemon
			reader.readLine();

			String line;
			//reads each remaining line until there are no more rows
			while ((line = reader.readLine()) != null) {

				//split the row at commas, turning each column into an element of the array
				String[] column = line.split(",");

				//last column is the moves which are separated by semicolons
				//separates the last column by ; to then put the moves into the arraylist: "moves"
				ArrayList<String> moves = new ArrayList<>();
				String[] moveNames = column[7].split(";");

				//adds each move to the list and removes extra spaces around its name
				//giving the array list "moves" cleaned move names
				for (String move : moveNames) {
					moves.add(move.trim());
				}

				//makes a pokemon using the row's name, the six base stats, and move list
				Pokemon pokemon = new Pokemon(column[0].trim(), Integer.parseInt(column[1].trim()), Integer.parseInt(column[2].trim()),
						Integer.parseInt(column[3].trim()), Integer.parseInt(column[4].trim()), Integer.parseInt(column[5].trim()),
						Integer.parseInt(column[6].trim()), moves);

				//adds this pokemon to the list
				pokemonList.add(pokemon);
			}

		//checks for problems with opening or reading the file
		} catch (IOException e) {
			System.out.println("Could not read the file: " + fileName);
		}

		//returns the list of pokemon that were read
		return pokemonList;
	}
}