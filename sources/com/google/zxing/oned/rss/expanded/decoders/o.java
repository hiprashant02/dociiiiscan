package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;
/* compiled from: DecodedNumeric.java */
/* loaded from: classes2.dex */
final class o extends p {

    /* renamed from: b  reason: collision with root package name */
    private final int f20439b;

    /* renamed from: c  reason: collision with root package name */
    private final int f20440c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(int i10, int i11, int i12) {
        super(i10);
        if (i11 >= 0 && i11 <= 10 && i12 >= 0 && i12 <= 10) {
            this.f20439b = i11;
            this.f20440c = i12;
            return;
        }
        throw FormatException.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f20439b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f20440c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        if (this.f20439b == 10) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean e() {
        if (this.f20440c == 10) {
            return true;
        }
        return false;
    }
}
