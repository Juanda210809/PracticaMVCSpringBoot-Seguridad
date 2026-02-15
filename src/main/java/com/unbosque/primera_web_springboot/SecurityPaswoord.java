package com.unbosque.primera_web_springboot;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class SecurityPaswoord {
	public static void main(String[] args) {

		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		String rawPaswoord= "pasword";
		String encoderPaswoord = encoder.encode(rawPaswoord);
		
		System.out.println(encoderPaswoord);
	}

}
