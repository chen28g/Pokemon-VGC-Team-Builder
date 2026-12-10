import java.util.ArrayList;

public abstract class MoveScorer {

	//creates many array lists to store moves that belong to each category
	ArrayList<String> physicalMoves = new ArrayList<>();
	ArrayList<String> specialMoves = new ArrayList<>();
	ArrayList<String> physicalSetupMoves = new ArrayList<>();
	ArrayList<String> specialSetupMoves = new ArrayList<>();
	ArrayList<String> defensiveSetupMoves = new ArrayList<>();
	ArrayList<String> supportMoves = new ArrayList<>();
	ArrayList<String> speedControlMoves = new ArrayList<>();
	ArrayList<String> protectionMoves = new ArrayList<>();

	//fills the array lists when a scorer object is created
	public MoveScorer() {
		addPhysicalMoves();
		addSpecialMoves();
		addSetupMoves();
		addSupportMoves();
		addSpeedControlMoves();
		addProtectionMoves();
	}

	//scorer subclasses will override these 2 methods
	//they are to get the determine whether a pokemon has a certain role and score each move
	public abstract boolean hasRole(Pokemon pokemon);
	public abstract int scoreMove(Pokemon pokemon, String moveName);

	//these methods check whether a move is in a certain category
	public boolean isPhysicalMove(String move) {
		return isInList(move, physicalMoves);
	}
	public boolean isSpecialMove(String move) {
		return isInList(move, specialMoves);
	}
	public boolean isPhysicalSetup(String move) {
		return isInList(move, physicalSetupMoves);
	}
	public boolean isSpecialSetup(String move) {
		return isInList(move, specialSetupMoves);
	}
	public boolean isDefensiveSetup(String move) {
		return isInList(move, defensiveSetupMoves);
	}
	public boolean isSupportMove(String move) {
		return isInList(move, supportMoves);
	}
	public boolean isSpeedControlMove(String move) {
		return isInList(move, speedControlMoves);
	}
	public boolean isProtectionMove(String move) {
		return isInList(move, protectionMoves);
	}

	//checks whether the pokemon has at least one speed control move
	public boolean hasSpeedControl(Pokemon pokemon) {
		for (String move : pokemon.getMoves()) {
			if (isSpeedControlMove(move)) {
				return true;
			}
		}
		return false;
	}

	//checks whether the pokemon has at least one protection move
	public boolean hasProtection(Pokemon pokemon) {
		for (String move : pokemon.getMoves()) {
			if (isProtectionMove(move)) {
				return true;
			}
		}
		return false;
	}

	//adds physical attacks to the physical move list
	private void addPhysicalMoves() {
		physicalMoves.add("Acrobatics");
		physicalMoves.add("Aqua Jet");
		physicalMoves.add("Assurance");
		physicalMoves.add("Brave Bird");
		physicalMoves.add("Close Combat");
		physicalMoves.add("Crunch");
		physicalMoves.add("Darkest Lariat");
		physicalMoves.add("Dragon Claw");
		physicalMoves.add("Dragon Tail");
		physicalMoves.add("Drain Punch");
		physicalMoves.add("Dual Wingbeat");
		physicalMoves.add("Earthquake");
		physicalMoves.add("Extreme Speed");
		physicalMoves.add("Fake Out");
		physicalMoves.add("Feint");
		physicalMoves.add("Flare Blitz");
		physicalMoves.add("Gunk Shot");
		physicalMoves.add("High Horsepower");
		physicalMoves.add("Ice Fang");
		physicalMoves.add("Ice Punch");
		physicalMoves.add("Iron Head");
		physicalMoves.add("Knock Off");
		physicalMoves.add("Kowtow Cleave");
		physicalMoves.add("Last Respects");
		physicalMoves.add("Liquidation");
		physicalMoves.add("Low Kick");
		physicalMoves.add("Poison Jab");
		physicalMoves.add("Population Bomb");
		physicalMoves.add("Psychic Fangs");
		physicalMoves.add("Quick Attack");
		physicalMoves.add("Rock Slide");
		physicalMoves.add("Rock Tomb");
		physicalMoves.add("Scale Shot");
		physicalMoves.add("Stomping Tantrum");
		physicalMoves.add("Sucker Punch");
		physicalMoves.add("Superpower");
		physicalMoves.add("Throat Chop");
		physicalMoves.add("U-turn");
		physicalMoves.add("Waterfall");
		physicalMoves.add("Wave Crash");
		physicalMoves.add("Body Press");
		physicalMoves.add("Foul Play");
	}

