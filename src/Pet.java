
public class Pet {
	String name;
	int age;
	String type;
	
	Pet(String n){
		name = n;
		age = 0;
		type= "不明";
	}
	
	Pet(){
		name = "未設定";
		age = 0;
		type= "不明";
	}
	
	Pet(String n , int s){
		name = n;
		age = s;
		type ="不明";
	}
	
	Pet(String n , int s, String b){
		name = n;
		age = s;
		type =b;
	}
	void showInfo() {
		System.out.println(type+"の"+name+":"+age+"歳");
	}
	

}
