package com.bykv.vk.openvk.preload.a.c;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
/* compiled from: TypeToken.java */
/* loaded from: classes.dex */
public class a<T> {

    /* renamed from: a  reason: collision with root package name */
    private Class<? super T> f10249a;

    /* renamed from: b  reason: collision with root package name */
    private Type f10250b;

    /* renamed from: c  reason: collision with root package name */
    private int f10251c;

    /* JADX INFO: Access modifiers changed from: protected */
    public a() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (!(genericSuperclass instanceof Class)) {
            Type a10 = com.bykv.vk.openvk.preload.a.b.a.a(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
            this.f10250b = a10;
            this.f10249a = (Class<? super T>) com.bykv.vk.openvk.preload.a.b.a.b(a10);
            this.f10251c = this.f10250b.hashCode();
            return;
        }
        throw new RuntimeException("Missing type parameter.");
    }

    public final Class<? super T> a() {
        return this.f10249a;
    }

    public final Type b() {
        return this.f10250b;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof a) && com.bykv.vk.openvk.preload.a.b.a.a(this.f10250b, ((a) obj).f10250b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f10251c;
    }

    public final String toString() {
        return com.bykv.vk.openvk.preload.a.b.a.c(this.f10250b);
    }

    public static a<?> a(Type type) {
        return new a<>(type);
    }

    public static <T> a<T> a(Class<T> cls) {
        return new a<>(cls);
    }

    private a(Type type) {
        Type a10 = com.bykv.vk.openvk.preload.a.b.a.a((Type) com.bykv.vk.openvk.preload.falconx.a.a.a(type));
        this.f10250b = a10;
        this.f10249a = (Class<? super T>) com.bykv.vk.openvk.preload.a.b.a.b(a10);
        this.f10251c = this.f10250b.hashCode();
    }
}
