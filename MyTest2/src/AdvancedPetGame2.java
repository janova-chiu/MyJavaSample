import java.io.*;
import java.util.*;

enum PetType { DOG, CAT, DRAGON }
enum ItemType { FOOD, TOY, MEDICINE }

class Item implements Serializable {
    private static final long serialVersionUID = 1L;
    String name;
    ItemType type;
    
    public Item(String name, ItemType type){
        this.name = name;
        this.type = type;
    }
}

class Pet implements Serializable {
    private static final long serialVersionUID = 1L;
    String name;
    PetType type;
    int age = 0;
    int hunger = 5;
    int happiness = 5;
    int energy = 5;
    boolean sick = false;
    transient Random rand = new Random();

    public Pet(String name, PetType type){
        this.name = name;
        this.type = type;
        this.rand = new Random();
    }

    public void feed(){
        hunger -= 2;
        if (hunger < 0) hunger = 0;
        System.out.println(name + " 吃飽了! 飢餓度: " + hunger);
    }

    public void play(){
        if(energy <= 0) {
            System.out.println(name + " 太累了，不能玩耍!");
            return;
        }
        
        happiness += 2;
        energy -= 1;
        if (happiness > 10) happiness = 10;
        System.out.println(name + " 玩得很開心! 快樂度: " + happiness);
    }

    public void sleep(){
        energy += 3;
        hunger += 1;
        if (energy > 10) energy = 10;
        if (hunger > 10) hunger = 10;
        System.out.println(name + " 睡飽了! 活力: " + energy + "，飢餓度: " + hunger);
    }

    public void useItem(Item item){
        switch (item.type){
            case FOOD: feed(); break;
            case TOY: play(); break;
            case MEDICINE: sick = false; System.out.println(name + " 已治癒生病!"); break;
        }
    }

    public void status(){
        System.out.println("----- " + name + " 的狀態 -----");
        System.out.println("種類: " + type + "  年齡: " + age);
        System.out.println("飢餓度: " + hunger + "  快樂度: " + happiness + "  活力: " + energy);
        System.out.println("生病: " + (sick ? "是" : "否"));
        System.out.println("---------------------------");
    }

    public void tick(List<Pet> pets, List<Item> inventory){
        if (rand == null) rand = new Random();
        hunger += rand.nextInt(2);
        happiness -= rand.nextInt(2);
        energy -= rand.nextInt(2);
        if (hunger > 10) hunger = 10;
        if (happiness < 0) happiness = 0;
        if (energy < 0) energy = 0;
        age += 1;

        // 隨機事件
        int event = rand.nextInt(100);
        if (event < 5) { 
        	sick = true; 
        	System.out.println(name + " 生病了!"); 
        } else if (event < 10) { 
        	happiness += 2; 
        	if(happiness > 10) happiness = 10; 
        	System.out.println(name + " 找到禮物!"); 
        } else if (event < 15 && pets.size() > 1) {
            Pet target = pets.get(rand.nextInt(pets.size()));
            if (target != this) { 
            	happiness +=1; 
            	target.happiness +=1; 
            	System.out.println(name + " 與 " + target.name + " 互動快樂值增加!"); 
            }
        }
        else if(event < 20){
            Item item = new Item("隨機食物", ItemType.FOOD);
            inventory.add(item);
            System.out.println(name + " 得到一個隨機道具: "+item.name);
        }
    }

    public boolean isAlive(){ return hunger < 10 && energy > 0; }
}

public class AdvancedPetGame2 {

