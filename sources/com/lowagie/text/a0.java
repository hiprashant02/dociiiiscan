package com.lowagie.text;

import java.util.Iterator;
/* compiled from: MarkedSection.java */
/* loaded from: classes4.dex */
public class a0 extends z {

    /* renamed from: c  reason: collision with root package name */
    protected z f28830c;

    public z a() {
        j jVar = this.f30210a;
        z zVar = new z(h0.j((c0) this.f28830c.f30210a, ((h0) jVar).f28906k, ((h0) jVar).f28898c, ((h0) jVar).f28899d));
        zVar.f30211b = this.f28830c.f30211b;
        return zVar;
    }

    @Override // com.lowagie.text.z, com.lowagie.text.j
    public boolean e(k kVar) {
        try {
            Iterator<j> it2 = ((h0) this.f30210a).iterator();
            while (it2.hasNext()) {
                kVar.f(it2.next());
            }
            return true;
        } catch (DocumentException unused) {
            return false;
        }
    }
}
