package com.raonsecure.oms.asm.utility;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class RandomKeyGenerator {
    public static final int KEY_SIZE = 20;
    public static final int NUMBER_KEY_SIZE = 20;
    public static final int NUMBER_SEQ_KEY_SIZE = 20;

    public String nextKey() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jNextLong = new SecureRandom().nextLong();
        String upperCase = Long.toHexString(((jCurrentTimeMillis & jNextLong) | new SecureRandom().nextLong()) ^ new SecureRandom().nextLong()).toUpperCase();
        int length = upperCase.length();
        while (length < 20) {
            StringBuilder sbInsert = new StringBuilder().insert(0, upperCase);
            length++;
            sbInsert.append(new SecureRandom().nextInt(10));
            upperCase = sbInsert.toString();
        }
        return upperCase;
    }

    public String nextNumberKey() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jNextLong = new SecureRandom().nextLong();
        String string = Long.toString(Math.abs(((jCurrentTimeMillis & jNextLong) | new SecureRandom().nextLong()) ^ new SecureRandom().nextLong()));
        int length = string.length();
        while (length < 20) {
            StringBuilder sbInsert = new StringBuilder().insert(0, string);
            length++;
            sbInsert.append(new SecureRandom().nextInt(10));
            string = sbInsert.toString();
        }
        return string;
    }

    public synchronized String nextSeqNumberKey() {
        long jCurrentTimeMillis;
        String string;
        try {
            Thread.sleep(1L);
            jCurrentTimeMillis = System.currentTimeMillis();
        } catch (InterruptedException unused) {
            jCurrentTimeMillis = 0;
        }
        string = Long.toString(jCurrentTimeMillis);
        int length = string.length();
        while (length < 20) {
            StringBuilder sbInsert = new StringBuilder().insert(0, string);
            length++;
            sbInsert.append(new SecureRandom().nextInt(10));
            string = sbInsert.toString();
        }
        return string;
    }
}
