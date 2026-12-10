import java.util.ArrayList;

public class TeamBuilder {

	//initializes arraylists that are currently empty, will update with the best team
	ArrayList<Pokemon> bestTeam = new ArrayList<>();
	ArrayList<Pokemon> bestBalancedTeam = new ArrayList<>();

	//starts with very low numbers for scores so they can be updated by the program
	int bestTeamScore = -10000000;
	int bestBalancedTeamScore= -1000000;

	//creates the scorer objects used by this class
	OffensiveMoveScorer offensiveScorer = new OffensiveMoveScorer();
	UtilityMoveScorer utilityScorer = new UtilityMoveScorer();

	//finds the best team of six pokemon in the read through the CSV
	public ArrayList<Pokemon> buildBestTeam(ArrayList<Pokemon> roster) {

		//initializes an arraylist for all the scores of the different pokemon scores
		ArrayList<Integer> pokemonScores = new ArrayList<>();

		for (Pokemon pokemon : roster) {
			pokemonScores.add(getPokemonScore(pokemon));
		}

		//starts with an empty team and start at position zero
		ArrayList<Pokemon> currentTeam = new ArrayList<>();

		//uses recursion to search for the best team possible
		searchTeams(roster, pokemonScores, currentTeam, 0, 0);

		//returns the best team that meet the role requirements
		//ideally at least 1 team reaches this, giving a good balanced team
		if (bestBalancedTeam.size() > 0) {
			return bestBalancedTeam;
		}

		//if no team met all requirements, return the team with the highest score
		return bestTeam;
	}

	/*
	 * this idea was given to me by my father who suggested calling this method again within it to act as a form of recursion
	 * builds a team one pokemon at a time, each time it chooses one, it calls itself to choose the next pokemon starting at the next roster position
	 * when the team reaches six, the program calculates the total score and saves the team if it is the best one so far
	 * then the program removes the last pokemon it added and tries another choice, letting it check different groups of six without checking the same group in different orders
	 */
	private void searchTeams(ArrayList<Pokemon> roster, ArrayList<Integer> pokemonScores, ArrayList<Pokemon> currentTeam, int startIndex, int scoreSoFar) {

		//when the team has six pokemon, add its balance points and score it
		if (currentTeam.size() == 6) {
			int teamScore = scoreSoFar + getTeamBalanceScore(currentTeam);

			//saves a copy if this is the highest scoring team so far
			if (teamScore > bestTeamScore) {
				bestTeamScore = teamScore;
				bestTeam = new ArrayList<>(currentTeam);
			}

			//saves it if it meets the role requirements and is the best qualifying team so far
			if (meetsTeamRequirements(currentTeam) && teamScore > bestBalancedTeamScore) {
				bestBalancedTeamScore = teamScore;
				bestBalancedTeam = new ArrayList<>(currentTeam);
			}
			return;
		}

		//ensures the starting index isn't too high, making sure there are enough pokemon to finish the team
		int lastStartIndex = roster.size() - (6 - currentTeam.size());

		//tries each possible pokemon that could be added next
		for (int i = startIndex; i <= lastStartIndex; i++) {
			Pokemon nextPokemon = roster.get(i);

			//adds this pokemon to the current team
			currentTeam.add(nextPokemon);

			//searches for a full team, passing along the updated position and score, using later roster positions
			searchTeams(roster, pokemonScores, currentTeam, i + 1, scoreSoFar + pokemonScores.get(i));

			//undoes this choice so the loop can try another pokemon
			currentTeam.remove(currentTeam.size() - 1);
		}
	}

	//gives one pokemon points for its four highest scoring moves.
	public int getPokemonScore(Pokemon pokemon) {
		ArrayList<String> bestMoves = recommendMoves(pokemon);
		int score = 0;

		for (String move : bestMoves) {
			score += scoreMove(pokemon, move);
		}

		return score;
	}

	//chooses four moves that score best for this pokemon
	public ArrayList<String> recommendMoves(Pokemon pokemon) {

		//this is the list for all the moves left that have to be scored
		ArrayList<String> remainingMoves = pokemon.getMoves();

		//this is the list that saves all the chosen moves
		ArrayList<String> chosenMoves = new ArrayList<>();

		//keeps choosing until four moves are selected
		while (chosenMoves.size() < 4 && remainingMoves.size() > 0) {
			String bestMove = remainingMoves.get(0);
			int bestMoveScore = scoreMove(pokemon, bestMove);

			//checks whether another remaining move scores higher
			for (int i = 1; i < remainingMoves.size(); i++) {
				String move = remainingMoves.get(i);
				int moveScore = scoreMove(pokemon, move);

				//if so then it is then saved as the best move
				if (moveScore > bestMoveScore) {
					bestMove = move;
					bestMoveScore = moveScore;
				}
			}

			//saves the best move and removes it from the remaining so it can't be chosen twice
			chosenMoves.add(bestMove);
			remainingMoves.remove(bestMove);
		}

		return chosenMoves;
	}

