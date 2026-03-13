package androidx.multidex;

import com.raonsecure.oms.auth.o.oms_db;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.zip.CRC32;
import java.util.zip.ZipException;
import okhttp3.internal.http2.h;

/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f23211a = 22;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f23212b = 101010256;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f23213c = 16384;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f23214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f23215b;

        a() {
        }
    }

    f() {
    }

    static long a(RandomAccessFile randomAccessFile, a aVar) throws IOException {
        CRC32 crc32 = new CRC32();
        long j7 = aVar.f23215b;
        randomAccessFile.seek(aVar.f23214a);
        byte[] bArr = new byte[16384];
        int i7 = randomAccessFile.read(bArr, 0, (int) Math.min(h.f150229p, j7));
        while (i7 != -1) {
            crc32.update(bArr, 0, i7);
            j7 -= (long) i7;
            if (j7 == 0) {
                break;
            }
            i7 = randomAccessFile.read(bArr, 0, (int) Math.min(h.f150229p, j7));
        }
        return crc32.getValue();
    }

    static a b(RandomAccessFile randomAccessFile) throws IOException {
        long length = randomAccessFile.length();
        long j7 = length - 22;
        if (j7 < 0) {
            throw new ZipException("File too short to be a zip file: " + randomAccessFile.length());
        }
        long j8 = length - 65558;
        long j9 = j8 >= 0 ? j8 : 0L;
        int iReverseBytes = Integer.reverseBytes(f23212b);
        do {
            randomAccessFile.seek(j7);
            if (randomAccessFile.readInt() == iReverseBytes) {
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                a aVar = new a();
                aVar.f23215b = ((long) Integer.reverseBytes(randomAccessFile.readInt())) & 4294967295L;
                aVar.f23214a = ((long) Integer.reverseBytes(randomAccessFile.readInt())) & 4294967295L;
                return aVar;
            }
            j7--;
        } while (j7 >= j9);
        throw new ZipException("End Of Central Directory signature not found");
    }

    static long c(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, oms_db.f122482u);
        try {
            return a(randomAccessFile, b(randomAccessFile));
        } finally {
            randomAccessFile.close();
        }
    }
}
