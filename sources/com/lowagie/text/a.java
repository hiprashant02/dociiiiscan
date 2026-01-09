package com.lowagie.text;

import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: Anchor.java */
/* loaded from: classes4.dex */
public class a extends d0 {

    /* renamed from: d  reason: collision with root package name */
    protected String f28828d;

    /* renamed from: e  reason: collision with root package name */
    protected String f28829e;

    public a() {
        super(16.0f);
        this.f28828d = null;
        this.f28829e = null;
    }

    @Override // com.lowagie.text.d0, com.lowagie.text.j
    public boolean e(k kVar) {
        boolean z10;
        try {
            Iterator<j> it2 = h().iterator();
            String str = this.f28829e;
            if (str != null && str.startsWith("#")) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z11 = true;
            while (it2.hasNext()) {
                f fVar = (f) it2.next();
                if (this.f28828d != null && z11 && !fVar.m()) {
                    fVar.s(this.f28828d);
                    z11 = false;
                }
                if (z10) {
                    fVar.t(this.f28829e.substring(1));
                }
                kVar.f(fVar);
            }
            return true;
        } catch (DocumentException unused) {
            return false;
        }
    }

    @Override // com.lowagie.text.d0, com.lowagie.text.j
    public ArrayList<j> h() {
        boolean z10;
        ArrayList<j> arrayList = new ArrayList<>();
        Iterator<j> it2 = iterator();
        String str = this.f28829e;
        if (str != null && str.startsWith("#")) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z11 = true;
        while (it2.hasNext()) {
            f fVar = (f) it2.next();
            if (this.f28828d != null && z11 && !fVar.m()) {
                fVar.s(this.f28828d);
                z11 = false;
            }
            if (z10) {
                fVar.t(this.f28829e.substring(1));
            } else {
                String str2 = this.f28829e;
                if (str2 != null) {
                    fVar.n(str2);
                }
            }
            arrayList.add(fVar);
        }
        return arrayList;
    }

    public String r() {
        return this.f28829e;
    }

    @Override // com.lowagie.text.d0, com.lowagie.text.j
    public int type() {
        return 17;
    }
}
