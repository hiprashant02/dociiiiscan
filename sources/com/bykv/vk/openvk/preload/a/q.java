package com.bykv.vk.openvk.preload.a;
/* compiled from: TypeAdapter.java */
/* loaded from: classes.dex */
public abstract class q<T> {
    public final q<T> a() {
        return new q<T>() { // from class: com.bykv.vk.openvk.preload.a.q.1
            @Override // com.bykv.vk.openvk.preload.a.q
            public final void a(com.bykv.vk.openvk.preload.a.d.c cVar, T t10) {
                if (t10 == null) {
                    cVar.h();
                } else {
                    q.this.a(cVar, t10);
                }
            }

            @Override // com.bykv.vk.openvk.preload.a.q
            public final T a(com.bykv.vk.openvk.preload.a.d.a aVar) {
                if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    aVar.j();
                    return null;
                }
                return (T) q.this.a(aVar);
            }
        };
    }

    public abstract T a(com.bykv.vk.openvk.preload.a.d.a aVar);

    public abstract void a(com.bykv.vk.openvk.preload.a.d.c cVar, T t10);
}
