package Game;
public class Monster_Goblin extends SuperMonster 
{
	
	public Monster_Goblin()
	{
		name = "Goblin";
		hp = new java.util.Random().nextInt(20)+1;
		attack = 6;
		attackMessage = "The goblin hit you with his club!";
	}
}
