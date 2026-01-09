package com.ironsource;
/* loaded from: classes4.dex */
public class z2 extends gr {

    /* renamed from: h  reason: collision with root package name */
    private static String f28594h = "type";

    /* renamed from: i  reason: collision with root package name */
    private static String f28595i = "numOfAdUnits";

    /* renamed from: j  reason: collision with root package name */
    private static String f28596j = "firstCampaignCredits";

    /* renamed from: k  reason: collision with root package name */
    private static String f28597k = "totalNumberCredits";

    /* renamed from: l  reason: collision with root package name */
    private static String f28598l = "productType";

    /* renamed from: b  reason: collision with root package name */
    private String f28599b;

    /* renamed from: c  reason: collision with root package name */
    private String f28600c;

    /* renamed from: d  reason: collision with root package name */
    private String f28601d;

    /* renamed from: e  reason: collision with root package name */
    private String f28602e;

    /* renamed from: f  reason: collision with root package name */
    private String f28603f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f28604g;

    public z2(String str) {
        super(str);
        boolean z10;
        if (a(f28594h)) {
            k(d(f28594h));
        }
        if (a(f28595i)) {
            h(d(f28595i));
            z10 = true;
        } else {
            z10 = false;
        }
        a(z10);
        if (a(f28596j)) {
            g(d(f28596j));
        }
        if (a(f28597k)) {
            j(d(f28597k));
        }
        if (a(f28598l)) {
            i(d(f28598l));
        }
    }

    private void a(boolean z10) {
        this.f28604g = z10;
    }

    public String b() {
        return this.f28602e;
    }

    public String c() {
        return this.f28601d;
    }

    public String d() {
        return this.f28600c;
    }

    public String e() {
        return this.f28603f;
    }

    public String f() {
        return this.f28599b;
    }

    public void g(String str) {
        this.f28602e = str;
    }

    public void h(String str) {
        this.f28601d = str;
    }

    public void i(String str) {
        this.f28600c = str;
    }

    public void j(String str) {
        this.f28603f = str;
    }

    public void k(String str) {
        this.f28599b = str;
    }

    public boolean g() {
        return this.f28604g;
    }
}
