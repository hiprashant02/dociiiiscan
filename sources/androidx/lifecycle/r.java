package androidx.lifecycle;

import java.util.Iterator;
import java.util.Map;
/* compiled from: MediatorLiveData.java */
/* loaded from: classes.dex */
public class r<T> extends t<T> {

    /* renamed from: l  reason: collision with root package name */
    private l.b<LiveData<?>, a<?>> f5774l = new l.b<>();

    /* compiled from: MediatorLiveData.java */
    /* loaded from: classes.dex */
    private static class a<V> implements u<V> {

        /* renamed from: a  reason: collision with root package name */
        final LiveData<V> f5775a;

        /* renamed from: b  reason: collision with root package name */
        final u<? super V> f5776b;

        /* renamed from: c  reason: collision with root package name */
        int f5777c = -1;

        a(LiveData<V> liveData, u<? super V> uVar) {
            this.f5775a = liveData;
            this.f5776b = uVar;
        }

        @Override // androidx.lifecycle.u
        public void a(V v10) {
            if (this.f5777c != this.f5775a.g()) {
                this.f5777c = this.f5775a.g();
                this.f5776b.a(v10);
            }
        }

        void b() {
            this.f5775a.j(this);
        }

        void c() {
            this.f5775a.n(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.LiveData
    public void k() {
        Iterator<Map.Entry<LiveData<?>, a<?>>> it2 = this.f5774l.iterator();
        while (it2.hasNext()) {
            it2.next().getValue().b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.LiveData
    public void l() {
        Iterator<Map.Entry<LiveData<?>, a<?>>> it2 = this.f5774l.iterator();
        while (it2.hasNext()) {
            it2.next().getValue().c();
        }
    }

    public <S> void p(LiveData<S> liveData, u<? super S> uVar) {
        if (liveData != null) {
            a<?> aVar = new a<>(liveData, uVar);
            a<?> f10 = this.f5774l.f(liveData, aVar);
            if (f10 != null && f10.f5776b != uVar) {
                throw new IllegalArgumentException("This source was already added with the different observer");
            }
            if (f10 == null && h()) {
                aVar.b();
                return;
            }
            return;
        }
        throw new NullPointerException("source cannot be null");
    }

    public <S> void q(LiveData<S> liveData) {
        a<?> g10 = this.f5774l.g(liveData);
        if (g10 != null) {
            g10.c();
        }
    }
}
