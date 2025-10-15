
public class PetApp {

	public static void main(String[] args) {

		Pet n1 = new Pet("ポチ");
		Pet n2 = new Pet("ミケ");
		Pet n3 = new Pet("ハナ", 3 );
		Pet n4 = new Pet();
		Pet n5 = new Pet("モモ", 2 ,"うさぎ");
		
		n1.showInfo();
		n2.showInfo();
		n3.showInfo();
		n4.showInfo();
		n5.showInfo();
	}

}
