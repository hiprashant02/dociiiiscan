package com.bumptech.glide.manager;

import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.WeakHashMap;
/* compiled from: RequestTracker.java */
/* loaded from: classes.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    private final Set<com.bumptech.glide.request.e> f9920a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b  reason: collision with root package name */
    private final Set<com.bumptech.glide.request.e> f9921b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    private boolean f9922c;

    public boolean a(com.bumptech.glide.request.e eVar) {
        boolean z10 = true;
        if (eVar == null) {
            return true;
        }
        boolean remove = this.f9920a.remove(eVar);
        if (!this.f9921b.remove(eVar) && !remove) {
            z10 = false;
        }
        if (z10) {
            eVar.clear();
        }
        return z10;
    }

    public void b() {
        for (com.bumptech.glide.request.e eVar : t3.l.k(this.f9920a)) {
            a(eVar);
        }
        this.f9921b.clear();
    }

    public void c() {
        this.f9922c = true;
        for (com.bumptech.glide.request.e eVar : t3.l.k(this.f9920a)) {
            if (eVar.isRunning() || eVar.b()) {
                eVar.clear();
                this.f9921b.add(eVar);
            }
        }
    }

    public void d() {
        this.f9922c = true;
        for (com.bumptech.glide.request.e eVar : t3.l.k(this.f9920a)) {
            if (eVar.isRunning()) {
                eVar.pause();
                this.f9921b.add(eVar);
            }
        }
    }

    public void e() {
        for (com.bumptech.glide.request.e eVar : t3.l.k(this.f9920a)) {
            if (!eVar.b() && !eVar.f()) {
                eVar.clear();
                if (!this.f9922c) {
                    eVar.i();
                } else {
                    this.f9921b.add(eVar);
                }
            }
        }
    }

    public void f() {
        this.f9922c = false;
        for (com.bumptech.glide.request.e eVar : t3.l.k(this.f9920a)) {
            if (!eVar.b() && !eVar.isRunning()) {
                eVar.i();
            }
        }
        this.f9921b.clear();
    }

    public void g(com.bumptech.glide.request.e eVar) {
        this.f9920a.add(eVar);
        if (!this.f9922c) {
            eVar.i();
            return;
        }
        eVar.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f9921b.add(eVar);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f9920a.size() + ", isPaused=" + this.f9922c + "}";
    }
}
