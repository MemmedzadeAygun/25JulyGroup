package wrappper;

import java.util.Arrays;

public class Main {
	public static void main(String[] args) {
		
		Gun[] gunler = Gun.values();
		
//		System.out.println(Arrays.toString(gunler));
		
		for (Gun gun : gunler) {
			System.out.println(gun.name());
			System.out.println(gun.ordinal());
		}
		
//		Gun gun = Gun.BAZAR;
//		
//		switch (gun) {
//		case BAZAR_ERTESI, CERSENBE_AXSAMI, CERSENBE, CUME_AXSAMI, CUME:
//			System.out.println("Ise get");
//			break;
//		case SENBE, BAZAR:
//			System.out.println("Istirahet et!");
//			break;
//		}
	}
}
