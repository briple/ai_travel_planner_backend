package com.lll.travelplanner.util;


import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import java.security.SecureRandom;
import java.util.Locale;
import java.util.Random;

import static com.google.common.base.Preconditions.checkArgument;


/**
 * @author Kunduin
 */

public class RandomString {

    public static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public static final String LOWER = UPPER.toLowerCase(Locale.ENGLISH);
    public static final String DIGITS = "0123456789";
    public static final String ALPHA_NUM = UPPER + LOWER + DIGITS;

    private final Random random;
    private final char[] symbols;
    private final char[] buf;

    public RandomString(
            @Positive int length,
            @NotNull Random random,
            @NotBlank String symbols) {
        checkArgument(symbols.length() >= 2);

        this.random = random;
        this.symbols = symbols.toCharArray();
        this.buf = new char[length];
    }

    public RandomString(int length, Random random) {
        this(length, random, ALPHA_NUM);
    }

    public RandomString(int length) {
        this(length, new SecureRandom());
    }

    public RandomString(int length, String symbols) {
        this(length, new SecureRandom(), symbols);
    }

    public RandomString() {
        this(16);
    }

    public String nextString() {
        for (int i = 0; i < buf.length; i++) {
            buf[i] = symbols[random.nextInt(symbols.length)];
        }
        return new String(buf);
    }
}
