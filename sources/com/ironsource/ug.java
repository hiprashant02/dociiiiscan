package com.ironsource;
/* loaded from: classes4.dex */
public class ug {

    /* renamed from: a  reason: collision with root package name */
    private int f27955a;

    /* renamed from: b  reason: collision with root package name */
    private int f27956b;

    /* renamed from: c  reason: collision with root package name */
    private String f27957c;

    public ug() {
        this.f27955a = 0;
        this.f27956b = 0;
        this.f27957c = "";
    }

    public int a() {
        return this.f27956b;
    }

    public String b() {
        return this.f27957c;
    }

    public int c() {
        return this.f27955a;
    }

    public boolean d() {
        if (this.f27956b > 0 && this.f27955a > 0) {
            return true;
        }
        return false;
    }

    public boolean e() {
        if (this.f27956b == 0 && this.f27955a == 0) {
            return true;
        }
        return false;
    }

    public String toString() {
        return this.f27957c;
    }

    public ug(int i10, int i11, String str) {
        this.f27955a = i10;
        this.f27956b = i11;
        this.f27957c = str;
    }
}
