package com.ironsource;

import android.content.Context;
/* loaded from: classes4.dex */
public class za {

    /* renamed from: h  reason: collision with root package name */
    private static za f28622h;

    /* renamed from: a  reason: collision with root package name */
    private String f28623a;

    /* renamed from: b  reason: collision with root package name */
    private String f28624b;

    /* renamed from: c  reason: collision with root package name */
    private String f28625c;

    /* renamed from: d  reason: collision with root package name */
    private String f28626d;

    /* renamed from: e  reason: collision with root package name */
    private int f28627e;

    /* renamed from: f  reason: collision with root package name */
    private String f28628f;

    /* renamed from: g  reason: collision with root package name */
    private final of f28629g;

    private za(Context context) {
        of f10 = nm.S().f();
        this.f28629g = f10;
        this.f28623a = f10.g();
        this.f28624b = f10.e();
        this.f28625c = f10.m();
        this.f28626d = f10.p();
        this.f28627e = f10.l();
        this.f28628f = f10.j(context);
    }

    public static za b(Context context) {
        if (f28622h == null) {
            f28622h = new za(context);
        }
        return f28622h;
    }

    public static void g() {
        f28622h = null;
    }

    public float a(Context context) {
        return this.f28629g.m(context);
    }

    public String c() {
        return this.f28624b;
    }

    public String d() {
        return this.f28623a;
    }

    public String e() {
        return this.f28625c;
    }

    public String f() {
        return this.f28626d;
    }

    public int a() {
        return this.f28627e;
    }

    public String b() {
        return this.f28628f;
    }
}
