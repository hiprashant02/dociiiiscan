package com.bytedance.sdk.component.tU.Ry.Ry.Ry;

import java.io.InputStream;
import java.net.HttpURLConnection;
/* loaded from: classes.dex */
public class KN extends InputStream {
    InputStream Ry;
    HttpURLConnection tU;

    public KN(InputStream inputStream, HttpURLConnection httpURLConnection) {
        this.Ry = inputStream;
        this.tU = httpURLConnection;
    }

    @Override // java.io.InputStream
    public int available() {
        InputStream inputStream = this.Ry;
        if (inputStream != null) {
            return inputStream.available();
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        InputStream inputStream = this.Ry;
        if (inputStream != null) {
            inputStream.close();
            this.Ry = null;
        }
        HttpURLConnection httpURLConnection = this.tU;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
            this.tU = null;
        }
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i10) {
        InputStream inputStream = this.Ry;
        if (inputStream != null) {
            inputStream.mark(i10);
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        InputStream inputStream = this.Ry;
        if (inputStream != null) {
            return inputStream.markSupported();
        }
        return false;
    }

    @Override // java.io.InputStream
    public int read() {
        InputStream inputStream = this.Ry;
        if (inputStream != null) {
            return inputStream.read();
        }
        return 0;
    }

    @Override // java.io.InputStream
    public void reset() {
        InputStream inputStream = this.Ry;
        if (inputStream != null) {
            inputStream.reset();
        }
    }

    @Override // java.io.InputStream
    public long skip(long j10) {
        InputStream inputStream = this.Ry;
        if (inputStream != null) {
            return inputStream.skip(j10);
        }
        return 0L;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        InputStream inputStream = this.Ry;
        if (inputStream != null) {
            return inputStream.read(bArr);
        }
        return 0;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        InputStream inputStream = this.Ry;
        if (inputStream != null) {
            return inputStream.read(bArr, i10, i11);
        }
        return 0;
    }
}
