package com.lowagie.text;

import java.util.ArrayList;
import java.util.Properties;
/* compiled from: MarkedObject.java */
/* loaded from: classes4.dex */
public class z implements j {

    /* renamed from: a  reason: collision with root package name */
    protected j f30210a;

    /* renamed from: b  reason: collision with root package name */
    protected Properties f30211b;

    protected z() {
        this.f30211b = new Properties();
        this.f30210a = null;
    }

    @Override // com.lowagie.text.j
    public boolean d() {
        return true;
    }

    @Override // com.lowagie.text.j
    public boolean e(k kVar) {
        try {
            return kVar.f(this.f30210a);
        } catch (DocumentException unused) {
            return false;
        }
    }

    @Override // com.lowagie.text.j
    public boolean g() {
        return true;
    }

    @Override // com.lowagie.text.j
    public ArrayList<j> h() {
        return this.f30210a.h();
    }

    @Override // com.lowagie.text.j
    public int type() {
        return 50;
    }

    public z(j jVar) {
        this.f30211b = new Properties();
        this.f30210a = jVar;
    }
}
