import java.util.*;
import java.lang.*;
public class game {
	int lvl, atk, hlth, hitm, def;
	double exp;
	game(int atk,int hlth,int def) {
		lvl = 1;
		this.exp=0;
		this.atk = atk;
		this.hlth = hlth;
		hitm = 5;
		this.def = def;
	}//Display stats
	void show(int i) {
		System.out.println("health = " + hlth + "\nattack = " + atk + "\nlevel = " + lvl + "\nDefence = " + def);
		if(i==0)
		System.out.println("Health items = " + hitm+"\nCurrent experience = "+exp);
	}
	public static void main(String ar[]) {
		Scanner sc = new Scanner(System.in);
		game  player = new game(15,30,5);
		//inf loop for continous gameplay
		mai:
		for (;;) {
			int k = 0;
			game enemy = new game(9+player.lvl,19+player.lvl,(player.lvl-1)*2);
			//inf loop for new enemies
			con:
			for (;;) {
				System.out.println("Player details:");
				player.show(0);
				System.out.println("\nEnemy details");
				enemy.show(1);
				//Choose option
				choice(player,enemy);
				//check kill
				if (enemy.hlth <= 0) {
					System.out.println("\nENEMY DEFEATED\n");
					double ex=Math.floor((Math.random()+2)*(enemy.lvl*4)*2);
					System.out.println("Gained experience : "+ex);
					player.exp+=ex;
					//inf loop to give exp
					for(;;)
					{
					if(player.exp>(player.lvl*10))
					{
					player.exp-=(player.lvl*10);
					System.out.println("LEVEL UP");
					if(player.lvl==1);
					else
					player.hlth=30*(1+(1/player.lvl));
					enemy.lvl=(int)(player.lvl+Math.random()+0.5);
					player.atk+=player.lvl%10;
					player.hlth+=player.lvl%4+5;
					player.lvl++;
					}
					else
					continue mai;
					}
				}
				System.out.println("Enemy turn");
				int dlt = (int)(Math.random());
				switch(dlt)
				{
					case 0: k=enemy.attack(player.def)-4;
					System.out.println(k+" Damage dealt");
					player.hlth-=k;
					//check death
					if(player.hlth<=0)
					{
					System.out.println("YOU DIED");
					System.out.println("New game?");
					char jjj=(char)sc.next().charAt(0);
					if(jjj=='y'||jjj=='Y')
					main(ar);
					else
					System.exit(0);
					}
					break;
					case 1: enemy.def+=1;
					System.out.println("Defence up");
					enemy.show(1);
					break;
				}
			}
		}
	}
	static void choice(game player,game enemy){
		Scanner sc=new Scanner(System.in);
		int k;
		System.out.println("\nInput your choice:\na for attacking,d to increase defence,h to heal(consumes health potion to increase health by 10)");
				System.out.println("Input any number to exit");
				char op = sc.next().charAt(0);
				switch (op) {
				case 'a':
				case 'A':
					k = player.attack(enemy.def);
					System.out.println(k+" Damage dealt");
					enemy.hlth-=k;
					break;
					case 'D':
					case 'd': player.def+=1;
					System.out.println("Defence up");
					break;
					case 'h':
					case 'H':
					player.hitm--;
					player.hlth+=10;
					player.show(0);
					break;
					default:System.out.println("Thank you for playing");
					System.exit(0);
				}
	}
	int attack(int d) {
		int dlt = (int)((Math.random() + 0.5) * atk * (1 + (lvl / 10))-(d/3));
		return dlt;
	}
}