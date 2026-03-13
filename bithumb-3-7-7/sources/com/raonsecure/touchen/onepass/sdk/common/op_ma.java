package com.raonsecure.touchen.onepass.sdk.common;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class op_ma implements op_i {
    @Override // com.raonsecure.touchen.onepass.sdk.common.op_i
    public String J() {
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

    @Override // com.raonsecure.touchen.onepass.sdk.common.op_i
    public String M() {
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

    @Override // com.raonsecure.touchen.onepass.sdk.common.op_i
    public synchronized String c() {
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
