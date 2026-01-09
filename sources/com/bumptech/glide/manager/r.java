package com.bumptech.glide.manager;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
/* compiled from: TargetTracker.java */
/* loaded from: classes.dex */
public final class r implements k {

    /* renamed from: a  reason: collision with root package name */
    private final Set<q3.h<?>> f9937a = Collections.newSetFromMap(new WeakHashMap());

    public void b() {
        this.f9937a.clear();
    }

    public List<q3.h<?>> c() {
        return t3.l.k(this.f9937a);
    }

    public void k(q3.h<?> hVar) {
        this.f9937a.add(hVar);
    }

    public void l(q3.h<?> hVar) {
        this.f9937a.remove(hVar);
    }

    @Override // com.bumptech.glide.manager.k
    public void onDestroy() {
        for (q3.h hVar : t3.l.k(this.f9937a)) {
            hVar.onDestroy();
        }
    }

    @Override // com.bumptech.glide.manager.k
    public void onStart() {
        for (q3.h hVar : t3.l.k(this.f9937a)) {
            hVar.onStart();
        }
    }

    @Override // com.bumptech.glide.manager.k
    public void onStop() {
        for (q3.h hVar : t3.l.k(this.f9937a)) {
            hVar.onStop();
        }
    }
}
