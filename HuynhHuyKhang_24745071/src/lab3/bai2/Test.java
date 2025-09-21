package lab3.bai2;

public class Test {
	public static void main(String[] args) {
        Ban ban = new Ban("B01", ChatLieu.GO, KichCo.LON, 4, 2.0, 1.0);
        Ghe ghe1 = new Ghe("G01", ChatLieu.NHUA, KichCo.VUA, 4, true);
        Ghe ghe2 = new Ghe("G02", ChatLieu.KIMLOAI, KichCo.NHO, 3, false);

        System.out.println(ban);
        System.out.println(ghe1);
        System.out.println(ghe2);
    }
}
