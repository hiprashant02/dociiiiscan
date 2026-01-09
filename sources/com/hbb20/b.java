package com.hbb20;

import android.content.Context;
import android.util.SparseArray;
import com.hbb20.CountryCodePicker;
import com.ironsource.ge;
import java.util.HashMap;
import java.util.Map;
/* compiled from: CCPCountryGroup.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: d  reason: collision with root package name */
    private static SparseArray<b> f20637d;

    /* renamed from: a  reason: collision with root package name */
    String f20638a;

    /* renamed from: b  reason: collision with root package name */
    int f20639b;

    /* renamed from: c  reason: collision with root package name */
    private HashMap<String, String> f20640c;

    private b(String str, int i10, HashMap<String, String> hashMap) {
        this.f20638a = str;
        this.f20639b = i10;
        this.f20640c = hashMap;
    }

    private static void a() {
        HashMap hashMap = new HashMap();
        hashMap.put("ag", "268");
        hashMap.put("ai", "264");
        hashMap.put("as", "684");
        hashMap.put("bb", "246");
        hashMap.put("bm", "441");
        hashMap.put("bs", "242");
        hashMap.put("ca", "204/226/236/249/250/289/306/343/365/403/416/418/431/437/438/450/506/514/519/579/581/587/600/601/604/613/639/647/705/709/769/778/780/782/807/819/825/867/873/902/905/");
        hashMap.put("dm", "767");
        hashMap.put(ge.f24558t1, "809/829/849");
        hashMap.put("gd", "473");
        hashMap.put("gu", "671");
        hashMap.put("jm", "876");
        hashMap.put("kn", "869");
        hashMap.put("ky", "345");
        hashMap.put("lc", "758");
        hashMap.put("mp", "670");
        hashMap.put("ms", "664");
        hashMap.put("pr", "787");
        hashMap.put("sx", "721");
        hashMap.put("tc", "649");
        hashMap.put("tt", "868");
        hashMap.put("vc", "784");
        hashMap.put("vg", "284");
        hashMap.put("vi", "340");
        f20637d.put(1, new b("us", 3, hashMap));
    }

    private static void b() {
        HashMap hashMap = new HashMap();
        hashMap.put("ax", "18");
        f20637d.put(358, new b("fi", 2, hashMap));
    }

    private static void c() {
        HashMap hashMap = new HashMap();
        hashMap.put("gg", "1481");
        hashMap.put("im", "1624");
        hashMap.put("je", "1534");
        f20637d.put(44, new b("gb", 4, hashMap));
    }

    public static b e(int i10) {
        if (f20637d == null) {
            f();
        }
        return f20637d.get(i10);
    }

    private static void f() {
        f20637d = new SparseArray<>();
        a();
        c();
        b();
    }

    public a d(Context context, CountryCodePicker.Language language, String str) {
        String str2 = this.f20638a;
        for (Map.Entry<String, String> entry : this.f20640c.entrySet()) {
            if (entry.getValue().contains(str)) {
                str2 = entry.getKey();
            }
        }
        return a.h(context, language, str2);
    }
}
