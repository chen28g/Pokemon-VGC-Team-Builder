public class OffensiveMoveScorer extends MoveScorer {

	//checks whether a pokemon is considered offensive; true if either atk or spa is "high" (120+)
	@Override
	public boolean hasRole(Pokemon pokemon) {
		if (pokemon.getAtk() >= 120 || pokemon.getSpa() >= 120) {
			return true;
		}
		return false;
	}

	//gives offensive score for one move for one pokemon
	@Override
	public int scoreMove(Pokemon pokemon, String moveName) {
		int score = 0;

		//checks whether this move is a physical attack
		if (isPhysicalMove(moveName)) {

			//these 2 moves: body press + foul play, have special conditions 
			//body press uses def, so check def instead of atk
			if (moveName.equalsIgnoreCase("Body Press")) {
				if (pokemon.getDef() >= 115) {
					score += 5;
				}
			}
			//foul play uses the opponent's atk stat, so will add lower point value
			//won't use the user's atk stat as a check
			else if (moveName.equalsIgnoreCase("Foul Play")) {
				score += 1;
			}

			//this physical attack fits well if the user's atk is higher than spa
			else if (pokemon.getAtk() >= pokemon.getSpa()) {
				score += 4;

				//adds more points if atk is especially high
				if (pokemon.getAtk() >= 125) {
					score += 2;
				}
			} else {
				//decreases the score if spa is higher than atk
				score -= 2;
			}
		}

		//compares special attacks with the pokemon's spa and atk
		if (isSpecialMove(moveName)) {
			//if the user's spa is higher than their atk it gains more points
			if (pokemon.getSpa() >= pokemon.getAtk()) {
				score += 4;

				//adds more points if spa is especially high
				if (pokemon.getSpa() >= 125) {
					score += 2;
				}
			} else {
				//lowers the score if atk is higher than spa
				score -= 2;
			}
		}

		//physical setup moves are scored higher with an atk greater than their spa
		if (isPhysicalSetup(moveName) && pokemon.getAtk() >= pokemon.getSpa()) {
			score += 6;
		}

		//special setup moves are scored higher with an spa greater than their atk
		if (isSpecialSetup(moveName) && pokemon.getSpa() >= pokemon.getAtk()) {
			score += 6;
		}

		//returns this move's total offensive points to TeamBuilder
		return score;
	}
}