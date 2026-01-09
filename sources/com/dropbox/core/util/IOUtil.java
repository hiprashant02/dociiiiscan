package com.dropbox.core.util;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import okhttp3.internal.http2.Http2;
/* loaded from: classes2.dex */
public class IOUtil {

    /* renamed from: a  reason: collision with root package name */
    public static final InputStream f15554a = new a();

    /* renamed from: b  reason: collision with root package name */
    public static final OutputStream f15555b = new b();

    /* loaded from: classes2.dex */
    public static final class ReadException extends WrappedException {
        public ReadException(IOException iOException) {
            super(iOException);
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class WrappedException extends IOException {
        public WrappedException(IOException iOException) {
            super(iOException);
        }

        @Override // java.lang.Throwable
        /* renamed from: a */
        public IOException getCause() {
            return (IOException) super.getCause();
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            String message = super.getCause().getMessage();
            if (message == null) {
                return "";
            }
            return message;
        }
    }

    /* loaded from: classes2.dex */
    public static final class WriteException extends WrappedException {
        public WriteException(IOException iOException) {
            super(iOException);
        }
    }

    /* loaded from: classes2.dex */
    static class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int read() {
            return -1;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr) {
            return -1;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) {
            return -1;
        }
    }

    /* loaded from: classes2.dex */
    static class b extends OutputStream {
        b() {
        }

        @Override // java.io.OutputStream
        public void write(int i10) {
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) {
        }
    }

    /* loaded from: classes2.dex */
    public interface c {
    }

    public static void a(InputStream inputStream) {
        try {
            inputStream.close();
        } catch (IOException unused) {
        }
    }

    public static void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void c(InputStream inputStream, OutputStream outputStream) {
        d(inputStream, outputStream, Http2.INITIAL_MAX_FRAME_SIZE);
    }

    public static void d(InputStream inputStream, OutputStream outputStream, int i10) {
        e(inputStream, outputStream, new byte[i10]);
    }

    public static void e(InputStream inputStream, OutputStream outputStream, byte[] bArr) {
        while (true) {
            try {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    return;
                }
                try {
                    outputStream.write(bArr, 0, read);
                } catch (IOException e10) {
                    throw new WriteException(e10);
                }
            } catch (IOException e11) {
                throw new ReadException(e11);
            }
        }
    }

    public static byte[] f(InputStream inputStream, int i10) {
        return g(inputStream, i10, new byte[Http2.INITIAL_MAX_FRAME_SIZE]);
    }

    public static byte[] g(InputStream inputStream, int i10, byte[] bArr) {
        if (i10 >= 0) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            e(inputStream, byteArrayOutputStream, bArr);
            return byteArrayOutputStream.toByteArray();
        }
        throw new RuntimeException("'byteLimit' must be non-negative: " + i10);
    }
}
