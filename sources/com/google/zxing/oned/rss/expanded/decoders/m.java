package com.google.zxing.oned.rss.expanded.decoders;
/* compiled from: DecodedChar.java */
/* loaded from: classes2.dex */
final class m extends p {

    /* renamed from: b  reason: collision with root package name */
    private final char f20435b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(int i10, char c10) {
        super(i10);
        this.f20435b = c10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public char b() {
        return this.f20435b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c() {
        if (this.f20435b == '$') {
            return true;
        }
        return false;
    }
}
