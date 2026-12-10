public class UtilityMoveScorer extends MoveScorer {

	//checks whether a pokemon is considered supportive; true if the pokemon has at least two support or speed-control options
	@Override
	public boolean hasRole(Pokemon pokemon) {
		int supportingMoveCount = 0;

		//checks each move the pokemon has
		for (String move : pokemon.getMoves()) {
			//counts both support moves and speed control moves as useful
			if (isSupportMove(move) || isSpeedControlMove(move)) {
				supportingMoveCount++;
			}
		}

		//returns true if at least two useful utility options were found
		if (supportingMoveCount >= 2) {
			return true;
		}
		return false;
	}

	//gives one move its utility score for this pokemon
	@Override
	public int scoreMove(Pokemon pokemon, String moveName) {
		int score = 0;

		//a support move is more valuable on a pokemon with a support role, therefore its given a higher score
		if (isSupportMove(moveName)) {
			if (hasRole(pokemon)) {
				score += 6;
			} else {
				score += 2;
			}
		}

		//speed control helps the team move first and is thus given utility points
		if (isSpeedControlMove(moveName)) {
			score += 6;
		}

		//protection moves get a higher score on "bulky" pokemon
		if (isProtectionMove(moveName)) {
			if (pokemon.getBulk() >= 290) {
				score += 4;
			} else {
				score += 2;
			}
		}

		//defensive setup moves are more useful on "bulky" pokemon
		if (isDefensiveSetup(moveName)) {
			if (pokemon.getBulk() >= 290) {
				score += 5;
			} else {
				score += 1;
			}
		}

		//returns this move's total utility score back to TeamBuilder
		return score;
	}
}