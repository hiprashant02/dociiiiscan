package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.q;
import com.bykv.vk.openvk.preload.a.r;
import java.lang.reflect.Type;
import java.util.Collection;
/* compiled from: CollectionTypeAdapterFactory.java */
/* loaded from: classes.dex */
public final class b implements r {

    /* renamed from: a  reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.a.b.b f10073a;

    public b(com.bykv.vk.openvk.preload.a.b.b bVar) {
        this.f10073a = bVar;
    }

    @Override // com.bykv.vk.openvk.preload.a.r
    public final <T> q<T> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
        Type b10 = aVar.b();
        Class<? super T> a10 = aVar.a();
        if (!Collection.class.isAssignableFrom(a10)) {
            return null;
        }
        Type a11 = com.bykv.vk.openvk.preload.a.b.a.a(b10, (Class<?>) a10);
        return new a(dVar, a11, dVar.a((com.bykv.vk.openvk.preload.a.c.a) com.bykv.vk.openvk.preload.a.c.a.a(a11)), this.f10073a.a(aVar));
    }

    /* compiled from: CollectionTypeAdapterFactory.java */
    /* loaded from: classes.dex */
    static final class a<E> extends q<Collection<E>> {

        /* renamed from: a  reason: collision with root package name */
        private final q<E> f10077a;

        /* renamed from: b  reason: collision with root package name */
        private final com.bykv.vk.openvk.preload.a.b.h<? extends Collection<E>> f10078b;

        public a(com.bykv.vk.openvk.preload.a.d dVar, Type type, q<E> qVar, com.bykv.vk.openvk.preload.a.b.h<? extends Collection<E>> hVar) {
            this.f10077a = new l(dVar, qVar, type);
            this.f10078b = hVar;
        }

        @Override // com.bykv.vk.openvk.preload.a.q
        public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) {
            Collection<E> collection = (Collection) obj;
            if (collection == null) {
                cVar.h();
                return;
            }
            cVar.d();
            for (E e10 : collection) {
                this.f10077a.a(cVar, e10);
            }
            cVar.e();
        }

        @Override // com.bykv.vk.openvk.preload.a.q
        public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) {
            if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                aVar.j();
                return null;
            }
            Collection<E> a10 = this.f10078b.a();
            aVar.a();
            while (aVar.e()) {
                a10.add(this.f10077a.a(aVar));
            }
            aVar.b();
            return a10;
        }
    }
}
