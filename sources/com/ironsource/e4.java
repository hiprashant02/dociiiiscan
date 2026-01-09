package com.ironsource;

import android.text.TextUtils;
import java.util.HashSet;
/* loaded from: classes4.dex */
public class e4 {

    /* renamed from: c  reason: collision with root package name */
    private String f24083c;

    /* renamed from: d  reason: collision with root package name */
    private String f24084d;

    /* renamed from: f  reason: collision with root package name */
    private int f24086f;

    /* renamed from: b  reason: collision with root package name */
    private HashSet<String> f24082b = new HashSet<>();

    /* renamed from: a  reason: collision with root package name */
    private boolean f24081a = false;

    /* renamed from: e  reason: collision with root package name */
    private boolean f24085e = false;

    /* renamed from: g  reason: collision with root package name */
    private boolean f24087g = true;

    public int a() {
        return this.f24086f;
    }

    public HashSet<String> b() {
        return this.f24082b;
    }

    public String c() {
        return this.f24084d;
    }

    public String d() {
        return this.f24083c;
    }

    public boolean e() {
        return this.f24085e;
    }

    public boolean f() {
        return this.f24081a;
    }

    public boolean g() {
        return this.f24087g;
    }

    public void a(int i10) {
        this.f24086f = i10;
    }

    public void b(String str) {
        this.f24084d = str;
    }

    public void c(String str) {
        this.f24083c = str;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f24082b.add(str);
    }

    public void b(boolean z10) {
        this.f24087g = z10;
    }

    public void c(boolean z10) {
        this.f24085e = z10;
    }

    public void a(boolean z10) {
        this.f24081a = z10;
    }
}