	//adds special attacks to the special moves list
	private void addSpecialMoves() {
		specialMoves.add("Air Slash");
		specialMoves.add("Ancient Power");
		specialMoves.add("Aura Sphere");
		specialMoves.add("Blast Burn");
		specialMoves.add("Blizzard");
		specialMoves.add("Bug Buzz");
		specialMoves.add("Burning Jealousy");
		specialMoves.add("Clanging Scales");
		specialMoves.add("Dark Pulse");
		specialMoves.add("Dazzling Gleam");
		specialMoves.add("Discharge");
		specialMoves.add("Draco Meteor");
		specialMoves.add("Dragon Pulse");
		specialMoves.add("Earth Power");
		specialMoves.add("Electro Shot");
		specialMoves.add("Energy Ball");
		specialMoves.add("Flamethrower");
		specialMoves.add("Flash Cannon");
		specialMoves.add("Giga Drain");
		specialMoves.add("Heat Wave");
		specialMoves.add("Hurricane");
		specialMoves.add("Hydro Pump");
		specialMoves.add("Hyper Beam");
		specialMoves.add("Hyper Voice");
		specialMoves.add("Ice Beam");
		specialMoves.add("Leaf Storm");
		specialMoves.add("Light of Ruin");
		specialMoves.add("Matcha Gotcha");
		specialMoves.add("Moonblast");
		specialMoves.add("Muddy Water");
		specialMoves.add("Mystical Fire");
		specialMoves.add("Overheat");
		specialMoves.add("Psychic");
		specialMoves.add("Psyshock");
		specialMoves.add("Scorching Sands");
		specialMoves.add("Shadow Ball");
		specialMoves.add("Sludge Bomb");
		specialMoves.add("Sludge Wave");
		specialMoves.add("Snarl");
		specialMoves.add("Solar Beam");
		specialMoves.add("Steel Beam");
		specialMoves.add("Struggle Bug");
		specialMoves.add("Thunderbolt");
		specialMoves.add("Twin Beam");
		specialMoves.add("Water Pulse");
		specialMoves.add("Water Spout");
		specialMoves.add("Weather Ball");
		specialMoves.add("Electroweb");
		specialMoves.add("Icy Wind");
	}

	//adds setup moves to their respective lists
	private void addSetupMoves() {
		physicalSetupMoves.add("Bulk Up");
		physicalSetupMoves.add("Coil");
		physicalSetupMoves.add("Dragon Dance");
		physicalSetupMoves.add("Shell Smash");
		physicalSetupMoves.add("Swords Dance");

		specialSetupMoves.add("Calm Mind");
		specialSetupMoves.add("Clangorous Soul");
		specialSetupMoves.add("Nasty Plot");
		specialSetupMoves.add("Quiver Dance");
		specialSetupMoves.add("Shell Smash");

		defensiveSetupMoves.add("Bulk Up");
		defensiveSetupMoves.add("Calm Mind");
		defensiveSetupMoves.add("Coil");
		defensiveSetupMoves.add("Iron Defense");
	}

	//adds support moves to the support moves list
	//these moves help by supporting the team such as disrupting opponents 
	private void addSupportMoves() {
		supportMoves.add("Ally Switch");
		supportMoves.add("Coaching");
		supportMoves.add("Disable");
		supportMoves.add("Encore");
		supportMoves.add("Eerie Impulse");
		supportMoves.add("Fake Out");
		supportMoves.add("Follow Me");
		supportMoves.add("Helping Hand");
		supportMoves.add("Imprison");
		supportMoves.add("Leech Seed");
		supportMoves.add("Life Dew");
		supportMoves.add("Parting Shot");
		supportMoves.add("Perish Song");
		supportMoves.add("Pollen Puff");
		supportMoves.add("Quash");
		supportMoves.add("Rage Powder");
		supportMoves.add("Roar");
		supportMoves.add("Sleep Powder");
		supportMoves.add("Spicy Extract");
		supportMoves.add("Strength Sap");
		supportMoves.add("Taunt");
		supportMoves.add("Will-O-Wisp");
		supportMoves.add("Yawn");
		supportMoves.add("Snarl");
		supportMoves.add("Struggle Bug");
	}

	//adds all speed control moves to the speed control list
	//helps the user's side move first in some fashion
	private void addSpeedControlMoves() {
		speedControlMoves.add("Electroweb");
		speedControlMoves.add("Icy Wind");
		speedControlMoves.add("Tailwind");
		speedControlMoves.add("Trick Room");
	}

	//adds protection moves to the protection list
	//these moves help shield the user or the team
	private void addProtectionMoves() {
		protectionMoves.add("Aurora Veil");
		protectionMoves.add("Detect");
		protectionMoves.add("King's Shield");
		protectionMoves.add("Light Screen");
		protectionMoves.add("Protect");
		protectionMoves.add("Quick Guard");
		protectionMoves.add("Reflect");
		protectionMoves.add("Wide Guard");
	}

	//searches a category list for a move name, checking if the move is in that list
	private boolean isInList(String name, ArrayList<String> names) {
		for (String item : names) {
			if (item.equalsIgnoreCase(name)) {
				return true;
			}
		}
		return false;
	}
}