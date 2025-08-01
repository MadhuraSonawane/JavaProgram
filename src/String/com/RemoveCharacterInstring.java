package String.com;

import java.util.Iterator;

public class RemoveCharacterInstring {

	public static void main(String[] args) {

		String str = "adbf@#$% sjdhvs &*%*$^@$^@&@%Q%E%EDTHBDXFBX";

		str = str.replaceAll("[^a-zA-Z0-9]", " ");

		System.out.println(str);
	}

}
