package com.example.livrable2.Utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ValidationUsername {

    private static final Pattern VALID_USERNAME_REGEX = Pattern.compile("^[A-Z0-9-]{8,}$", Pattern.CASE_INSENSITIVE);

    public static boolean checkUsername(String username) {

        Matcher matcher = VALID_USERNAME_REGEX.matcher(username);

        return matcher.matches();
    }
}