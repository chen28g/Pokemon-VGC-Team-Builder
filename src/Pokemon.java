import java.util.ArrayList;

public class Pokemon {

	//helps store the data for each individual pokemon
	private String name;
	private int hp;
	private int atk;
	private int def;
	private int spa;
	private int spd;
	private int spe;
	private ArrayList<String> moves;

	//constructors
	public Pokemon(String name, int hp, int atk, int def, int spa, int spd, int spe, ArrayList<String> moves) {
		this.name = name;
		this.hp = hp;
		this.atk = atk;
		this.def = def;
		this.spa = spa;
		this.spd = spd;
		this.spe = spe;
		this.moves = new ArrayList<>(moves);
	}

	//getters
	public String getName() {
		return name;
	}
	public int getHp() {
		return hp;
	}
	public int getAtk() {
		return atk;
	}
	public int getDef() {
		return def;
	}
	public int getSpa() {
		return spa;
	}
	public int getSpd() {
		return spd;
	}
	public int getSpe() {
		return spe;
	}
	public ArrayList<String> getMoves() {
		return new ArrayList<>(moves);
	}

	//estimates the "bulk" of a pokemon by adding hp, def, and spd
	public int getBulk() {
		return hp + def + spd;
	}
}