import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Random;

public class ch01 {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		//System.out.println("Hello Java 1234");
		Sample44();
		
		//System.out.print("請輸入任意鍵:");
        //String acc = sc.next();
		//System.out.print("輸入的是 : " + acc);
		
	}
	
	// 猜拳
	public static void Sample44() {
		Random rand = new Random();
		String[] hands = {"剪刀", "石頭", "布"};
		
		System.out.println("猜拳遊: 剪刀/石頭/布");
		System.out.print("請輸入你的選擇: ");
		String player = sc.next();
		
		String computer = hands[rand.nextInt(3)];
		System.out.println("電腦出: " + computer);
		
		if (player.equals(computer)) {
			System.out.println("平手!");
		} else if (
			(player.equals("剪刀") && computer.equals("布")) ||
			(player.equals("石頭") && computer.equals("剪刀")) ||
			(player.equals("布") && computer.equals("石頭")) 
		) {
			System.out.println("你贏了!");
		} else {
			System.out.println("你輸了!");
		}
	}
	// ATM 系統 (MSSQL)
	private static void Sample43() {
        ATMService atm = new ATMService();
        Account current = null;

        while (true){
            System.out.println("===== ATM System =====");
            System.out.println("1 Login");
            System.out.println("2 Deposit");
            System.out.println("3 Exit");

            int choice = sc.nextInt();

            switch(choice){
                case 1:
                    System.out.print("Account:");
                    String acc = sc.next();

                    System.out.print("Password:");
                    String pwd = sc.next();

                    current = atm.login(acc,pwd);

                    if(current != null)
                        System.out.println("Login Success");
                    else
                        System.out.println("Login Failed");

                    break;
                case 2:
                    if(current != null) {
                        System.out.print("Deposit Amount:");
                        double money = sc.nextDouble();
                        atm.deposit(current, money);
                        System.out.println("Deposit Success");
                    }

                    break;
                case 3:
                    return;
            }
        }
	}
	private static void Sample42() {
        BankService bank = new BankService();
        Account current = null;

        while(true){
            System.out.println("======ATM Pro System======");
            System.out.println("1 註冊帳戶");
            System.out.println("2 登入");
            System.out.println("3 查詢餘額");
            System.out.println("4 存款");
            System.out.println("5 提款");
            System.out.println("6 轉帳");
            System.out.println("7 交易紀錄");
            System.out.println("8 登出");
            System.out.println("9 離開");

            int choice = sc.nextInt();
            switch(choice){
                case 1:
                    System.out.print("輸入帳號:");
                    String acc = sc.next();

                    System.out.print("輸入密碼:");
                    String pwd = sc.next();

                    bank.register(acc,pwd);
                    break;
                case 2:
                    System.out.print("帳號:");
                    acc = sc.next();

                    System.out.print("密碼:");
                    pwd = sc.next();

                    current = bank.login(acc,pwd);

                    if(current != null)
                        System.out.println("登入成功");
                    else
                        System.out.println("登入失敗");

                    break;
                case 3:
                    if(current != null) { System.out.println("餘額:"+current.getBalance()); }
                    break;
                case 4:
                    if(current != null){
                        System.out.print("存款金額:");
                        double money = sc.nextDouble();

                        current.deposit(money);
                        System.out.println("存款成功");
                    }

                    break;
                case 5:
                    if(current != null){

                        System.out.print("提款金額:");
                        double money = sc.nextDouble();

                        if(current.withdraw(money))
                            System.out.println("提款成功");
                        else
                            System.out.println("餘額不足");
                    }

                    break;
                case 7:
                    if(current != null) { current.showTransactions(); }
                    break;
                case 8:
                    current = null;
                    System.out.println("已登出");
                    break;
                case 9:
                    System.out.println("系統結束");
                    return;
            }
        }
	}
	//學生管理系統
	private static void Sample41() {
		ArrayList<Student> students = new ArrayList<>();
		
		while (true) {
			System.out.println("=====學生管理系統=====");
			System.out.println("1 新增學生");
			System.out.println("2 查看學生");
			System.out.println("3 修改成績");
			System.out.println("4 刪除學生");
			System.out.println("5 離開");
			
			int choice = sc.nextInt();
			
			switch (choice)
			{
			case 1: addStudent(students); break;
			case 2: showStudents(students); break;
			case 3: updateScore(students); break;
			case 4: deleteStudent(students); break;
			case 5: System.out.println("系統結束"); return;
			}
		}
	}
	private static void addStudent(ArrayList<Student> students) {
		System.out.println("請輸入ID:"); int id = sc.nextInt();
		System.out.println("請輸入姓名:"); String name = sc.next();
		System.out.println("請輸入成績:"); int score = sc.nextInt();
		
		Student s = new Student(id, name, score);
		students.add(s);
		System.out.println("新增成功");
	}
	private static void showStudents(ArrayList<Student> students) {
		if (students.size() == 0) {
			System.out.println("沒有資料");
			return;
		}
		
		for (Student s : students) {
			System.out.println(s);
		}
	}
	private static void updateScore(ArrayList<Student> students) {
		System.out.println("請輸入學生ID:");
		int id = sc.nextInt();
		
		for (Student s : students) {
			if (s.getId() == id) {
				System.out.print("請輸入新成績:");
				int score = sc.nextInt();
				
				s.setScore(score);
				
				System.out.println("修改成功");
				return;
			}
		}
		
		System.out.println("找不到學生");
	}
	private static void deleteStudent(ArrayList<Student> students) {
		System.out.println("請輸入學生ID:");
		int id = sc.nextInt();
		
		for (Student s : students) {
			if (s.getId() == id) {
				
				students.remove(s);
				
				System.out.println("刪除成功");
				return;
			}
		}
		
		System.out.println("找不到學生");
	}
	// ATM 範例
	private static void Sample40() {
		double balance = 1000;
		
		while (true) {
			System.out.println("1 查詢餘額");
			System.out.println("2 存款");
			System.out.println("3 提款");
			System.out.println("4 離開");
			
			int choice = sc.nextInt();
			
			if (choice == 1) {
				System.out.println("餘額: " + balance);
			} else if (choice == 2) {
				System.out.println("輸入存款金額: ");
				double money = sc.nextDouble();
				
				balance += money;
			} else if (choice == 3) {
				System.out.println("輸入提款金額: ");
				double money = sc.nextDouble();
				
				if (money <= balance) {
					balance -= money;
				} else {
					System.out.println("餘額不足");	
				}
			} else if (choice == 4) {
				System.out.println("謝謝使用");
				break;
			}
			
		}
	}
	// 簡單計算機
	private static void Sample39() {
		System.out.println("請輸入第一個數字: ");
		int a = sc.nextInt();		
		System.out.println("請輸入第二個數字: ");
		int b = sc.nextInt();
		System.out.println("請輸入運算子(+ - * /): ");
		char op = sc.next().charAt(0);
		
		int result = 0;
		
		switch (op) {
		case '+': result = a + b; break;
		case '-': result = a - b; break;
		case '*': result = a * b; break;
		case '/': result = a / b; break;
		}
		
		System.out.println("結果: " + result);
	}
	//猜數字
	private static void Sample38(){
		Random r = new Random();
		int num = r.nextInt(100) + 1;
		
		//Scanner sc = new Scanner(System.in);
		
		int guess = 0;
		
		while (guess != num) {
			System.out.println("猜數字: ");
			guess = sc.nextInt();
			
			if (guess > num) {
				System.out.println("太大");
			} else if (guess < num) {
				System.out.println("太小");
			} else {
				System.out.println("猜對了");
			}
		}
	}
	//換硬幣找錢
	private static void Sample37() {
		int count = 0;
		int[] w = new int[5];
		int[] s = new int[5];
		Scanner sc = new Scanner(System.in);
		System.out.println("請輸入目前現有收銀機內,存放錢面額種類項目:");
		int n = sc.nextInt();
		
		for (int i = 0; i < n; i++) {
			System.out.println("請輸入第 " + (1 + i) + " 面額");
			w[i] = sc.nextInt();
			System.out.println("請輸入此面額數量:");
			s[i] = sc.nextInt();
		}
		
		List a1 = new ArrayList();
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < s[i]; j++) {
				a1.add(w[i] + "");
			}
		}
		
		System.out.println("\n請輸入要找的零錢金額數目");
		int money = sc.nextInt();
		
		List a2 = new ArrayList();
		for (int i = 0; i < a1.size(); i++) {
			if (money >= Integer.parseInt((String)a1.get(i))) {
				a2.add(a1.get(i));
				money = money - Integer.parseInt((String)a1.get(i));
				count++;
			}
		}
		
		System.out.println("至少要用:" + count + " 枚,用法如下:");
		int[] c = new int[n];
		
		for (int i = 0; i < 10; i++) {
			c[i] = Collections.frequency(a2, w[i] + "");
			System.out.println("面額 " + w[i] + ":" + c[i] + "枚");
		}
	}
	// 氣泡排序法
	private static void Sample36() {
		Integer data[] = {99, 16, 21, 23, 30, 49, 21, 30};
		System.out.println("排序之前:\n" + java.util.Arrays.toString(data));
		bubbleSoft(data);
		System.out.println("排序之後:\n" + java.util.Arrays.toString(data));
	}
	private static void bubbleSoft(Integer[] data) {
		System.out.println("開始排序");
		
		int aryLen = data.length;
		for (int i = 0; i < aryLen - 1; i++) {
			boolean flag = false;
			for (int j = 0; j < aryLen - 1 - i; j++) {
				// 如果索引處的元素大於 j+1 索引處的元素
				if (data[j].compareTo(data[j + 1]) > 0) {
					// 兩者位置交換
					int tmp = data[j + 1];
					data[j + 1] = data[j];
					data[j] = tmp;
					flag = true;
				}
			}
			
			System.out.println(java.util.Arrays.toString(data));
			// 如果沒發生交換步驟,代表順序已完成, 結束迴圈
			if (!flag) { break; }
		}
	}
	// 撲克牌洗牌
	private static void Sample35() {
        Shufflet.initial(); //首先先產生一副新牌
        
        System.out.println("一副新牌的初始排列如下:\n");
        Shufflet.showCard(); //顯示新牌的排列
                
        Shufflet.shuffle(); //執行洗牌步驟
       
        System.out.println("\n洗牌後的排列如下:\n");
        Shufflet.showCard();//顯示洗完牌的排列
	}
	// 找出黑色星期五
	private static void Sample34() {
		Scanner inp = new Scanner(System.in);
		
	    System.out.print("請輸入起始年分:");
	    int year = inp.nextInt();
	    System.out.print("請輸入打算輸出未來幾年:");
	    
	    int n = inp.nextInt();
	    getBlackFri(year,n);
	}
	private static void getBlackFri(int year,int n) {
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd E");
		Calendar cal = Calendar.getInstance();
		int k = 0;
		  
		while(k < n) {
			for(int i = 0; i < 12; i++) {
				cal.set(year, i,13);
				if(5 ==(cal.get(Calendar.DAY_OF_WEEK)-1)) {
		             System.out.println("黑色星期五:" + sdf.format(cal.getTime()));
				}
			}
			year++;
			k++;
		}
	}
	// 巴斯卡三角
	private static void Sample33() {
		Scanner sc = new Scanner(System.in);
		System.out.println("請輸入行數");
		int n = sc.nextInt();
		
		int[][] ary = getTriangle(n); // 得到巴斯卡三角
		print33(ary); // 列印巴斯卡三角
	}
	private static void print33(int[][] ary) { // 注入產生巴斯卡三角二位陣列物件
		for (int i = 0; i < ary.length; i++) { // 外迴圈控制行
			for (int j = 0; j <= i; j++) 
				System.out.print(ary[i][j]); // 輸入內容
			System.out.println(); // 換行
		}
	}
	// 得到巴斯卡三角方法
	private static int[][] getTriangle(int num) {
		int[][] ary = new int[num][num]; // 用二維陣列儲存
		
		for (int i = 0; i < ary.length; i++) {
			ary[i][0] = 1; // 直邊項目
			ary[i][i] = 1; // 斜邊項目
		}
		
		for (int i = 1; i < ary.length; i++) { // 外迴圈控制行數
			for (int j = 1; j <= i; j++) {		// 內迴圈控制列
				ary[i][j] = ary[i - 1][j - 1] + ary[i - 1][j]; // 目前位置正上方與左上方的和
			}
		}
		
		return ary;
	}
	// 金字塔圖案
	private static void Sample32() {
		Scanner sc = new Scanner(System.in);
		System.out.println("請輸入金字塔層數");
		int n = sc.nextInt();
		
		for (int i = 1; i <= n; i++) {
			// 根據外層行號, 輸出星號左邊空白
			for (int j = 1; j <= n - i; j++) { System.out.print(" "); }
			// 根據外層行號, 輸出星號個數
			for (int k = 1; k <= 2 * i - 1; k++) { System.out.print("*"); }
			System.out.println();
		}
	}
	// 階梯狀99乘法表
	private static void Sample31() {
		Scanner sc = new Scanner(System.in);
		System.out.println("請輸入列數");
		int n = sc.nextInt();
		
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= i; j++) 
				System.out.print(i + " * " + j + " = " + (i * j) + "\t");
			System.out.println();
		}
	}
	// 99 乘法表 (需輸入)
	private static void Sample30() {
		Scanner sc = new Scanner(System.in);
		System.out.println("請輸入列數");
		int n = sc.nextInt();
		System.out.println("請輸入行數");
		int m = sc.nextInt();

		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= m; j++) 
				System.out.print(i + " * " + j + " = " + (i * j) + "\t");
			System.out.println();
		}
	}
	// 擲骰子遊戲
	private static void fn_Dice() throws IOException {
		final int WAN = 0, Lost = 1, Mid = 2;
		boolean flag = true;
		int Outcome = Mid;
        int sum;
        int point = 0;
        
        System.out.println("擲骰子遊戲，按enter鍵開始遊戲****");
        while(true) {
         	System.in.read();
        	
        	if(flag) {
        		sum = getPoint();
        		System.out.println("第一次玩家擲出的點數和:" + sum);
        		
                switch(sum) {
                	case 7:
                    case 11:
                    	Outcome = WAN;
                        break;
                    case 2:
                    case 3:
                    case 12:
                        Outcome = Lost;
                        break;
                    default:
                    	flag = false;
                    	Outcome = Mid;
                    	point = sum;
                    	break;     
                }
        	} else {
        		sum = getPoint();

        		System.out.println("\n第二次玩家擲出點數和:"+sum);
        		if(sum == point) { 
        			Outcome = WAN;
        		} else {
        			Outcome = Lost;
                }
        	}

            if(Outcome==Mid) {
            	System.out.println("未分勝負，在擲一次****");
            } else {
            	if(Outcome==WAN) {
            		System.out.println("玩家勝");
            	} else {
                    System.out.println("玩家輸");
                }
                System.out.print("在玩一次?");

                if(System.in.read()=='n') {
                	System.out.println("遊戲結束");
                	break;
                }
                flag = true;
            }
         }
	}
	private static int getPoint() {
		int roll=((int)(Math.random() * 6) + (int)(Math.random() * 6));
        if(roll < 2) { roll=2; }

        return roll;
    }
	private static void Sample29(){
	    int[] num = new int[10];
	    System.out.print("數字: ");

	    for(int i = 0; i < num.length; i++) {
	       num[i] = i + 1;
	       System.out.print(num[i]+"; ");
	    }

	    System.out.print("\n隨機不重複產生5個亂數: ");

	    int[] Array;

	    Array = fn_getRandom(num);

	    for(int i = 0; i < 5; i++)
	       System.out.print(Array[i] + "; ");	
	}
	private static int[] fn_getRandom(int[] num) {
	    int[] arr = new int[5];
	    int n;
	    for (int i = 0; i < arr.length; i++) {
	        n = (int)(Math.random() * (10 - i));
	        arr[i] = num[n];
	        
	        for (int j = n; j < num.length - 1; j++) {
	            num[j] = num[j+1];
	        }
	    }
	    return arr;
	}
	private static void Sample28() {
		Circle moon = new Circle();
		Circle moon2 = new Circle();

		moon.radius = moon2.radius = 2;
		moon2.pi = 3;

		moon.show_area();
		moon2.show_area();
	}
	private static void Sample27() {
		int score[][] = {{9,14,6,18,2,10},{18,32,65,27,30,17}};
		
		fn_largest(score);
	}
	private static void fn_largest(int arr[][]) {
		int max = arr[0][0];
		for(int i = 0; i < arr.length; i++) {
			  for(int j = 0; j < arr[i].length; j++) {
				  if(max<arr[i][j]) { max = arr[i][j]; }
			  }
		}
		System.out.println("largest num = " + max);
	}
	private static void Sample26() {
		int i = fn_printStar(9);
		System.out.println(i + "個星星");
	}
	private static int fn_printStar(int n) {
		for(int i = 0; i < 2 * n; i++) { System.out.print("*"); }
		System.out.print("\n");
		return 2 * n;
	}
	private static void Sample25() {
		int a[][][]={  //設定2x4x3的陣列
			      		{ {15,85,36}, {30,14,37}, {47,23,96}, {19,39,51} },
			      		{ {22,16,51}, {97,30,12}, {68,77,26}, {57,32,76} }
			         };
		int i, j, k;
		int max = a[0][0][0], min = a[0][0][0];
		
		for(i = 0; i < a.length; i++) {
			for(j = 0; j < a[i].length; j++) {
			    for(k = 0; k < a[i][j].length; k++) {
			    	System.out.println("score[" + i + "][" + j + "][" + k + "]=" + a[i][j][k]);
	                        
			    	if(max > a[i][j][k]) { max = a[i][j][k]; }
			    	if(min < a[i][j][k]) { min = a[i][j][k]; }
			    }
			}
		}
		
		System.out.println("max= "+max);
		System.out.println("min= "+min);
	}
	private static void Sample24() {
		int i, j;
		int score[][]={{15, 25, 30, 17}, {22, 52, 10, 8}};
		
		for(i = 0; i < score.length; i++) {
		   for(j = 0; j < score[i].length; j++) { //這此運用到取得第i列的元素個數
		      System.out.println("score[" + i + "][" + j + "]=" + score[i][j]);
		   }
		}
		System.out.println("陣列行數：" + score.length);
	}
	// 氣泡排序法
	private static void Sample23() {
		int i, min, max;
		int a[] = {22, 15, 89, 74, 3};
		
		min = max = a[0]; // 先將 min, max 分別設為陣列第一個元素
		
		for (i = 0; i < a.length; i++) {
			System.out.print(a[i] + " ");  //印出陣列值
			
			if (a[i] > max) { max = a[i]; }
			if (a[i] < min) { min = a[i]; }
		}
		
		System.out.println("\nmax = " + max);
		System.out.println("min = " + min);	
	}
	private static void Sample22() {
		int i;
		int a[] = {10, 20, 30};
		
		for (i = 0; i < a.length; i++) 
			System.out.println("a[" + i + "]=" + a[i]);
		System.out.println("字串長度 : " + a.length);
	}
	private static void Sample21() {
		Scanner scn = new Scanner(System.in);
		int a = 50, b = 20;
		
		System.out.print("a = " + a + ", b = " + b + ", 請輸入運算符號 : ");
		char oper = scn.next().charAt(0); // 取得第一個字元
		
		switch (oper) {
		case '+':
			System.out.println(a + " + " + b + " = " + (a + b));
			break;
		case '-':
			System.out.println(a + " - " + b + " = " + (a - b));
			break;
		case '*':
			System.out.println(a + " * " + b + " = " + (a * b));
			break;
		case '/':
			System.out.println(a + " / " + b + " = " + (a / b));
			break;
		default:
			System.out.println("不清楚此運算符號");
		}
	}
	// 99 乘法表
	private static void Sample20() {
		int i, j;
		
		for (i = 1; i <= 9; i++) {
			for (j = 1; j <= 9; j++) 
				System.out.print(i + " * " + j + " = " + (i * j) + "\t");
			System.out.println();
		}
	}
	private static void Sample19() {
		Scanner scn = new Scanner(System.in);
		int n, i = 1, sum = 0;
		
		do {
			System.out.print("請輸入值");
			n = scn.nextInt();
		} while (n < 1); 	// 輸入值要大於0, 否則一直要求輸入
		
		do {
			sum += i++; 
		} while (i <= n);	// 計算 sum = sum + 1, i 再加 1
		
		System.out.println("1+2+...+" + n + "=" + sum);
	}
	private static void Sample18() {
		int n = 0, sum = 0;
		
		while (n <= 20) {
			System.out.println("n = " + n + ", sum = " + sum);
			n++;
			sum+=n;
		}
	}
	private static void Sample17() {
		int sum = 0;
		
		for (int i = 1; i <= 10; i++) {
			sum += i;
			System.out.println("i = " + i + ", sum = " + sum);
		}
	}
 	private static void Sample16() {
		int a = 19, b = 10, max;
		
		max = (a > b?a:b);
		
		System.out.println("a = " + a + ", b = " + b);
		System.out.println(max + " 為最大的數");
	}
	private static void Sample15() {
		char ch = 'X';
		short s = -5;
		int i = 6;
		float f = 9.7f;
		double d = 1.76;
		
		System.out.print("(s * ch) - (d / f) * (i + f) = ");
		System.out.println((s * ch) - (d / f) * (i + f));
	}
	private static void Sample14() {
		int a = 59;
		
		if ((a < 0) || (a > 100))
			System.out.println("輸入成績錯誤");
		
		if ((a < 60) && (a >49))
			System.out.println("需要補考");
	}
	private static void Sample13() {
		int a = 5, b = 5, c;
		
		System.out.println("a = " + a + ", b = " + b);
		c = a++; // 相當於 c=a, a=a+1
		System.out.println("c = " + c + ", a = " + a);
		c = b++; // 相當於 c=b, b=b+1
		System.out.println("c = " + c + ", b = " + b);
	}
	private static void Sample12() {
		boolean a = true;
		byte b = Byte.MIN_VALUE;
		
		System.out.println("a = " + a + " ,!a = " + (!a));
		System.out.println("b = " + b + " ,~a = " + (~b));
	}
	private static void Sample11() {
		int apple = 19;
		
		System.out.println("Before value apple is " + apple);
		apple = apple + 1;
		System.out.println("After value apple is " + apple);
	}
	private static void Sample10() {
		Scanner sc = new Scanner(System.in); // 宣告 Scanner 變數
		System.out.print("請輸入姓名");
		String str = sc.nextLine();			// 輸入字串後存入str內
		
		char ch = str.charAt(2); 	// 取得字串中第2個字元
		System.out.print(ch); 		// 印出第2個字元
	}
	private static void Sample9() {
		Scanner sc = new Scanner(System.in); // 宣告 Scanner 變數
		String name;
		int age;
		
		System.out.print("請輸入姓名");
		name = sc.nextLine();			
		
		System.out.print("請輸入年齡");
		age = sc.nextInt();
		
		
		System.out.print("歡迎你," + name + ". 您目前 ");
		System.out.println(age + " 歲");
	
	}
	private static void Sample8() {
		Scanner sc = new Scanner(System.in); // 宣告 Scanner 變數
		System.out.print("請輸入姓名");
		String str = sc.nextLine();			// 輸入字串後存入str內
		System.out.println("歡迎你," + str);
	}
	private static void Sample1() {
		System.out.println("Hello Java");
	}
	private static void Sample2() {
		int num = 7;
		
		System.out.print("I have " + num + " books. ");
		System.out.println("You have " + num + " books, too");
	}
	private static void Sample3() {
		long lmax = java.lang.Long.MAX_VALUE;
		int imax = java.lang.Integer.MAX_VALUE;
		short smax = Short.MAX_VALUE;
		byte bmax = Byte.MAX_VALUE;
		
		System.out.println("Max value of Long : " + lmax);
		System.out.println("Max value of Int : " + imax);
		System.out.println("Max value of Short : " + smax);
		System.out.println("Max value of Byte : " + bmax);
	}
	private static void Sample4() {
		char ch1 = 71;
		char ch2 = 'G';
		char ch3 = '\u0047';
		
		System.out.println("ch1 = " + ch1);
		System.out.println("ch2 = " + ch2);
		System.out.println("ch3 = " + ch3);
	}
	private static void Sample5() {
		char ch1 = '\"';     // 將ch1設為雙引號
		char ch2 = '\74';    // 以8進位設定字元變數
		char ch3 = '\u003e'; // 以16進位設定字元變數
		
		System.out.println(ch1 + "Example" + ch1);
		System.out.println("\"Example\""); // 無使用變數,直接帶入跳脫序列
		System.out.println(ch2 + "Time is money!" + ch3);
		
		char ch4 = 074;
		char ch5 = 0x3e;
		
		System.out.println(ch4 + "Time is money!" + ch5);
	}
	private static void Sample6() {
		int a = 45;
		float b = 2.3f;
		
		System.out.println("a = " + a + " , b = " + b);
		System.out.println("a/b = " + (a/b));
	}
	private static void Sample7() {
		int a = 25;
		int b = 9;
		
		System.out.println("a = " + a + " , b = " + b);
		System.out.println("a/b = " + a/b);
		System.out.println("(float)a/b = " + (float)a/b); // 將a轉成浮點數,再除以b
		System.out.println("a/(float)b = " + a/(float)b);
		System.out.println("(float)a/(float)b = " + (float)a/(float)b);
	}
}