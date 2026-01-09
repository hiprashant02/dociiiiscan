package com.ironsource;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public class sj {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f27615a;

    /* renamed from: b  reason: collision with root package name */
    private String f27616b;

    /* renamed from: c  reason: collision with root package name */
    private String f27617c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f27618d;

    /* renamed from: e  reason: collision with root package name */
    private ug f27619e;

    /* renamed from: f  reason: collision with root package name */
    private Map<String, String> f27620f;

    /* renamed from: g  reason: collision with root package name */
    private jo f27621g;

    /* renamed from: h  reason: collision with root package name */
    private String f27622h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f27623i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f27624j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public sj(String str, String str2, boolean z10, boolean z11, boolean z12, boolean z13, String str3, Map<String, String> map, jo joVar, ug ugVar) {
        this.f27616b = str;
        this.f27617c = str2;
        this.f27615a = z10;
        this.f27618d = z11;
        this.f27620f = map;
        this.f27621g = joVar;
        this.f27619e = ugVar;
        this.f27623i = z12;
        this.f27624j = z13;
        this.f27622h = str3;
    }

    public Map<String, String> a() {
        HashMap hashMap = new HashMap();
        hashMap.put("instanceId", this.f27616b);
        hashMap.put("instanceName", this.f27617c);
        hashMap.put("rewarded", Boolean.toString(this.f27615a));
        hashMap.put("inAppBidding", Boolean.toString(this.f27618d));
        hashMap.put("isOneFlow", Boolean.toString(this.f27623i));
        hashMap.put(b9.f23493r, String.valueOf(2));
        ug ugVar = this.f27619e;
        hashMap.put("width", ugVar != null ? Integer.toString(ugVar.c()) : "0");
        ug ugVar2 = this.f27619e;
        hashMap.put("height", ugVar2 != null ? Integer.toString(ugVar2.a()) : "0");
        ug ugVar3 = this.f27619e;
        hashMap.put("label", ugVar3 != null ? ugVar3.b() : "");
        hashMap.put(b9.f23497v, Boolean.toString(i()));
        if (this.f27624j) {
            hashMap.put("isMultipleAdObjects", "true");
        }
        String str = this.f27622h;
        if (str != null) {
            hashMap.put("adUnitId", str);
        }
        Map<String, String> map = this.f27620f;
        if (map != null) {
            hashMap.putAll(map);
        }
        return hashMap;
    }

    public final jo b() {
        return this.f27621g;
    }

    public String c() {
        return this.f27622h;
    }

    public Map<String, String> d() {
        return this.f27620f;
    }

    public String e() {
        return this.f27616b;
    }

    public String f() {
        return this.f27617c.replaceAll("IronSource_", "");
    }

    public String g() {
        return this.f27617c;
    }

    public ug h() {
        return this.f27619e;
    }

    public boolean i() {
        if (h() != null && h().d()) {
            return true;
        }
        return false;
    }

    public boolean j() {
        return this.f27618d;
    }

    public boolean k() {
        if (!j() && !m()) {
            return false;
        }
        return true;
    }

    public boolean l() {
        return this.f27624j;
    }

    public boolean m() {
        return this.f27623i;
    }

    public boolean n() {
        return this.f27615a;
    }

    public void a(jo joVar) {
        this.f27621g = joVar;
    }

    public void a(String str) {
        this.f27622h = str;
    }
}
