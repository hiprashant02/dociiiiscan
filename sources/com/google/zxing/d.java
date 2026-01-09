package com.google.zxing;

import com.inmobi.commons.core.configs.AdConfig;
/* compiled from: LuminanceSource.java */
/* loaded from: classes2.dex */
public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    private final int f20348a;

    /* renamed from: b  reason: collision with root package name */
    private final int f20349b;

    /* JADX INFO: Access modifiers changed from: protected */
    public d(int i10, int i11) {
        this.f20348a = i10;
        this.f20349b = i11;
    }

    public final int a() {
        return this.f20349b;
    }

    public abstract byte[] b();

    public abstract byte[] c(int i10, byte[] bArr);

    public final int d() {
        return this.f20348a;
    }

    public boolean e() {
        return false;
    }

    public d f() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    public final String toString() {
        char c10;
        int i10 = this.f20348a;
        byte[] bArr = new byte[i10];
        StringBuilder sb2 = new StringBuilder(this.f20349b * (i10 + 1));
        for (int i11 = 0; i11 < this.f20349b; i11++) {
            bArr = c(i11, bArr);
            for (int i12 = 0; i12 < this.f20348a; i12++) {
                int i13 = bArr[i12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                if (i13 < 64) {
                    c10 = '#';
                } else if (i13 < 128) {
                    c10 = '+';
                } else if (i13 < 192) {
                    c10 = '.';
                } else {
                    c10 = ' ';
                }
                sb2.append(c10);
            }
            sb2.append('\n');
        }
        return sb2.toString();
    }
}
