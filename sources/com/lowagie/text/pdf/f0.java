package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
import java.io.OutputStream;
/* compiled from: OutputStreamEncryption.java */
/* loaded from: classes4.dex */
public class f0 extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    protected OutputStream f29568a;

    /* renamed from: b  reason: collision with root package name */
    protected mf.b f29569b;

    /* renamed from: c  reason: collision with root package name */
    protected mf.a f29570c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f29571d = new byte[1];

    /* renamed from: e  reason: collision with root package name */
    private boolean f29572e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f29573f;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019 A[Catch: Exception -> 0x0038, TryCatch #0 {Exception -> 0x0038, blocks: (B:3:0x0008, B:10:0x0015, B:12:0x0019, B:13:0x002d), top: B:18:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002d A[Catch: Exception -> 0x0038, TRY_LEAVE, TryCatch #0 {Exception -> 0x0038, blocks: (B:3:0x0008, B:10:0x0015, B:12:0x0019, B:13:0x002d), top: B:18:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public f0(java.io.OutputStream r3, byte[] r4, int r5, int r6, int r7) {
        /*
            r2 = this;
            r2.<init>()
            r0 = 1
            byte[] r1 = new byte[r0]
            r2.f29571d = r1
            r2.f29568a = r3     // Catch: java.lang.Exception -> L38
            r3 = 4
            r1 = 0
            if (r7 == r3) goto L14
            r3 = 6
            if (r7 != r3) goto L12
            goto L14
        L12:
            r3 = r1
            goto L15
        L14:
            r3 = r0
        L15:
            r2.f29572e = r3     // Catch: java.lang.Exception -> L38
            if (r3 == 0) goto L2d
            byte[] r3 = mf.c.a()     // Catch: java.lang.Exception -> L38
            byte[] r7 = new byte[r6]     // Catch: java.lang.Exception -> L38
            java.lang.System.arraycopy(r4, r5, r7, r1, r6)     // Catch: java.lang.Exception -> L38
            mf.a r4 = new mf.a     // Catch: java.lang.Exception -> L38
            r4.<init>(r0, r7, r3)     // Catch: java.lang.Exception -> L38
            r2.f29570c = r4     // Catch: java.lang.Exception -> L38
            r2.write(r3)     // Catch: java.lang.Exception -> L38
            goto L37
        L2d:
            mf.b r3 = new mf.b     // Catch: java.lang.Exception -> L38
            r3.<init>()     // Catch: java.lang.Exception -> L38
            r2.f29569b = r3     // Catch: java.lang.Exception -> L38
            r3.f(r4, r5, r6)     // Catch: java.lang.Exception -> L38
        L37:
            return
        L38:
            r3 = move-exception
            com.lowagie.text.ExceptionConverter r4 = new com.lowagie.text.ExceptionConverter
            r4.<init>(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.pdf.f0.<init>(java.io.OutputStream, byte[], int, int, int):void");
    }

    public void b() {
        if (!this.f29573f) {
            this.f29573f = true;
            if (this.f29572e) {
                try {
                    byte[] a10 = this.f29570c.a();
                    this.f29568a.write(a10, 0, a10.length);
                } catch (Exception e10) {
                    throw new ExceptionConverter(e10);
                }
            }
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        b();
        this.f29568a.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        this.f29568a.flush();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(int i10) {
        byte[] bArr = this.f29571d;
        bArr[0] = (byte) i10;
        write(bArr, 0, 1);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) {
        if (this.f29572e) {
            byte[] b10 = this.f29570c.b(bArr, i10, i11);
            if (b10 == null || b10.length == 0) {
                return;
            }
            this.f29568a.write(b10, 0, b10.length);
            return;
        }
        int min = Math.min(i11, 4192);
        byte[] bArr2 = new byte[min];
        while (i11 > 0) {
            int min2 = Math.min(i11, min);
            this.f29569b.c(bArr, i10, min2, bArr2, 0);
            this.f29568a.write(bArr2, 0, min2);
            i11 -= min2;
            i10 += min2;
        }
    }
}
