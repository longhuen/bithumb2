package org.spongycastle.crypto.prng;

/* JADX INFO: loaded from: classes6.dex */
public class ThreadedSeedGenerator {

    private class SeedGenerator implements Runnable {
        private volatile int counter;
        private volatile boolean stop;

        private SeedGenerator() {
            this.counter = 0;
            this.stop = false;
        }

        public byte[] generateSeed(int i7, boolean z7) {
            Thread thread = new Thread(this);
            byte[] bArr = new byte[i7];
            this.counter = 0;
            this.stop = false;
            thread.start();
            if (!z7) {
                i7 *= 8;
            }
            int i8 = 0;
            for (int i9 = 0; i9 < i7; i9++) {
                while (this.counter == i8) {
                    try {
                        Thread.sleep(1L);
                    } catch (InterruptedException unused) {
                    }
                }
                i8 = this.counter;
                if (z7) {
                    bArr[i9] = (byte) (i8 & 255);
                } else {
                    int i10 = i9 / 8;
                    bArr[i10] = (byte) ((bArr[i10] << 1) | (i8 & 1));
                }
            }
            this.stop = true;
            return bArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            while (!this.stop) {
                this.counter++;
            }
        }
    }

    public byte[] generateSeed(int i7, boolean z7) {
        return new SeedGenerator().generateSeed(i7, z7);
    }
}
