package com.bumptech.glide;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.e;
import com.bumptech.glide.load.engine.r;
import com.bumptech.glide.load.engine.t;
import g3.o;
import g3.p;
import g3.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public class Registry {

    /* renamed from: a  reason: collision with root package name */
    private final q f9459a;

    /* renamed from: b  reason: collision with root package name */
    private final p3.a f9460b;

    /* renamed from: c  reason: collision with root package name */
    private final p3.e f9461c;

    /* renamed from: d  reason: collision with root package name */
    private final p3.f f9462d;

    /* renamed from: e  reason: collision with root package name */
    private final com.bumptech.glide.load.data.f f9463e;

    /* renamed from: f  reason: collision with root package name */
    private final n3.f f9464f;

    /* renamed from: g  reason: collision with root package name */
    private final p3.b f9465g;

    /* renamed from: h  reason: collision with root package name */
    private final p3.d f9466h = new p3.d();

    /* renamed from: i  reason: collision with root package name */
    private final p3.c f9467i = new p3.c();

    /* renamed from: j  reason: collision with root package name */
    private final androidx.core.util.f<List<Throwable>> f9468j;

    /* loaded from: classes.dex */
    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(String str) {
            super(str);
        }
    }

    /* loaded from: classes.dex */
    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }

    /* loaded from: classes.dex */
    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> NoModelLoaderAvailableException(M m10, List<o<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m10);
        }

        public NoModelLoaderAvailableException(Class<?> cls, Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    /* loaded from: classes.dex */
    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    /* loaded from: classes.dex */
    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public Registry() {
        androidx.core.util.f<List<Throwable>> e10 = u3.a.e();
        this.f9468j = e10;
        this.f9459a = new q(e10);
        this.f9460b = new p3.a();
        this.f9461c = new p3.e();
        this.f9462d = new p3.f();
        this.f9463e = new com.bumptech.glide.load.data.f();
        this.f9464f = new n3.f();
        this.f9465g = new p3.b();
        s(Arrays.asList("Animation", "Bitmap", "BitmapDrawable"));
    }

    private <Data, TResource, Transcode> List<com.bumptech.glide.load.engine.h<Data, TResource, Transcode>> f(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f9461c.d(cls, cls2)) {
            for (Class cls5 : this.f9464f.b(cls4, cls3)) {
                arrayList.add(new com.bumptech.glide.load.engine.h(cls, cls4, cls5, this.f9461c.b(cls, cls4), this.f9464f.a(cls4, cls5), this.f9468j));
            }
        }
        return arrayList;
    }

    public <Data> Registry a(Class<Data> cls, b3.a<Data> aVar) {
        this.f9460b.a(cls, aVar);
        return this;
    }

    public <TResource> Registry b(Class<TResource> cls, b3.f<TResource> fVar) {
        this.f9462d.a(cls, fVar);
        return this;
    }

    public <Data, TResource> Registry c(Class<Data> cls, Class<TResource> cls2, b3.e<Data, TResource> eVar) {
        e("legacy_append", cls, cls2, eVar);
        return this;
    }

    public <Model, Data> Registry d(Class<Model> cls, Class<Data> cls2, p<Model, Data> pVar) {
        this.f9459a.a(cls, cls2, pVar);
        return this;
    }

    public <Data, TResource> Registry e(String str, Class<Data> cls, Class<TResource> cls2, b3.e<Data, TResource> eVar) {
        this.f9461c.a(str, eVar, cls, cls2);
        return this;
    }

    public List<ImageHeaderParser> g() {
        List<ImageHeaderParser> b10 = this.f9465g.b();
        if (!b10.isEmpty()) {
            return b10;
        }
        throw new NoImageHeaderParserException();
    }

    public <Data, TResource, Transcode> r<Data, TResource, Transcode> h(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        r<Data, TResource, Transcode> a10 = this.f9467i.a(cls, cls2, cls3);
        if (this.f9467i.c(a10)) {
            return null;
        }
        if (a10 == null) {
            List<com.bumptech.glide.load.engine.h<Data, TResource, Transcode>> f10 = f(cls, cls2, cls3);
            if (f10.isEmpty()) {
                a10 = null;
            } else {
                a10 = new r<>(cls, cls2, cls3, f10, this.f9468j);
            }
            this.f9467i.d(cls, cls2, cls3, a10);
        }
        return a10;
    }

    public <Model> List<o<Model, ?>> i(Model model) {
        return this.f9459a.d(model);
    }

    public <Model, TResource, Transcode> List<Class<?>> j(Class<Model> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        List<Class<?>> a10 = this.f9466h.a(cls, cls2, cls3);
        if (a10 == null) {
            a10 = new ArrayList<>();
            for (Class<?> cls4 : this.f9459a.c(cls)) {
                for (Class<?> cls5 : this.f9461c.d(cls4, cls2)) {
                    if (!this.f9464f.b(cls5, cls3).isEmpty() && !a10.contains(cls5)) {
                        a10.add(cls5);
                    }
                }
            }
            this.f9466h.b(cls, cls2, cls3, Collections.unmodifiableList(a10));
        }
        return a10;
    }

    public <X> b3.f<X> k(t<X> tVar) {
        b3.f<X> b10 = this.f9462d.b(tVar.b());
        if (b10 != null) {
            return b10;
        }
        throw new NoResultEncoderAvailableException(tVar.b());
    }

    public <X> com.bumptech.glide.load.data.e<X> l(X x10) {
        return this.f9463e.a(x10);
    }

    public <X> b3.a<X> m(X x10) {
        b3.a<X> b10 = this.f9460b.b(x10.getClass());
        if (b10 != null) {
            return b10;
        }
        throw new NoSourceEncoderAvailableException(x10.getClass());
    }

    public boolean n(t<?> tVar) {
        if (this.f9462d.b(tVar.b()) != null) {
            return true;
        }
        return false;
    }

    public Registry o(ImageHeaderParser imageHeaderParser) {
        this.f9465g.a(imageHeaderParser);
        return this;
    }

    public Registry p(e.a<?> aVar) {
        this.f9463e.b(aVar);
        return this;
    }

    public <TResource, Transcode> Registry q(Class<TResource> cls, Class<Transcode> cls2, n3.e<TResource, Transcode> eVar) {
        this.f9464f.c(cls, cls2, eVar);
        return this;
    }

    public <Model, Data> Registry r(Class<Model> cls, Class<Data> cls2, p<? extends Model, ? extends Data> pVar) {
        this.f9459a.f(cls, cls2, pVar);
        return this;
    }

    public final Registry s(List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        for (String str : list) {
            arrayList.add(str);
        }
        arrayList.add("legacy_append");
        this.f9461c.e(arrayList);
        return this;
    }
}
