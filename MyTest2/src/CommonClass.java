import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Random;


//撲克牌類別
class Card {
 private int suit;//花色
 private char Number;//牌面數字
 public int getSuit() {
     return suit;
 }
 public void setSuit(int suit) {
     this.suit = suit;
 }
 public char getNumber() {
     return Number;
 }
 public void setNumber(char number) {
     Number = number;
 }   
}

class Shufflet {
	static Card[] OneCard = new Card[52];//Card物件-->儲存每張撲克的花色,數字
   
  //顯示樸克牌
	static void showCard() {
	    int i, j;
	    String s = ""; //代表花色
	    
	    for (i = 0,j = 0;i < 52; i++,j++) {//初始排列-->撲克牌執行迴圈一遍
	    	if(j % 13 == 0) { //控制每種花色一行
	    		System.out.print("\n");
	        }
	              
	    	switch(OneCard[i].getSuit()) {//設計根據花色屬性,顯示花色符號
	    		case 1: s = "\u2660"; break; // 黑桃
	    		case 2: s = "\u2665"; break; // 紅心
	    		case 3: s = "\u2663"; break; // 梅花
	    		case 4: s = "\u2666"; break; // 方塊
	    		default:
	    	}
	              
	    	System.out.print(" "+s+OneCard[i].getNumber());
	    }
	    
	    System.out.println("\n");
	}
	
  //設計洗牌步驟的方法
  static void shuffle() {
  	int i,j;
      Card tempcard = new Card();   //交換過程中臨時備份用
      Random r = new Random(); //使用隨機產生任意數字
      
      for(i = 0; i < 52; i++) {//切換52次牌
      	j = r.nextInt(52);  //搭配隨機產生的數字從52牌抽取
      	tempcard = OneCard[j];  //換牌
      	OneCard[j] = OneCard[i];
      	OneCard[i] = tempcard;
      }
  }
  
   //重新產生一副新牌
  static void initial() {
  	int i, temp;
      int suit = 0;
      
      for(i = 0; i < 52; i++) { //執行迴圈重新產生52張牌
      	if(i % 13 == 0) { //每13張改變花色
      		suit++;  //花色改變
          }
      	
          Card t = new Card(); //重新產生一副樸克牌物件
          t.setSuit(suit);//儲存花色
          temp = i % 13; //牌面數字不可超過13
           
          switch(temp) { //定義數字對應的牌面
          	case 0:
          		t.setNumber('A'); // 數字0--->代表 A
                  break;
              case 9:
                  t.setNumber('O'); //數字9--->代表 10
                  break;
              case 10:
                  t.setNumber('J'); //數字10--->代表 J
                  break;
              case 11:
                  t.setNumber('Q'); //數字11--->代表 Q
                  break;
              case 12:
                  t.setNumber('K'); //數字12--->代表 K
                  break;
              default:
                  t.setNumber((char)(temp+'1')); //其他數字 --->自動加1成牌面數字
          }
           
          OneCard[i] = t;
       }
   }
}

class Student {
	private int id;
	private String name;
	private int score;
	
	public Student(int id, String name, int score) {
		this.id = id;
		this.name = name;
		this.score = score;
	}
	
	public int getId() { return id; }
	public String getName() { return name; }
	public int getScore() { return score; }
	public void setScore(int score) { this.score = score; }
	public String toString() { return id + " " + name + " " + score; }
}

class Transaction {
	private String type;
	private double amount;
	
	public Transaction(String type, double amount) {
		this.type = type;
		this.amount = amount;
	}
	
	public String getType() {	return type; }
	public double getAmount() { return amount; }
	public String toString() { return type + " : " + amount; }
}

class Account {
	private String accountNumber;
	private String password;
	private double balance;
	
	private ArrayList<Transaction> trans = new ArrayList<>();
	
	public Account(String acc, String pwd, double bal) {
		accountNumber = acc;
		password = pwd;
		balance = bal;
	}
	
	public String getAccountNumber() { return accountNumber; }
	public boolean login(String pwd) { return password.equals(pwd); }
	public double getBalance() { return balance; }
	public void deposit(double amount) {
		balance += amount;
		trans.add(new Transaction("Depost", amount));
	}
	public boolean withdraw(double amount) {
		if (amount <= balance) {
			balance -= amount;
			trans.add(new Transaction("Withdraw", amount));
			
			return true;
		}
		return false;
	}
	public void showTransactions() {
		for (Transaction t : trans) {
			System.out.println(t);
		}
	}
}
class BankService {
	private ArrayList<Account> accounts = new ArrayList<>();
	
