package com.tictactec.ta.lib.test;

import junit.framework.Assert;
import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

/* JADX INFO: loaded from: classes5.dex */
public class e extends TestCase {
    public e(String str) {
        super(str);
    }

    public static Test a() {
        return new TestSuite(e.class);
    }

    public void b() {
        com.tictactec.ta.lib.h hVar = new com.tictactec.ta.lib.h();
        hVar.f127439a = 2;
        Assert.assertTrue(true);
        hVar.f127439a = 1;
        Assert.assertTrue(true);
    }

    protected void setUp() throws Exception {
    }

    protected void tearDown() throws Exception {
    }
}
