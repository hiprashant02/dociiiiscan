package com.bumptech.glide.manager;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.v;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes.dex */
final class LifecycleLifecycle implements j, androidx.lifecycle.k {

    /* renamed from: a  reason: collision with root package name */
    private final Set<k> f9898a = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    private final Lifecycle f9899b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LifecycleLifecycle(Lifecycle lifecycle) {
        this.f9899b = lifecycle;
        lifecycle.a(this);
    }

    @Override // com.bumptech.glide.manager.j
    public void b(k kVar) {
        this.f9898a.remove(kVar);
    }

    @Override // com.bumptech.glide.manager.j
    public void c(k kVar) {
        this.f9898a.add(kVar);
        if (this.f9899b.b() == Lifecycle.State.DESTROYED) {
            kVar.onDestroy();
        } else if (this.f9899b.b().isAtLeast(Lifecycle.State.STARTED)) {
            kVar.onStart();
        } else {
            kVar.onStop();
        }
    }

    @v(Lifecycle.Event.ON_DESTROY)
    public void onDestroy(androidx.lifecycle.l lVar) {
        for (k kVar : t3.l.k(this.f9898a)) {
            kVar.onDestroy();
        }
        lVar.getLifecycle().d(this);
    }

    @v(Lifecycle.Event.ON_START)
    public void onStart(androidx.lifecycle.l lVar) {
        for (k kVar : t3.l.k(this.f9898a)) {
            kVar.onStart();
        }
    }

    @v(Lifecycle.Event.ON_STOP)
    public void onStop(androidx.lifecycle.l lVar) {
        for (k kVar : t3.l.k(this.f9898a)) {
            kVar.onStop();
        }
    }
}
