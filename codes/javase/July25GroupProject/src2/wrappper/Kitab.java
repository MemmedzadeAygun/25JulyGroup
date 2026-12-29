package wrappper;

public record Kitab(String bashliq, String muellif, int sehifeSayi) {

	
	public static void main(String[] args) {
		Kitab kitab = new Kitab("Java Esaslari", "Eli Hesenov", 250);
		boolean uzun = kitab.uzun();
		System.out.println(uzun);
		System.out.println(kitab.bashliq);
	}
	
	boolean uzun() {
		return this.sehifeSayi > 200;
	}
}
