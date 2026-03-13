package com.google.firebase.database.connection.util;

import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class StringListReader extends Reader {
    private List<String> strings;
    private boolean closed = false;
    private int charPos;
    private int markedCharPos = this.charPos;
    private int stringListPos;
    private int markedStringListPos = this.stringListPos;
    private boolean frozen = false;

    public StringListReader() {
        this.strings = null;
        this.strings = new ArrayList();
    }

    private long advance(long j7) {
        long j8 = 0;
        while (this.stringListPos < this.strings.size() && j8 < j7) {
            long j9 = j7 - j8;
            long jCurrentStringRemainingChars = currentStringRemainingChars();
            if (j9 < jCurrentStringRemainingChars) {
                this.charPos = (int) (((long) this.charPos) + j9);
                j8 += j9;
            } else {
                j8 += jCurrentStringRemainingChars;
                this.charPos = 0;
                this.stringListPos++;
            }
        }
        return j8;
    }

    private void checkState() throws IOException {
        if (this.closed) {
            throw new IOException("Stream already closed");
        }
        if (!this.frozen) {
            throw new IOException("Reader needs to be frozen before read operations can be called");
        }
    }

    private String currentString() {
        if (this.stringListPos < this.strings.size()) {
            return this.strings.get(this.stringListPos);
        }
        return null;
    }

    private int currentStringRemainingChars() {
        String strCurrentString = currentString();
        if (strCurrentString == null) {
            return 0;
        }
        return strCurrentString.length() - this.charPos;
    }

    public void addString(String str) {
        if (this.frozen) {
            throw new IllegalStateException("Trying to add string after reading");
        }
        if (str.length() > 0) {
            this.strings.add(str);
        }
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        checkState();
        this.closed = true;
    }

    public void freeze() {
        if (this.frozen) {
            throw new IllegalStateException("Trying to freeze frozen StringListReader");
        }
        this.frozen = true;
    }

    @Override // java.io.Reader
    public void mark(int i7) throws IOException {
        checkState();
        this.markedCharPos = this.charPos;
        this.markedStringListPos = this.stringListPos;
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader, java.lang.Readable
    public int read(CharBuffer charBuffer) throws IOException {
        checkState();
        int iRemaining = charBuffer.remaining();
        String strCurrentString = currentString();
        int i7 = 0;
        while (iRemaining > 0 && strCurrentString != null) {
            int iMin = Math.min(strCurrentString.length() - this.charPos, iRemaining);
            String str = this.strings.get(this.stringListPos);
            int i8 = this.charPos;
            charBuffer.put(str, i8, i8 + iMin);
            iRemaining -= iMin;
            i7 += iMin;
            advance(iMin);
            strCurrentString = currentString();
        }
        if (i7 > 0 || strCurrentString != null) {
            return i7;
        }
        return -1;
    }

    @Override // java.io.Reader
    public boolean ready() throws IOException {
        checkState();
        return true;
    }

    @Override // java.io.Reader
    public void reset() throws IOException {
        this.charPos = this.markedCharPos;
        this.stringListPos = this.markedStringListPos;
    }

    @Override // java.io.Reader
    public long skip(long j7) throws IOException {
        checkState();
        return advance(j7);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = this.strings.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        return sb.toString();
    }

    @Override // java.io.Reader
    public int read() throws IOException {
        checkState();
        String strCurrentString = currentString();
        if (strCurrentString == null) {
            return -1;
        }
        char cCharAt = strCurrentString.charAt(this.charPos);
        advance(1L);
        return cCharAt;
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i7, int i8) throws IOException {
        checkState();
        String strCurrentString = currentString();
        int i9 = 0;
        while (strCurrentString != null && i9 < i8) {
            int iMin = Math.min(currentStringRemainingChars(), i8 - i9);
            int i10 = this.charPos;
            strCurrentString.getChars(i10, i10 + iMin, cArr, i7 + i9);
            i9 += iMin;
            advance(iMin);
            strCurrentString = currentString();
        }
        if (i9 > 0 || strCurrentString != null) {
            return i9;
        }
        return -1;
    }
}
