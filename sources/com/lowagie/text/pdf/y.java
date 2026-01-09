package com.lowagie.text.pdf;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.inmobi.commons.core.configs.AdConfig;
import com.lowagie.text.ExceptionConverter;
import java.io.IOException;
import java.io.OutputStream;
/* compiled from: LZWDecoder.java */
/* loaded from: classes4.dex */
public class y {

    /* renamed from: a  reason: collision with root package name */
    byte[][] f30100a;

    /* renamed from: c  reason: collision with root package name */
    OutputStream f30102c;

    /* renamed from: d  reason: collision with root package name */
    int f30103d;

    /* renamed from: f  reason: collision with root package name */
    int f30105f;

    /* renamed from: g  reason: collision with root package name */
    int f30106g;

    /* renamed from: b  reason: collision with root package name */
    byte[] f30101b = null;

    /* renamed from: e  reason: collision with root package name */
    int f30104e = 9;

    /* renamed from: h  reason: collision with root package name */
    int f30107h = 0;

    /* renamed from: i  reason: collision with root package name */
    int f30108i = 0;

    /* renamed from: j  reason: collision with root package name */
    int[] f30109j = {511, 1023, 2047, 4095};

    public void a(byte[] bArr) {
        byte[][] bArr2 = this.f30100a;
        int i10 = this.f30103d;
        int i11 = i10 + 1;
        this.f30103d = i11;
        bArr2[i10] = bArr;
        if (i11 == 511) {
            this.f30104e = 10;
        } else if (i11 == 1023) {
            this.f30104e = 11;
        } else if (i11 == 2047) {
            this.f30104e = 12;
        }
    }

    public void b(byte[] bArr, byte b10) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 1];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        bArr2[length] = b10;
        byte[][] bArr3 = this.f30100a;
        int i10 = this.f30103d;
        int i11 = i10 + 1;
        this.f30103d = i11;
        bArr3[i10] = bArr2;
        if (i11 == 511) {
            this.f30104e = 10;
        } else if (i11 == 1023) {
            this.f30104e = 11;
        } else if (i11 == 2047) {
            this.f30104e = 12;
        }
    }

    public byte[] c(byte[] bArr, byte b10) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 1];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        bArr2[length] = b10;
        return bArr2;
    }

    public void d(byte[] bArr, OutputStream outputStream) {
        if (bArr[0] == 0 && bArr[1] == 1) {
            throw new RuntimeException(p003if.a.a("lzw.flavour.not.supported"));
        }
        f();
        this.f30101b = bArr;
        this.f30102c = outputStream;
        this.f30105f = 0;
        this.f30106g = 0;
        this.f30107h = 0;
        this.f30108i = 0;
        int i10 = 0;
        while (true) {
            int e10 = e();
            if (e10 != 257) {
                if (e10 == 256) {
                    f();
                    i10 = e();
                    if (i10 != 257) {
                        g(this.f30100a[i10]);
                    } else {
                        return;
                    }
                } else {
                    if (e10 < this.f30103d) {
                        byte[] bArr2 = this.f30100a[e10];
                        g(bArr2);
                        b(this.f30100a[i10], bArr2[0]);
                    } else {
                        byte[] bArr3 = this.f30100a[i10];
                        byte[] c10 = c(bArr3, bArr3[0]);
                        g(c10);
                        a(c10);
                    }
                    i10 = e10;
                }
            } else {
                return;
            }
        }
    }

    public int e() {
        try {
            byte[] bArr = this.f30101b;
            int i10 = this.f30105f;
            int i11 = i10 + 1;
            this.f30105f = i11;
            int i12 = (this.f30107h << 8) | (bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            this.f30107h = i12;
            int i13 = this.f30108i + 8;
            this.f30108i = i13;
            int i14 = this.f30104e;
            if (i13 < i14) {
                this.f30105f = i11 + 1;
                this.f30107h = (i12 << 8) | (bArr[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                this.f30108i = i13 + 8;
            }
            int i15 = this.f30107h;
            int i16 = this.f30108i;
            int i17 = (i15 >> (i16 - i14)) & this.f30109j[i14 - 9];
            this.f30108i = i16 - i14;
            return i17;
        } catch (ArrayIndexOutOfBoundsException unused) {
            return 257;
        }
    }

    public void f() {
        this.f30100a = new byte[UserMetadata.MAX_INTERNAL_KEY_SIZE];
        for (int i10 = 0; i10 < 256; i10++) {
            byte[] bArr = new byte[1];
            this.f30100a[i10] = bArr;
            bArr[0] = (byte) i10;
        }
        this.f30103d = 258;
        this.f30104e = 9;
    }

    public void g(byte[] bArr) {
        try {
            this.f30102c.write(bArr);
        } catch (IOException e10) {
            throw new ExceptionConverter(e10);
        }
    }
}
