package com.iab.omid.library.vungle.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
/* loaded from: classes2.dex */
public class c {

    /* renamed from: c  reason: collision with root package name */
    private static c f21115c = new c();

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.vungle.adsession.a> f21116a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.vungle.adsession.a> f21117b = new ArrayList<>();

    private c() {
    }

    public static c c() {
        return f21115c;
    }

    public Collection<com.iab.omid.library.vungle.adsession.a> a() {
        return Collections.unmodifiableCollection(this.f21117b);
    }

    public Collection<com.iab.omid.library.vungle.adsession.a> b() {
        return Collections.unmodifiableCollection(this.f21116a);
    }

    public boolean d() {
        if (this.f21117b.size() > 0) {
            return true;
        }
        return false;
    }

    public void a(com.iab.omid.library.vungle.adsession.a aVar) {
        this.f21116a.add(aVar);
    }

    public void b(com.iab.omid.library.vungle.adsession.a aVar) {
        boolean d10 = d();
        this.f21116a.remove(aVar);
        this.f21117b.remove(aVar);
        if (!d10 || d()) {
            return;
        }
        i.c().e();
    }

    public void c(com.iab.omid.library.vungle.adsession.a aVar) {
        boolean d10 = d();
        this.f21117b.add(aVar);
        if (d10) {
            return;
        }
        i.c().d();
    }
}
