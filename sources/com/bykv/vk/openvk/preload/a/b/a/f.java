package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.o;
import com.bykv.vk.openvk.preload.a.q;
import com.bykv.vk.openvk.preload.a.r;
import java.lang.reflect.Type;
import java.util.Map;
/* compiled from: MapTypeAdapterFactory.java */
/* loaded from: classes.dex */
public final class f implements r {

    /* renamed from: a  reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.a.b.b f10089a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f10090b = false;

    public f(com.bykv.vk.openvk.preload.a.b.b bVar) {
        this.f10089a = bVar;
    }

    @Override // com.bykv.vk.openvk.preload.a.r
    public final <T> q<T> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
        q<Boolean> qVar;
        Type b10 = aVar.b();
        if (!Map.class.isAssignableFrom(aVar.a())) {
            return null;
        }
        Type[] b11 = com.bykv.vk.openvk.preload.a.b.a.b(b10, com.bykv.vk.openvk.preload.a.b.a.b(b10));
        Type type = b11[0];
        if (type != Boolean.TYPE && type != Boolean.class) {
            qVar = dVar.a((com.bykv.vk.openvk.preload.a.c.a) com.bykv.vk.openvk.preload.a.c.a.a(type));
        } else {
            qVar = m.f10132c;
        }
        q<T> a10 = dVar.a((com.bykv.vk.openvk.preload.a.c.a) com.bykv.vk.openvk.preload.a.c.a.a(b11[1]));
        com.bykv.vk.openvk.preload.a.b.h<T> a11 = this.f10089a.a(aVar);
        return new a(dVar, b11[0], qVar, b11[1], a10, a11);
    }

    /* compiled from: MapTypeAdapterFactory.java */
    /* loaded from: classes.dex */
    final class a<K, V> extends q<Map<K, V>> {

        /* renamed from: a  reason: collision with root package name */
        private final q<K> f10091a;

        /* renamed from: b  reason: collision with root package name */
        private final q<V> f10092b;

        /* renamed from: c  reason: collision with root package name */
        private final com.bykv.vk.openvk.preload.a.b.h<? extends Map<K, V>> f10093c;

        public a(com.bykv.vk.openvk.preload.a.d dVar, Type type, q<K> qVar, Type type2, q<V> qVar2, com.bykv.vk.openvk.preload.a.b.h<? extends Map<K, V>> hVar) {
            this.f10091a = new l(dVar, qVar, type);
            this.f10092b = new l(dVar, qVar2, type2);
            this.f10093c = hVar;
        }

        @Override // com.bykv.vk.openvk.preload.a.q
        public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) {
            Map map = (Map) obj;
            if (map == null) {
                cVar.h();
                return;
            }
            cVar.f();
            for (Map.Entry<K, V> entry : map.entrySet()) {
                cVar.a(String.valueOf(entry.getKey()));
                this.f10092b.a(cVar, entry.getValue());
            }
            cVar.g();
        }

        @Override // com.bykv.vk.openvk.preload.a.q
        public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) {
            com.bykv.vk.openvk.preload.a.d.b f10 = aVar.f();
            if (f10 == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                aVar.j();
                return null;
            }
            Map<K, V> a10 = this.f10093c.a();
            if (f10 == com.bykv.vk.openvk.preload.a.d.b.BEGIN_ARRAY) {
                aVar.a();
                while (aVar.e()) {
                    aVar.a();
                    K a11 = this.f10091a.a(aVar);
                    if (a10.put(a11, this.f10092b.a(aVar)) == null) {
                        aVar.b();
                    } else {
                        throw new o("duplicate key: ".concat(String.valueOf(a11)));
                    }
                }
                aVar.b();
            } else {
                aVar.c();
                while (aVar.e()) {
                    com.bykv.vk.openvk.preload.a.b.e.f10217a.a(aVar);
                    K a12 = this.f10091a.a(aVar);
                    if (a10.put(a12, this.f10092b.a(aVar)) != null) {
                        throw new o("duplicate key: ".concat(String.valueOf(a12)));
                    }
                }
                aVar.d();
            }
            return a10;
        }
    }
}
