package com.posicube.reader;

import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import com.xshield.dc;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class JsonObject {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Object> f118616a = new HashMap();

    private byte[] a(Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        return sb.toString().getBytes(Charset.forName(dc.m991(-622093026)));
    }

    public void clear() {
        for (Map.Entry<String, Object> entry : this.f118616a.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof JsonObject) {
                ((JsonObject) value).delete(entry.getKey());
            } else if (value instanceof StringBuffer) {
                StringBuffer stringBuffer = (StringBuffer) this.f118616a.get(entry.getKey());
                for (int i7 = 0; i7 < stringBuffer.length(); i7++) {
                    stringBuffer.setCharAt(i7, '0');
                }
                stringBuffer.delete(0, stringBuffer.length());
            }
        }
        this.f118616a.clear();
    }

    public void delete(String str) {
        if (!(this.f118616a.get(str) instanceof JsonObject)) {
            if (this.f118616a.get(str) instanceof StringBuffer) {
                StringBuffer stringBuffer = (StringBuffer) this.f118616a.get(str);
                for (int i7 = 0; i7 < stringBuffer.length(); i7++) {
                    stringBuffer.setCharAt(i7, '0');
                }
                stringBuffer.delete(0, stringBuffer.length());
                return;
            }
            return;
        }
        for (Map.Entry<String, Object> entry : ((JsonObject) this.f118616a.get(str)).f118616a.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof JsonObject) {
                ((JsonObject) value).delete(entry.getKey());
            } else if (value instanceof StringBuffer) {
                StringBuffer stringBuffer2 = (StringBuffer) value;
                for (int i8 = 0; i8 < stringBuffer2.length(); i8++) {
                    stringBuffer2.setCharAt(i8, '0');
                }
                stringBuffer2.delete(0, stringBuffer2.length());
            }
        }
    }

    public int getLength() {
        int length = 1;
        boolean z7 = true;
        for (Map.Entry<String, Object> entry : this.f118616a.entrySet()) {
            int i7 = 0;
            if (z7) {
                z7 = false;
            } else {
                length++;
            }
            int length2 = length + 1 + entry.getKey().length() + 2;
            if (entry.getValue() instanceof JsonObject) {
                length = length2 + ((JsonObject) entry.getValue()).getLength();
            } else if (entry.getValue() instanceof StringBuffer) {
                StringBuffer stringBuffer = (StringBuffer) entry.getValue();
                int length3 = stringBuffer.length();
                char[] cArr = new char[length3];
                stringBuffer.getChars(0, length3, cArr, 0);
                ByteBuffer byteBufferEncode = Charset.forName(dc.m991(-622093026)).encode(CharBuffer.wrap(cArr));
                int iLimit = length2 + byteBufferEncode.limit();
                for (int i8 = 0; i8 < byteBufferEncode.limit(); i8++) {
                    byteBufferEncode.put(i8, oms_ab.f122604t);
                }
                while (i7 < length3) {
                    cArr[i7] = '0';
                    i7++;
                }
                byteBufferEncode.clear();
                length = iLimit + 2;
            } else {
                byte[] bArrA = a(entry.getValue());
                length = length2 + bArrA.length;
                while (i7 < bArrA.length) {
                    bArrA[i7] = oms_ab.f122604t;
                    i7++;
                }
            }
        }
        return length + 1;
    }

    public void put(String str, StringBuffer stringBuffer) {
        this.f118616a.put(str, stringBuffer);
    }

    public int stringify(ByteBuffer byteBuffer) {
        byteBuffer.put((byte) 123);
        boolean z7 = true;
        for (Map.Entry<String, Object> entry : this.f118616a.entrySet()) {
            int i7 = 0;
            if (z7) {
                z7 = false;
            } else {
                byteBuffer.put((byte) 44);
            }
            byteBuffer.put((byte) 34);
            byteBuffer.put(entry.getKey().getBytes());
            byteBuffer.put((byte) 34);
            byteBuffer.put((byte) 58);
            Object value = entry.getValue();
            if (value instanceof JsonObject) {
                ((JsonObject) value).stringify(byteBuffer);
            } else if (value instanceof StringBuffer) {
                byteBuffer.put((byte) 34);
                StringBuffer stringBuffer = (StringBuffer) value;
                int length = stringBuffer.length();
                char[] cArr = new char[length];
                stringBuffer.getChars(0, length, cArr, 0);
                ByteBuffer byteBufferEncode = Charset.forName(dc.m991(-622093026)).encode(CharBuffer.wrap(cArr));
                byte[] bArr = new byte[byteBufferEncode.limit()];
                byteBufferEncode.get(bArr);
                byteBuffer.put(bArr);
                for (int i8 = 0; i8 < byteBufferEncode.limit(); i8++) {
                    byteBufferEncode.put(i8, oms_ab.f122604t);
                    bArr[i8] = oms_ab.f122604t;
                }
                while (i7 < length) {
                    cArr[i7] = '0';
                    i7++;
                }
                byteBufferEncode.clear();
                byteBuffer.put((byte) 34);
            } else {
                byte[] bArrA = a(entry.getValue());
                byteBuffer.put(bArrA);
                while (i7 < bArrA.length) {
                    bArrA[i7] = oms_ab.f122604t;
                    i7++;
                }
            }
        }
        byteBuffer.put((byte) 125);
        return byteBuffer.position();
    }

    public void put(String str, JsonObject jsonObject) {
        this.f118616a.put(str, jsonObject);
    }

    public void put(String str, Object obj) {
        this.f118616a.put(str, obj);
    }
}
