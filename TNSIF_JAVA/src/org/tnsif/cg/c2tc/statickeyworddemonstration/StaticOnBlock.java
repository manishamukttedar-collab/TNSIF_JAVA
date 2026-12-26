package org.tnsif.cg.c2tc.statickeyworddemonstration;

class LudoApp
{
	static int maxplayers;
	static int tokensPerplayer;
	String playerName;
	
	//static block
	static
	{
		maxplayers = 4;
		tokensPerplayer =4;
		System.out.println("Static block : Ludo rules loaded");
		
	}
	LudoApp(String playerName)
	{
		this.playerName=playerName;
		System.out.println("Constructor :" +playerName + " joined");
		
	}
	void showplayer()
	{
		System.out.println(playerName +"  has "+tokensPerplayer+" token");
	}
}

public class StaticOnBlock {

	public static void main(String[] args) {
		LudoApp ludo1 = new LudoApp("Manisha");
		LudoApp ludo2 = new LudoApp("Meena");
		
		ludo1.showplayer();
		ludo2.showplayer();
		
		System.out.println("Max players :"+LudoApp.maxplayers);
		
		
		
		
		
		// TODO Auto-generated method stub

	}

}
