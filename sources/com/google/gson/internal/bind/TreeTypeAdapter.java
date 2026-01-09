package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.i;
import com.google.gson.internal.l;
import com.google.gson.n;
import com.google.gson.o;
import com.google.gson.q;
import java.lang.reflect.Type;
/* loaded from: classes2.dex */
public final class TreeTypeAdapter<T> extends SerializationDelegatingTypeAdapter<T> {

    /* renamed from: a  reason: collision with root package name */
    private final o<T> f19996a;

    /* renamed from: b  reason: collision with root package name */
    private final h<T> f19997b;

    /* renamed from: c  reason: collision with root package name */
    final Gson f19998c;

    /* renamed from: d  reason: collision with root package name */
    private final com.google.gson.reflect.a<T> f19999d;

    /* renamed from: e  reason: collision with root package name */
    private final q f20000e;

    /* renamed from: f  reason: collision with root package name */
    private final TreeTypeAdapter<T>.b f20001f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f20002g;

    /* renamed from: h  reason: collision with root package name */
    private volatile TypeAdapter<T> f20003h;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class SingleTypeFactory implements q {

        /* renamed from: a  reason: collision with root package name */
        private final com.google.gson.reflect.a<?> f20004a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f20005b;

        /* renamed from: c  reason: collision with root package name */
        private final Class<?> f20006c;

        /* renamed from: d  reason: collision with root package name */
        private final o<?> f20007d;

        /* renamed from: e  reason: collision with root package name */
        private final h<?> f20008e;

        SingleTypeFactory(Object obj, com.google.gson.reflect.a<?> aVar, boolean z10, Class<?> cls) {
            o<?> oVar;
            boolean z11;
            if (obj instanceof o) {
                oVar = (o) obj;
            } else {
                oVar = null;
            }
            this.f20007d = oVar;
            h<?> hVar = obj instanceof h ? (h) obj : null;
            this.f20008e = hVar;
            if (oVar == null && hVar == null) {
                z11 = false;
            } else {
                z11 = true;
            }
            com.google.gson.internal.a.a(z11);
            this.f20004a = aVar;
            this.f20005b = z10;
            this.f20006c = cls;
        }

        @Override // com.google.gson.q
        public <T> TypeAdapter<T> create(Gson gson, com.google.gson.reflect.a<T> aVar) {
            boolean isAssignableFrom;
            com.google.gson.reflect.a<?> aVar2 = this.f20004a;
            if (aVar2 != null) {
                if (!aVar2.equals(aVar) && (!this.f20005b || this.f20004a.getType() != aVar.getRawType())) {
                    isAssignableFrom = false;
                } else {
                    isAssignableFrom = true;
                }
            } else {
                isAssignableFrom = this.f20006c.isAssignableFrom(aVar.getRawType());
            }
            if (isAssignableFrom) {
                return new TreeTypeAdapter(this.f20007d, this.f20008e, gson, aVar, this);
            }
            return null;
        }
    }

    /* loaded from: classes2.dex */
    private final class b implements n, g {
        private b() {
        }

        @Override // com.google.gson.n
        public i a(Object obj, Type type) {
            return TreeTypeAdapter.this.f19998c.F(obj, type);
        }

        @Override // com.google.gson.g
        public <R> R b(i iVar, Type type) {
            return (R) TreeTypeAdapter.this.f19998c.i(iVar, type);
        }
    }

    public TreeTypeAdapter(o<T> oVar, h<T> hVar, Gson gson, com.google.gson.reflect.a<T> aVar, q qVar, boolean z10) {
        this.f20001f = new b();
        this.f19996a = oVar;
        this.f19997b = hVar;
        this.f19998c = gson;
        this.f19999d = aVar;
        this.f20000e = qVar;
        this.f20002g = z10;
    }

    private TypeAdapter<T> b() {
        TypeAdapter<T> typeAdapter = this.f20003h;
        if (typeAdapter == null) {
            TypeAdapter<T> s10 = this.f19998c.s(this.f20000e, this.f19999d);
            this.f20003h = s10;
            return s10;
        }
        return typeAdapter;
    }

    public static q c(com.google.gson.reflect.a<?> aVar, Object obj) {
        boolean z10;
        if (aVar.getType() == aVar.getRawType()) {
            z10 = true;
        } else {
            z10 = false;
        }
        return new SingleTypeFactory(obj, aVar, z10, null);
    }

    public static q d(Class<?> cls, Object obj) {
        return new SingleTypeFactory(obj, null, false, cls);
    }

    @Override // com.google.gson.internal.bind.SerializationDelegatingTypeAdapter
    public TypeAdapter<T> a() {
        if (this.f19996a != null) {
            return this;
        }
        return b();
    }

    @Override // com.google.gson.TypeAdapter
    public T read(com.google.gson.stream.a aVar) {
        if (this.f19997b == null) {
            return b().read(aVar);
        }
        i a10 = l.a(aVar);
        if (this.f20002g && a10.l()) {
            return null;
        }
        return this.f19997b.deserialize(a10, this.f19999d.getType(), this.f20001f);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(com.google.gson.stream.b bVar, T t10) {
        o<T> oVar = this.f19996a;
        if (oVar == null) {
            b().write(bVar, t10);
        } else if (this.f20002g && t10 == null) {
            bVar.x();
        } else {
            l.b(oVar.serialize(t10, this.f19999d.getType(), this.f20001f), bVar);
        }
    }

    public TreeTypeAdapter(o<T> oVar, h<T> hVar, Gson gson, com.google.gson.reflect.a<T> aVar, q qVar) {
        this(oVar, hVar, gson, aVar, qVar, true);
    }
}
