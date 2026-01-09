package com.iab.omid.library.ironsrc.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
/* loaded from: classes2.dex */
public class c {

    /* renamed from: c  reason: collision with root package name */
    private static c f20980c = new c();

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.ironsrc.adsession.a> f20981a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.ironsrc.adsession.a> f20982b = new ArrayList<>();

    private c() {
    }

    public static c c() {
        return f20980c;
    }

    public Collection<com.iab.omid.library.ironsrc.adsession.a> a() {
        return Collections.unmodifiableCollection(this.f20982b);
    }

    public Collection<com.iab.omid.library.ironsrc.adsession.a> b() {
        return Collections.unmodifiableCollection(this.f20981a);
    }

    public boolean d() {
        if (this.f20982b.size() > 0) {
            return true;
        }
        return false;
    }

    public void a(com.iab.omid.library.ironsrc.adsession.a aVar) {
        this.f20981a.add(aVar);
    }

    public void b(com.iab.omid.library.ironsrc.adsession.a aVar) {
        boolean d10 = d();
        this.f20981a.remove(aVar);
        this.f20982b.remove(aVar);
        if (!d10 || d()) {
            return;
        }
        i.c().e();
    }

    public void c(com.iab.omid.library.ironsrc.adsession.a aVar) {
        boolean d10 = d();
        this.f20982b.add(aVar);
        if (d10) {
            return;
        }
        i.c().d();
    }
}
