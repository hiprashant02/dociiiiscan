package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.b.a.h;
import com.bykv.vk.openvk.preload.a.q;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TypeAdapterRuntimeTypeWrapper.java */
/* loaded from: classes.dex */
public final class l<T> extends q<T> {

    /* renamed from: a  reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.a.d f10127a;

    /* renamed from: b  reason: collision with root package name */
    private final q<T> f10128b;

    /* renamed from: c  reason: collision with root package name */
    private final Type f10129c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(com.bykv.vk.openvk.preload.a.d dVar, q<T> qVar, Type type) {
        this.f10127a = dVar;
        this.f10128b = qVar;
        this.f10129c = type;
    }

    @Override // com.bykv.vk.openvk.preload.a.q
    public final T a(com.bykv.vk.openvk.preload.a.d.a aVar) {
        return this.f10128b.a(aVar);
    }

    @Override // com.bykv.vk.openvk.preload.a.q
    public final void a(com.bykv.vk.openvk.preload.a.d.c cVar, T t10) {
        q<T> qVar = this.f10128b;
        Type type = this.f10129c;
        if (t10 != null && (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class))) {
            type = t10.getClass();
        }
        if (type != this.f10129c) {
            qVar = this.f10127a.a((com.bykv.vk.openvk.preload.a.c.a) com.bykv.vk.openvk.preload.a.c.a.a(type));
            if (qVar instanceof h.a) {
                q<T> qVar2 = this.f10128b;
                if (!(qVar2 instanceof h.a)) {
                    qVar = qVar2;
                }
            }
        }
        qVar.a(cVar, t10);
    }
}
