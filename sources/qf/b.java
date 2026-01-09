package qf;

import com.inmobi.ads.controllers.PublisherCallbacks;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
/* compiled from: CMapParser.java */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f51091a = new byte[512];

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CMapParser.java */
    /* renamed from: qf.b$b  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public class C0682b {

        /* renamed from: a  reason: collision with root package name */
        private String f51092a;

        private C0682b(String str) {
            this.f51092a = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CMapParser.java */
    /* loaded from: classes4.dex */
    public class c {

        /* renamed from: a  reason: collision with root package name */
        private String f51094a;

        private c(String str) {
            this.f51094a = str;
        }
    }

    private int a(byte[] bArr, byte[] bArr2) {
        int i10 = 1;
        boolean z10 = false;
        for (int i11 = 0; i11 < bArr.length && !z10; i11++) {
            byte b10 = bArr[i11];
            byte b11 = bArr2[i11];
            if (b10 != b11) {
                if ((b10 + PublisherCallbacks.NORMAL_FLOW) % 256 < (b11 + PublisherCallbacks.NORMAL_FLOW) % 256) {
                    i10 = -1;
                    z10 = true;
                } else {
                    z10 = true;
                    i10 = 1;
                }
            }
        }
        return i10;
    }

    private String b(byte[] bArr) {
        if (bArr.length == 1) {
            return new String(bArr);
        }
        return new String(bArr, StandardCharsets.UTF_16BE);
    }

    private void c(byte[] bArr) {
        d(bArr, bArr.length - 1);
    }

    private void d(byte[] bArr, int i10) {
        if (i10 > 0 && (bArr[i10] + PublisherCallbacks.NORMAL_FLOW) % 256 == 255) {
            bArr[i10] = 0;
            d(bArr, i10 - 1);
            return;
        }
        bArr[i10] = (byte) (bArr[i10] + 1);
    }

    private boolean e(int i10) {
        if (i10 != -1 && i10 != 32 && i10 != 13 && i10 != 10) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.Object g(java.io.PushbackInputStream r15) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qf.b.g(java.io.PushbackInputStream):java.lang.Object");
    }

    private void h(InputStream inputStream, StringBuffer stringBuffer) {
        int read = inputStream.read();
        while (read != -1 && read != 13 && read != 10) {
            stringBuffer.append((char) read);
            read = inputStream.read();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0108, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public qf.a f(java.io.InputStream r15) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qf.b.f(java.io.InputStream):qf.a");
    }
}
