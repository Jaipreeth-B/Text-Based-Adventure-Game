package Game;

public class Monster_Dragon extends SuperMonster
{
	public Monster_Dragon()
	{
		name = "Dragon";
		hp = new java.util.Random().nextInt(2000)+1000;
		attack = 3000;
		attackMessage = "Dragon used Fire Breath! ";
	}
	
}
