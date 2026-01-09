package com.ironsource;

import android.text.TextUtils;
import java.util.ArrayList;
/* loaded from: classes4.dex */
public class bq {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<String> f23757a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<String> f23758b = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private final ArrayList<String> f23759c = new ArrayList<>();

    /* renamed from: d  reason: collision with root package name */
    private final ArrayList<String> f23760d = new ArrayList<>();

    public ArrayList<String> a() {
        return this.f23759c;
    }

    public ArrayList<String> b() {
        return this.f23758b;
    }

    public ArrayList<String> c() {
        return this.f23760d;
    }

    public ArrayList<String> d() {
        return this.f23757a;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f23759c.add(str);
    }

    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f23758b.add(str);
    }

    public void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f23760d.add(str);
    }

    public void d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f23757a.add(str);
    }
}
