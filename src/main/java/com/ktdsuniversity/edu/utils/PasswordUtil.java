package com.ktdsuniversity.edu.utils;

import java.security.SecureRandom;

public final class PasswordUtil {
	private static final SecureRandom SECURE_RANDOM = new SecureRandom();

	private PasswordUtil() {
	}

	public static String createTemporaryPassword() {
		String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		String lower = "abcdefghijklmnopqrstuvwxyz";
		String digit = "0123456789";
		String all = upper + lower + digit;

		StringBuilder password = new StringBuilder();
		password.append(randomChar(upper));
		password.append(randomChar(lower));
		password.append(randomChar(digit));

		for (int i = 3; i < 8; i++) {
			password.append(randomChar(all));
		}

		return shufflePassword(password);
	}

	private static String shufflePassword(StringBuilder password) {
		for (int i = password.length() - 1; i > 0; i--) {
			int randomIndex = SECURE_RANDOM.nextInt(i + 1);
			char temp = password.charAt(i);

			password.setCharAt(i, password.charAt(randomIndex));
			password.setCharAt(randomIndex, temp);
		}

		return password.toString();
	}

	private static char randomChar(String chars) {
		return chars.charAt(SECURE_RANDOM.nextInt(chars.length()));
	}
}
