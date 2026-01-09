package com.google.zxing.oned.rss.expanded.decoders;
/* compiled from: DecodedInformation.java */
/* loaded from: classes2.dex */
final class n extends p {

    /* renamed from: b  reason: collision with root package name */
    private final String f20436b;

    /* renamed from: c  reason: collision with root package name */
    private final int f20437c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f20438d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(int i10, String str) {
        super(i10);
        this.f20436b = str;
        this.f20438d = false;
        this.f20437c = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String b() {
        return this.f20436b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f20437c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        return this.f20438d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(int i10, String str, int i11) {
        super(i10);
        this.f20438d = true;
        this.f20437c = i11;
        this.f20436b = str;
    }
}
