package com.lowagie.text;

import com.ironsource.b9;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
/* compiled from: Annotation.java */
/* loaded from: classes4.dex */
public class b implements j {

    /* renamed from: a  reason: collision with root package name */
    protected int f28833a;

    /* renamed from: b  reason: collision with root package name */
    protected Map<String, Object> f28834b;

    /* renamed from: c  reason: collision with root package name */
    protected float f28835c;

    /* renamed from: d  reason: collision with root package name */
    protected float f28836d;

    /* renamed from: e  reason: collision with root package name */
    protected float f28837e;

    /* renamed from: f  reason: collision with root package name */
    protected float f28838f;

    public b(b bVar) {
        this.f28834b = new HashMap();
        this.f28835c = Float.NaN;
        this.f28836d = Float.NaN;
        this.f28837e = Float.NaN;
        this.f28838f = Float.NaN;
        this.f28833a = bVar.f28833a;
        this.f28834b = bVar.f28834b;
        this.f28835c = bVar.f28835c;
        this.f28836d = bVar.f28836d;
        this.f28837e = bVar.f28837e;
        this.f28838f = bVar.f28838f;
    }

    public int a() {
        return this.f28833a;
    }

    @Override // com.lowagie.text.j
    public boolean d() {
        return true;
    }

    @Override // com.lowagie.text.j
    public boolean e(k kVar) {
        try {
            return kVar.f(this);
        } catch (DocumentException unused) {
            return false;
        }
    }

    public String f() {
        String str = (String) this.f28834b.get("content");
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.lowagie.text.j
    public boolean g() {
        return true;
    }

    @Override // com.lowagie.text.j
    public ArrayList<j> h() {
        return new ArrayList<>();
    }

    public Map<String, Object> i() {
        return this.f28834b;
    }

    public float j() {
        return this.f28835c;
    }

    public float k(float f10) {
        if (Float.isNaN(this.f28835c)) {
            return f10;
        }
        return this.f28835c;
    }

    public float l() {
        return this.f28836d;
    }

    public float m(float f10) {
        if (Float.isNaN(this.f28836d)) {
            return f10;
        }
        return this.f28836d;
    }

    public void n(float f10, float f11, float f12, float f13) {
        this.f28835c = f10;
        this.f28836d = f11;
        this.f28837e = f12;
        this.f28838f = f13;
    }

    public String o() {
        String str = (String) this.f28834b.get(b9.h.D0);
        if (str == null) {
            return "";
        }
        return str;
    }

    public float p() {
        return this.f28837e;
    }

    public float q(float f10) {
        if (Float.isNaN(this.f28837e)) {
            return f10;
        }
        return this.f28837e;
    }

    public float r() {
        return this.f28838f;
    }

    public float s(float f10) {
        if (Float.isNaN(this.f28838f)) {
            return f10;
        }
        return this.f28838f;
    }

    @Override // com.lowagie.text.j
    public int type() {
        return 29;
    }
}
