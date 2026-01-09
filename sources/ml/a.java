package ml;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import nl.b;
import nl.c;
/* compiled from: IOUtils.java */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final byte[] f48947a = new byte[0];

    /* renamed from: b  reason: collision with root package name */
    public static final char f48948b = File.separatorChar;

    /* renamed from: c  reason: collision with root package name */
    public static final String f48949c;

    static {
        c cVar = new c(4);
        try {
            PrintWriter printWriter = new PrintWriter(cVar);
            printWriter.println();
            f48949c = cVar.toString();
            printWriter.close();
            cVar.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                try {
                    cVar.close();
                } catch (Throwable th4) {
                    th2.addSuppressed(th4);
                }
                throw th3;
            }
        }
    }

    public static int a(InputStream inputStream, OutputStream outputStream) {
        long c10 = c(inputStream, outputStream);
        if (c10 > 2147483647L) {
            return -1;
        }
        return (int) c10;
    }

    public static long b(InputStream inputStream, OutputStream outputStream, int i10) {
        return d(inputStream, outputStream, new byte[i10]);
    }

    public static long c(InputStream inputStream, OutputStream outputStream) {
        return b(inputStream, outputStream, UserMetadata.MAX_INTERNAL_KEY_SIZE);
    }

    public static long d(InputStream inputStream, OutputStream outputStream, byte[] bArr) {
        long j10 = 0;
        while (true) {
            int read = inputStream.read(bArr);
            if (-1 != read) {
                outputStream.write(bArr, 0, read);
                j10 += read;
            } else {
                return j10;
            }
        }
    }

    public static byte[] e(InputStream inputStream) {
        b bVar = new b();
        try {
            a(inputStream, bVar);
            byte[] c10 = bVar.c();
            bVar.close();
            return c10;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                try {
                    bVar.close();
                } catch (Throwable th4) {
                    th2.addSuppressed(th4);
                }
                throw th3;
            }
        }
    }
}
