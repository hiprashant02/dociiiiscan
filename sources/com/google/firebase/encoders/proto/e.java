package com.google.firebase.encoders.proto;

import com.google.firebase.encoders.EncodingException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
/* compiled from: ProtobufEncoder.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a */
    private final Map<Class<?>, lc.c<?>> f18616a;

    /* renamed from: b */
    private final Map<Class<?>, lc.e<?>> f18617b;

    /* renamed from: c */
    private final lc.c<Object> f18618c;

    /* compiled from: ProtobufEncoder.java */
    /* loaded from: classes2.dex */
    public static final class a implements mc.b<a> {

        /* renamed from: d */
        private static final lc.c<Object> f18619d = new oc.b();

        /* renamed from: a */
        private final Map<Class<?>, lc.c<?>> f18620a = new HashMap();

        /* renamed from: b */
        private final Map<Class<?>, lc.e<?>> f18621b = new HashMap();

        /* renamed from: c */
        private lc.c<Object> f18622c = f18619d;

        public static /* synthetic */ void d(Object obj, lc.d dVar) {
            throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        public e b() {
            return new e(new HashMap(this.f18620a), new HashMap(this.f18621b), this.f18622c);
        }

        public a c(mc.a aVar) {
            aVar.configure(this);
            return this;
        }

        @Override // mc.b
        /* renamed from: e */
        public <U> a registerEncoder(Class<U> cls, lc.c<? super U> cVar) {
            this.f18620a.put(cls, cVar);
            this.f18621b.remove(cls);
            return this;
        }
    }

    e(Map<Class<?>, lc.c<?>> map, Map<Class<?>, lc.e<?>> map2, lc.c<Object> cVar) {
        this.f18616a = map;
        this.f18617b = map2;
        this.f18618c = cVar;
    }

    public static a a() {
        return new a();
    }

    public void b(Object obj, OutputStream outputStream) {
        new d(outputStream, this.f18616a, this.f18617b, this.f18618c).o(obj);
    }

    public byte[] c(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            b(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
