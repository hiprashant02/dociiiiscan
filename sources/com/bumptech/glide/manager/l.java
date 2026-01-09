package com.bumptech.glide.manager;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle;
import com.bumptech.glide.manager.n;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LifecycleRequestManagerRetriever.java */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    final Map<Lifecycle, com.bumptech.glide.h> f9908a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final n.b f9909b;

    /* compiled from: LifecycleRequestManagerRetriever.java */
    /* loaded from: classes.dex */
    private final class b implements o {

        /* renamed from: a  reason: collision with root package name */
        private final w f9912a;

        b(w wVar) {
            this.f9912a = wVar;
        }

        private void b(w wVar, Set<com.bumptech.glide.h> set) {
            List<Fragment> w02 = wVar.w0();
            int size = w02.size();
            for (int i10 = 0; i10 < size; i10++) {
                Fragment fragment = w02.get(i10);
                b(fragment.getChildFragmentManager(), set);
                com.bumptech.glide.h a10 = l.this.a(fragment.getLifecycle());
                if (a10 != null) {
                    set.add(a10);
                }
            }
        }

        @Override // com.bumptech.glide.manager.o
        public Set<com.bumptech.glide.h> a() {
            HashSet hashSet = new HashSet();
            b(this.f9912a, hashSet);
            return hashSet;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(n.b bVar) {
        this.f9909b = bVar;
    }

    com.bumptech.glide.h a(Lifecycle lifecycle) {
        t3.l.b();
        return this.f9908a.get(lifecycle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.bumptech.glide.h b(Context context, com.bumptech.glide.b bVar, Lifecycle lifecycle, w wVar, boolean z10) {
        t3.l.b();
        com.bumptech.glide.h a10 = a(lifecycle);
        if (a10 == null) {
            LifecycleLifecycle lifecycleLifecycle = new LifecycleLifecycle(lifecycle);
            com.bumptech.glide.h a11 = this.f9909b.a(bVar, lifecycleLifecycle, new b(wVar), context);
            this.f9908a.put(lifecycle, a11);
            lifecycleLifecycle.c(new a(lifecycle));
            if (z10) {
                a11.onStart();
            }
            return a11;
        }
        return a10;
    }

    /* compiled from: LifecycleRequestManagerRetriever.java */
    /* loaded from: classes.dex */
    class a implements k {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Lifecycle f9910a;

        a(Lifecycle lifecycle) {
            this.f9910a = lifecycle;
        }

        @Override // com.bumptech.glide.manager.k
        public void onDestroy() {
            l.this.f9908a.remove(this.f9910a);
        }

        @Override // com.bumptech.glide.manager.k
        public void onStart() {
        }

        @Override // com.bumptech.glide.manager.k
        public void onStop() {
        }
    }
}
