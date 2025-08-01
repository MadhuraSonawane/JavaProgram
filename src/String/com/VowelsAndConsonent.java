package String.com;

import java.util.Iterator;

public class VowelsAndConsonent {
	
	public static void main(String[] args) {
		
		String s= "testing";
		int vowel =0;
		int conso=0;
		
		s= s.toLowerCase();
		
		for (int i = 0; i < s.length(); i++) {
			
			char c = s.charAt(i);
			
			if(c>= 'a' && c <= 'z') {
				
				if( c == 'a' || c=='e' || c=='i'|| c=='o'|| c=='u') {
					
					vowel++;
				}else {
					
					conso++;
				}
				
			}
			
		}
		
		System.out.println("vowel :" +vowel);
		System.out.println("conso :" +conso);
		
	}

}