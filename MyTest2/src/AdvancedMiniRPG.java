import java.util.*;

class Character {
    String name;
    String job;
    int hp, maxHp, attack, skillAttack, level=1, exp=0;
    Random rand = new Random();

    public Character(String name, String job){
        this.name=name; this.job=job;
        switch(job){
            case "戰士": maxHp = 120; attack = 15; skillAttack = 30; break;
            case "法師": maxHp = 80; attack = 10; skillAttack = 40; break;
            case "弓箭手": maxHp = 100; attack = 12; skillAttack = 25; break;
            default: maxHp = 100; attack = 10; skillAttack = 20; break;
        }
        hp=maxHp;
    }

    public boolean isAlive(){ return hp > 0; }

    public int normalAttack(){
        int dmg = attack + rand.nextInt(6);
        if(rand.nextInt(100) < 10){ dmg *= 2; System.out.println(name+" 發動暴擊!"); }
        return dmg;
    }

    public int useSkill(){ return skillAttack + rand.nextInt(11); }

    public void gainExp(int e){
        exp += e;
        if(exp >= level * 50){
            level++; exp = 0; maxHp += 10; attack += 2; skillAttack += 3; hp = maxHp;
            System.out.println(name + " 升級了! 現在等級 " + level + "，血量 " + maxHp + " 攻擊 " + attack);
        }
    }
}

class Monster {
    String name; int hp, maxHp, attack; Random rand = new Random();
    public Monster(String name, int hp, int attack){ this.name = name; this.hp = hp; this.maxHp = hp; this.attack = attack; }
    public boolean isAlive(){ return hp > 0; }
    public int attack(){ return attack + rand.nextInt(5); }
}

public class AdvancedMiniRPG {
    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();
    static List<String> items = new ArrayList<>();

    public static void main(String[] args){
        System.out.println("文字 RPG 進階版!");
        System.out.print("輸入角色名稱: "); String pname = sc.nextLine();
        System.out.println("選擇職業: 1.戰士 2.法師 3.弓箭手");
        int choice = sc.nextInt(); sc.nextLine();
        String job = choice == 1 ? "戰士" : choice == 2 ? "法師" : "弓箭手";
        Character player = new Character(pname,job);

        System.out.println("角色建立完成: "+pname+" ("+job+")");

        for(int wave = 1; wave <= 5; wave++){
            Monster monster = wave<5?generateMonster() : new Monster("大 Boss",150,20);
            System.out.println("\n第 " + wave + " 波怪物出現: " + monster.name + " (HP:"+monster.hp+")");

            battle(player, monster);
            if(!player.isAlive()){ System.out.println("你被擊敗了...遊戲結束!"); return; }
            player.gainExp(30 + wave * 10);
        }

        System.out.println("恭喜! 你打敗了所有怪物!");
    }

    static Monster generateMonster(){
        String[] names = {"哥布林","食人花","狼人","骷髏兵"};
        int idx = rand.nextInt(names.length);
        int hp = 50 + rand.nextInt(51);
        int atk = 8 + rand.nextInt(6);
        return new Monster(names[idx], hp, atk);
    }

    static void battle(Character player, Monster monster){
        while(player.isAlive() && monster.isAlive()){
            System.out.println("\n玩家 HP: " + player.hp + "/" + player.maxHp + "  怪物 HP: " + monster.hp + "/" + monster.maxHp);
            System.out.println("背包道具: " + items);
            System.out.println("選擇行動: 1.普通攻擊 2.技能攻擊 3.使用道具 4.逃跑");
            int action=sc.nextInt();
            switch(action){
                case 1:
                    int dmg = player.normalAttack();
                    monster.hp -= dmg; 
                    System.out.println(player.name + " 對 " + monster.name + " 造成 " + dmg + " 傷害!"); 
                    break;
                case 2:
                    dmg = player.useSkill(); 
                    monster.hp -= dmg;
                    System.out.println(player.name + " 使用技能對 " + monster.name + " 造成 " + dmg + " 傷害!"); 
                    break;
                case 3: 
                	useItem(player); 
                	continue;
                case 4: 
                	if(rand.nextInt(100) < 50) { 
                		System.out.println("成功逃跑!"); 
                		return; 
                	} else 
                		System.out.println("逃跑失敗!"); 
                	break;
                default: 
                	System.out.println("無效選項"); 
                	continue;
            }

            if(monster.isAlive()){
                int mdmg = monster.attack(); 
                player.hp -= mdmg;
                System.out.println(monster.name + " 攻擊 " + player.name + " 造成 " + mdmg + " 傷害!");
            } else {
                System.out.println("擊敗 "+monster.name+"!");
                if (rand.nextInt(100) < 50) { 
                	String item = "回血藥水"; 
                	items.add(item); 
                	System.out.println("掉落道具: "+item); 
                }
                if (rand.nextInt(100) < 30) { 
                	String item = "攻擊藥水"; 
                	items.add(item); 
                	System.out.println("掉落道具: "+item); 
                }
            }
        }
    }

    static void useItem(Character player){
        if (items.isEmpty()){ System.out.println("背包空!"); return; }
        
        System.out.println("選擇道具使用:");
        for (int i = 0; i < items.size(); i++) 
        	System.out.println((i+1) + ". " + items.get(i));
        
        int idx = sc.nextInt() - 1;
        if (idx < 0 || idx >= items.size()) { 
        	System.out.println("編號錯誤"); 
        	return; 
        }
        
        String item = items.remove(idx);
        switch(item) {
            case "回血藥水": 
            	player.hp += 30; 
            	if (player.hp > player.maxHp) 
            		player.hp = player.maxHp; 
            	System.out.println(player.name + " 恢復 30 HP"); 
            	break;
            case "攻擊藥水": 
            	player.attack += 5; 
            	System.out.println(player.name + " 攻擊力增加 5"); 
            	break;
        }
    }
}