	//public BankService() { }
	
	public void register(String acc, String pwd) {
		accounts.add(new Account(acc, pwd, 0));
		System.out.println("帳戶建立成功");
	}
	
	public Account login(String acc, String pwd) {
		for (Account a : accounts) {
			if (a.getAccountNumber().equals(acc) && a.login(pwd)) {
				return a;
			}
		}
		
		return null;
	}
	
	public Account findAccount(String acc) {
		for (Account a : accounts) {
			if (a.getAccountNumber().equals(acc)) {
				return a;
			}
		}		
		
		return null;
	}
}
class FileManager {
	
	private static final String FilePath = "d:/white/accounts.txt";
	
	public void saveAccount(String data) {
		try {
			FileWriter fw = new FileWriter(FilePath, true);
			
			fw.write(data + "\n");
			fw.close();
		} catch (Exception e) { System.out.println("儲存失敗"); }
	}
	
	public static void readFile() {
		try {
			BufferedReader br = new BufferedReader(new FileReader(FilePath));
			String line;
			
			while((line = br.readLine()) != null) { System.out.println(line); }
			br.close();
		} catch (Exception e) { System.out.println("讀取失敗"); }
		
	}
}

class DBConnection {
	public static Connection getConnection() {
      try {
          String url = "jdbc:sqlserver://localhost:1433;databaseName=ATMSystem";
          String user = "sa";
          String password = "1234";

          return DriverManager.getConnection(url,user,password);
      } catch(Exception e) { e.printStackTrace(); }

      return null;
	}
}
class AccountDAO {
	
	public Account login(String acc, String pwd){
	   try {
         Connection conn = DBConnection.getConnection();
         String sql = "SELECT * FROM accounts WHERE account_number=? AND password=?";

         PreparedStatement ps = conn.prepareStatement(sql);

         ps.setString(1,acc);
         ps.setString(2,pwd);

         ResultSet rs = ps.executeQuery();
         if(rs.next()){
             return new Account(rs.getString("account_number"), rs.getString("password"), rs.getDouble("balance"));
         }

     } catch (Exception e) { e.printStackTrace(); }

     return null;
	}
	
	public void updateBalance(String acc,double balance){
      try {
          Connection conn = DBConnection.getConnection();
          String sql = "UPDATE accounts SET balance=? WHERE account_number=?";

          PreparedStatement ps = conn.prepareStatement(sql);
          ps.setDouble(1,balance);
          ps.setString(2,acc);
          ps.executeUpdate();
      } catch(Exception e) { e.printStackTrace(); }
  }
}

class TransactionDAO {
  public void addTransaction(String acc,String type,double amount) {
      try{
          Connection conn = DBConnection.getConnection();

          String sql = "INSERT INTO transactions(account_number,type,amount) VALUES(?,?,?)";

          PreparedStatement ps = conn.prepareStatement(sql);
          ps.setString(1,acc);
          ps.setString(2,type);
          ps.setDouble(3,amount);
          ps.executeUpdate();

      } catch(Exception e) { e.printStackTrace(); }
  }
}

class ATMService {
	private AccountDAO accountDAO = new AccountDAO();
	private TransactionDAO transDAO = new TransactionDAO();
	
	public Account login(String acc, String pwd) {
		return accountDAO.login(acc, pwd);
	}
	public void deposit(Account acc, double amount) {
		double newBalance = acc.getBalance() + amount;
		accountDAO.updateBalance(acc.getAccountNumber(), newBalance);
		transDAO.addTransaction(acc.getAccountNumber(), "Deposit", amount);
	}
}

class Circle{  //定義類別Circle
	double pi = 3.14;
	double radius;

	void show_area() {
		System.out.println("面積= "+ (pi * radius * radius));
	}
	
    void set_r(double r) {   //set_r 函數，用來設定半徑
        radius = r;    //此處的r為區域變數，因此只會在此set_r函數中使用，離開將無效
    }
}
public class CommonClass {

}
