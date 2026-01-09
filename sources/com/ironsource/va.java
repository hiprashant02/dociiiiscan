package com.ironsource;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public class va {

    /* renamed from: h  reason: collision with root package name */
    public static final int f28053h = 0;

    /* renamed from: i  reason: collision with root package name */
    public static final int f28054i = 1;

    /* renamed from: j  reason: collision with root package name */
    public static final int f28055j = 2;

    /* renamed from: k  reason: collision with root package name */
    public static final int f28056k = 3;

    /* renamed from: l  reason: collision with root package name */
    public static final int f28057l = -1;

    /* renamed from: a  reason: collision with root package name */
    private String f28058a;

    /* renamed from: b  reason: collision with root package name */
    private String f28059b;

    /* renamed from: c  reason: collision with root package name */
    private int f28060c;

    /* renamed from: d  reason: collision with root package name */
    private Map<String, String> f28061d;

    /* renamed from: e  reason: collision with root package name */
    private int f28062e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f28063f;

    /* renamed from: g  reason: collision with root package name */
    private sj f28064g;

    public va(sj sjVar) {
        this(sjVar.e(), sjVar.g(), sjVar.a(), sjVar.b());
        this.f28064g = sjVar;
    }

    public void a() {
        Map<String, String> map = this.f28061d;
        if (map != null) {
            map.clear();
        }
        this.f28061d = null;
    }

    public Map<String, String> b() {
        HashMap hashMap = new HashMap();
        hashMap.put("demandSourceId", this.f28059b);
        hashMap.put("demandSourceName", this.f28058a);
        Map<String, String> map = this.f28061d;
        if (map != null) {
            hashMap.putAll(map);
        }
        return hashMap;
    }

    public sj c() {
        return this.f28064g;
    }

    public boolean d() {
        return this.f28063f;
    }

    public int e() {
        return this.f28062e;
    }

    public String f() {
        return this.f28058a;
    }

    public Map<String, String> g() {
        return this.f28061d;
    }

    public String h() {
        return this.f28059b;
    }

    public jo i() {
        if (this.f28064g != null) {
            return c().b();
        }
        return null;
    }

    public int j() {
        return this.f28060c;
    }

    public boolean k() {
        Map<String, String> map = this.f28061d;
        if (map != null && map.containsKey("rewarded")) {
            return Boolean.parseBoolean(this.f28061d.get("rewarded"));
        }
        return false;
    }

    public va(String str, String str2, Map<String, String> map, jo joVar) {
        this.f28060c = -1;
        this.f28059b = str;
        this.f28058a = str2;
        this.f28061d = map;
        this.f28062e = 0;
        this.f28063f = false;
        this.f28064g = null;
    }

    public void a(boolean z10) {
        this.f28063f = z10;
    }

    public synchronized void b(int i10) {
        this.f28062e = i10;
    }

    public void c(int i10) {
        this.f28060c = i10;
    }

    public boolean a(int i10) {
        return this.f28060c == i10;
    }
}
