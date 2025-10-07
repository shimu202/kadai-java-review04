package animal;

public class Review04 {

	public static void main(String[] args) {
		Animal animal01 = new Animal("田中 太郎", 25);
		animal01.say();
		Human tanaka = new Human("田中 太郎", 25, "電車");
		tanaka.think();

		Animal animal02 = new Animal("鈴木 次郎", 30);
		animal02.say();
		Human suzuki = new Human("鈴木 次郎", 30, "野球");
		suzuki.think();

		Animal animal03 = new Animal("佐藤 花子", 20);
		animal03.say();
		Human satou = new Human("佐藤 花子", 20, "映画");
		satou.think();

	}

}