    private static final String SAVE_FILE = "D:/white/pets2.dat";
    private static List<Pet> pets;
    private static List<Item> inventory;

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        // 載入遊戲
        if (new File(SAVE_FILE).exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(SAVE_FILE))){
                pets = (List<Pet>) ois.readObject();
                inventory = (List<Item>) ois.readObject();
                System.out.println("已載入上次的寵物!");
            } catch(Exception e) {
                System.out.println("載入失敗，從頭開始!");
                pets = createPets(sc);
                inventory = new ArrayList<>();
            }
        } else {
            pets = createPets(sc);
            inventory = new ArrayList<>();
        }

        System.out.println("遊戲開始!");

        while (true) {
            System.out.println("\n=== 寵物狀態 ===");
            for (int i = 0; i < pets.size(); i++){
                System.out.print((i+1)+". "); 
                pets.get(i).status();
            }
            System.out.println("背包道具數量: "+inventory.size());
            System.out.println("選擇行動: 1.餵食 2.玩耍 3.睡覺 4.比賽 5.使用道具 6.存檔 7.結束遊戲");
            System.out.print("輸入選項: ");
            int action = sc.nextInt();

            if (action == 7) { System.out.println("遊戲結束!"); break; }
            else if (action == 6) { saveGame(); continue; }

            Pet pet = null;
            if (action >= 1 && action <= 5){
                System.out.print("選擇寵物編號: ");
                int idx = sc.nextInt() - 1;
                if(idx < 0 || idx >= pets.size()){ System.out.println("編號無效!"); continue; }
                pet = pets.get(idx);
            }

            switch (action){
                case 1: pet.feed(); break;
                case 2: pet.play(); break;
                case 3: pet.sleep(); break;
                case 4: compete(pets, sc); break;
                case 5: useItem(pet, sc); break;
                default: System.out.println("無效選項"); continue;
            }

            for (Pet p:pets) p.tick(pets, inventory);

            for (Pet p:pets) { 
            	if (!p.isAlive()) { 
            		System.out.println(p.name+" 無法承受，遊戲結束!"); 
            		sc.close(); 
            		return; 
            	} 
            }
        }

        sc.close();
    }

    private static List<Pet> createPets(Scanner sc){
        List<Pet> list = new ArrayList<>();
        int num = Math.min(5,2);
        for(int i = 1; i <= num; i++){
            System.out.print("請幫寵物 " + i + " 取名: ");
            String name = sc.next();
            
            System.out.println("選擇寵物種類: 1.狗  2.貓  3.龍");
            int choice = sc.nextInt();
            PetType type;
            switch(choice) { 
            	case 1: type = PetType.DOG; break; 
            	case 2: type = PetType.CAT; break; 
            	case 3: type = PetType.DRAGON; break; 
            	default: type = PetType.DOG;
            }
            list.add(new Pet(name,type));
        }
        return list;
    }

    private static void saveGame(){
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SAVE_FILE))){
            oos.writeObject(pets);
            oos.writeObject(inventory);
            System.out.println("遊戲已存檔!");
        } catch(Exception e){ System.out.println("存檔失敗!"); }
    }

    private static void compete(List<Pet> pets, Scanner sc){
        if(pets.size() < 2){ System.out.println("寵物太少，無法比賽!"); return; }
        
        System.out.println("選擇比賽類型: 1.快樂 2.活力");
        int type = sc.nextInt();
        Random rand = new Random();
        int idx1 = rand.nextInt(pets.size());
        int idx2;
        
        do { 
        	idx2 = rand.nextInt(pets.size()); 
        } while(idx2 == idx1);

        Pet p1 = pets.get(idx1);
        Pet p2 = pets.get(idx2);
        System.out.println(p1.name + " vs " + p2.name);

        int val1 = (type == 1? p1.happiness: p1.energy) + rand.nextInt(3);
        int val2 = (type == 1? p2.happiness: p2.energy) + rand.nextInt(3);
        System.out.println(p1.name+" = " + val1 + "  " + p2.name+" = " + val2);

        if (val1 > val2) { 
        	System.out.println(p1.name + " 獲勝!"); 
        	p1.happiness += 1; 
        	if (p1.happiness > 10) p1.happiness = 10; 
        } else if (val2 > val1) { 
        	System.out.println(p2.name + " 獲勝!"); 
        	p2.happiness += 1; 
        	if (p2.happiness > 10) p2.happiness = 10; 
        } else 
        	System.out.println("平手!");
    }

    private static void useItem(Pet pet, Scanner sc){
        if (inventory.isEmpty()){ System.out.println("背包空"); return; }
        
        System.out.println("選擇道具使用:");
        for (int i = 0; i < inventory.size(); i++) 
        	System.out.println((i+1) + ". " + inventory.get(i).name);
        
        int idx = sc.nextInt() - 1;
        if (idx < 0 || idx >= inventory.size()) { System.out.println("編號錯誤"); return; }
        
        Item item = inventory.remove(idx);
        pet.useItem(item);
    }
}