	//asks both scorers to score a move and combines their points
	private int scoreMove(Pokemon pokemon, String move) {
		int offensivePoints = offensiveScorer.scoreMove(pokemon, move);
		int utilityPoints = utilityScorer.scoreMove(pokemon, move);

		return offensivePoints + utilityPoints;
	}

	//checks whether the team has the minimum roles required
	public boolean meetsTeamRequirements(ArrayList<Pokemon> team) {

		//makes ints tracking how many of each "role" there are
		int attackers = 0;
		int defenders = 0;
		int supportPokemon = 0;
		int speedControlPokemon = 0;

		for (Pokemon pokemon : team) {
			if (offensiveScorer.hasRole(pokemon)) {
				attackers++;
			}
			if (hasDefensiveRole(pokemon)) {
				defenders++;
			}
			if (utilityScorer.hasRole(pokemon)) {
				supportPokemon++;
			}
			if (utilityScorer.hasSpeedControl(pokemon)) {
				speedControlPokemon++;
			}
		}

		//the team needs at least two attackers and at least one of each other role
		return attackers >= 2 && defenders >= 1 && supportPokemon >= 1 && speedControlPokemon >= 1;
	}

	//gives more points when the team has good role coverage
	private int getTeamBalanceScore(ArrayList<Pokemon> team) {

		//makes ints tracking how many of each "role" there are
		int attackers = 0;
		int defenders = 0;
		int supportPokemon = 0;
		int speedControlPokemon = 0;
		int physicalAttackers = 0;
		int specialAttackers = 0;
		int protectionUsers = 0;

		for (Pokemon pokemon : team) {
			if (offensiveScorer.hasRole(pokemon)) {
				attackers++;
			}
			if (hasDefensiveRole(pokemon)) {
				defenders++;
			}
			if (utilityScorer.hasRole(pokemon)) {
				supportPokemon++;
			}
			if (utilityScorer.hasSpeedControl(pokemon)) {
				speedControlPokemon++;
			}

			//compares atk and spa to account for both types of damage
			if (pokemon.getAtk() > pokemon.getSpa()) {
				physicalAttackers++;
			} else if (pokemon.getSpa() > pokemon.getAtk()) {
				specialAttackers++;
			}

			if (utilityScorer.hasProtection(pokemon)) {
				protectionUsers++;
			}
		}

		int balanceScore = 0;

		//rewards the main roles the team should have and makes sure its balanced
		//takes away points if they are lacking in certain roles
		if (attackers >= 2) {
			balanceScore += 30;
		} else {
			balanceScore -= 20;
		}

		if (defenders >= 1) {
			balanceScore += 20;
		} else {
			balanceScore -= 20;
		}

		if (supportPokemon >= 1) {
			balanceScore += 20;
		} else {
			balanceScore -= 20;
		}

		if (speedControlPokemon >= 1) {
			balanceScore += 20;
		} else {
			balanceScore -= 20;
		}

		//more points for having both physical and special attackers, but ok not to
		if (physicalAttackers > 0 && specialAttackers > 0) {
			balanceScore += 12;
		}

		//more points for protection moves on several pokemon
		if (protectionUsers >= 3) {
			balanceScore += 20;
		}

		return balanceScore;
	}

	//uses hp, def, and spd for a simple estimate of a defensive pokemon
	//if greater than the designated number: 290, it has the defensive role
	private boolean hasDefensiveRole(Pokemon pokemon) {
		return pokemon.getBulk() >= 290;
	}

	//makes a short list of the roles a pokemon fulfills, a description to display for each pokemon
	//if it has the role, the name will be added to a string that will display all of the roles it fills
	public String getRoleDescription(Pokemon pokemon) {
		String roles = "";

		if (offensiveScorer.hasRole(pokemon)) {
			roles += "Offense";
		}

		if (utilityScorer.hasRole(pokemon)) {
			if (roles.length() > 0) {
				roles += ", ";
			}
			roles += "Support";
		}

		if (hasDefensiveRole(pokemon)) {
			if (roles.length() > 0) {
				roles += ", ";
			}
			roles += "Defense";
		}

		if (utilityScorer.hasSpeedControl(pokemon)) {
			if (roles.length() > 0) {
				roles += ", ";
			}
			roles += "Speed Control";
		}

		return roles;
	}
}