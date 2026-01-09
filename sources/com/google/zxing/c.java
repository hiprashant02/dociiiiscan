package com.google.zxing;
/* compiled from: Dimension.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final int f20346a;

    /* renamed from: b  reason: collision with root package name */
    private final int f20347b;

    public int a() {
        return this.f20347b;
    }

    public int b() {
        return this.f20346a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f20346a == cVar.f20346a && this.f20347b == cVar.f20347b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f20346a * 32713) + this.f20347b;
    }

    public String toString() {
        return this.f20346a + "x" + this.f20347b;
    }
}
