package com.ironsource;

import android.text.TextUtils;
import java.util.ArrayList;
/* loaded from: classes4.dex */
public class o5 {

    /* renamed from: a  reason: collision with root package name */
    private boolean f26469a;

    /* renamed from: b  reason: collision with root package name */
    private String f26470b;

    /* renamed from: c  reason: collision with root package name */
    private String f26471c;

    /* renamed from: d  reason: collision with root package name */
    private String f26472d;

    /* renamed from: e  reason: collision with root package name */
    private int f26473e;

    /* renamed from: f  reason: collision with root package name */
    private int f26474f;

    /* renamed from: g  reason: collision with root package name */
    private int f26475g;

    /* renamed from: h  reason: collision with root package name */
    private long f26476h;

    /* renamed from: i  reason: collision with root package name */
    private long f26477i;

    /* renamed from: j  reason: collision with root package name */
    private long f26478j;

    /* renamed from: k  reason: collision with root package name */
    private long f26479k;

    /* renamed from: l  reason: collision with root package name */
    private long f26480l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f26481m;

    /* renamed from: n  reason: collision with root package name */
    private ArrayList<String> f26482n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f26483o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f26484p;

    /* renamed from: q  reason: collision with root package name */
    private int f26485q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f26486r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f26487s;

    public o5() {
        this.f26470b = "";
        this.f26471c = "";
        this.f26472d = "";
        this.f26477i = 0L;
        this.f26478j = 0L;
        this.f26479k = 0L;
        this.f26480l = 0L;
        this.f26481m = true;
        this.f26482n = new ArrayList<>();
        this.f26475g = 0;
        this.f26483o = false;
        this.f26484p = false;
        this.f26485q = 1;
    }

    public String a() {
        return this.f26470b;
    }

    public long b() {
        return this.f26478j;
    }

    public int c() {
        return this.f26474f;
    }

    public int d() {
        return this.f26485q;
    }

    public boolean e() {
        return this.f26481m;
    }

    public ArrayList<String> f() {
        return this.f26482n;
    }

    public int g() {
        return this.f26473e;
    }

    public boolean h() {
        return this.f26469a;
    }

    public int i() {
        return this.f26475g;
    }

    public long j() {
        return this.f26479k;
    }

    public long k() {
        return this.f26477i;
    }

    public long l() {
        return this.f26480l;
    }

    public long m() {
        return this.f26476h;
    }

    public boolean n() {
        return this.f26483o;
    }

    public boolean o() {
        return this.f26484p;
    }

    public boolean p() {
        return this.f26487s;
    }

    public boolean q() {
        return this.f26486r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o5(String str, String str2, String str3, int i10, int i11, long j10, long j11, long j12, long j13, long j14, boolean z10, int i12, boolean z11, boolean z12, boolean z13, int i13, boolean z14, boolean z15) {
        this.f26470b = str;
        this.f26471c = str2;
        this.f26472d = str3;
        this.f26473e = i10;
        this.f26474f = i11;
        this.f26476h = j10;
        this.f26469a = z13;
        this.f26477i = j11;
        this.f26478j = j12;
        this.f26479k = j13;
        this.f26480l = j14;
        this.f26481m = z10;
        this.f26475g = i12;
        this.f26482n = new ArrayList<>();
        this.f26483o = z11;
        this.f26484p = z12;
        this.f26485q = i13;
        this.f26486r = z14;
        this.f26487s = z15;
    }

    public String a(boolean z10) {
        return z10 ? this.f26472d : this.f26471c;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f26482n.add(str);
    }
}
