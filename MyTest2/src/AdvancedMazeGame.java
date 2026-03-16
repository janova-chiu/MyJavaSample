import java.util.*;

public class AdvancedMazeGame {

    static final int SIZE = 6;

    static char[][] map = new char[SIZE][SIZE];

    static int playerX = 0;
    static int playerY = 0;

    static int hp = 30;
    static int maxHp = 30;

    static int attack = 5;

    static int level = 1;
    static int exp = 0;

    static int potions = 1;

    static Random rand = new Random();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        initMap();

        System.out.println("=== Java 迷宮探索 RPG ===");

        while (true) {

            printMap();

            System.out.println("HP:" + hp + "/" + maxHp +
                    " ATK:" + attack +
                    " LV:" + level +
                    " EXP:" + exp +
                    " 藥水:" + potions);

            System.out.println("W/A/S/D 移動 | P 使用藥水");

            String input = sc.nextLine().toUpperCase();

            if (input.equals("P")) {
                usePotion();
                continue;
            }

            movePlayer(input);

            if (hp <= 0) {
                System.out.println("你死在迷宮中...");
                break;
            }

            char tile = map[playerY][playerX];

            if (tile == 'M') {
                fightMonster();
                map[playerY][playerX] = '.';
            }

            else if (tile == 'T') {
                trap();
                map[playerY][playerX] = '.';
            }

            else if (tile == 'H') {
                System.out.println("找到藥水!");
                potions++;
                map[playerY][playerX] = '.';
            }

            else if (tile == 'B') {
                System.out.println("找到寶藏! 你贏了!");
                break;
            }
        }
    }

    static void initMap() {

        for (int i = 0; i < SIZE; i++)
            for (int j = 0; j < SIZE; j++)
                map[i][j] = '.';

        map[SIZE - 1][SIZE - 1] = 'B';

        for (int i = 0; i < 5; i++)
            placeRandom('M');

        for (int i = 0; i < 3; i++)
            placeRandom('T');

        for (int i = 0; i < 2; i++)
            placeRandom('H');
    }

    static void placeRandom(char c) {

        int x, y;

        do {

            x = rand.nextInt(SIZE);
            y = rand.nextInt(SIZE);

        } while (map[y][x] != '.');

        map[y][x] = c;
    }

    static void printMap() {

        System.out.println();

        for (int y = 0; y < SIZE; y++) {

            for (int x = 0; x < SIZE; x++) {

                if (x == playerX && y == playerY)
                    System.out.print("P ");

                else
                    System.out.print(map[y][x] + " ");
            }

            System.out.println();
        }

        System.out.println();
    }

    static void movePlayer(String move) {

        int newX = playerX;
        int newY = playerY;

        switch (move) {

            case "W":
                newY--;
                break;

            case "S":
                newY++;
                break;

            case "A":
                newX--;
                break;

            case "D":
                newX++;
                break;

            default:
                System.out.println("指令錯誤");
                return;
        }

        if (newX < 0 || newX >= SIZE || newY < 0 || newY >= SIZE) {

            System.out.println("撞牆了!");

            return;
        }

        playerX = newX;
        playerY = newY;
    }

    static void fightMonster() {

        int monsterHp = 10 + rand.nextInt(6);

        System.out.println("遇到怪物!");

        while (monsterHp > 0 && hp > 0) {

            int playerDamage = attack + rand.nextInt(3);
            int monsterDamage = 2 + rand.nextInt(3);

            monsterHp -= playerDamage;
            hp -= monsterDamage;

            System.out.println("你造成 " + playerDamage + " 傷害");
            System.out.println("怪物剩餘 " + Math.max(monsterHp, 0));

            System.out.println("怪物攻擊你 " + monsterDamage);
            System.out.println("你剩餘HP " + Math.max(hp, 0));
        }

        if (hp > 0) {

            System.out.println("打敗怪物!");

            gainExp(20);

            if (rand.nextInt(100) < 40) {

                potions++;

                System.out.println("怪物掉落藥水!");
            }
        }
    }

    static void trap() {

        int damage = 4 + rand.nextInt(4);

        hp -= damage;

        System.out.println("踩到陷阱! 受到 " + damage + " 傷害");
    }

    static void gainExp(int value) {

        exp += value;

        if (exp >= level * 50) {

            level++;

            exp = 0;

            maxHp += 10;

            attack += 2;

            hp = maxHp;

            System.out.println("升級了! 等級 " + level);
        }
    }

    static void usePotion() {

        if (potions <= 0) {

            System.out.println("沒有藥水!");

            return;
        }

        potions--;

        hp += 15;

        if (hp > maxHp)
            hp = maxHp;

        System.out.println("使用藥水恢復 15 HP");
    }
}