package com.ironsource;
/* loaded from: classes4.dex */
public class gh {

    /* renamed from: c  reason: collision with root package name */
    public static final int f24583c = 1001;

    /* renamed from: a  reason: collision with root package name */
    private String f24584a;

    /* renamed from: b  reason: collision with root package name */
    private int f24585b;

    public gh(int i10, String str) {
        this.f24585b = i10;
        this.f24584a = str == null ? "" : str;
    }

    public int a() {
        return this.f24585b;
    }

    public String b() {
        return this.f24584a;
    }

    public String toString() {
        return "error - code:" + this.f24585b + ", message:" + this.f24584a;
    }
}
