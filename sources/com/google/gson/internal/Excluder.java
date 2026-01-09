package com.google.gson.internal;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.q;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public final class Excluder implements q, Cloneable {

    /* renamed from: g  reason: collision with root package name */
    public static final Excluder f19923g = new Excluder();

    /* renamed from: d  reason: collision with root package name */
    private boolean f19927d;

    /* renamed from: a  reason: collision with root package name */
    private double f19924a = -1.0d;

    /* renamed from: b  reason: collision with root package name */
    private int f19925b = Sdk$SDKError.Reason.PRIVACY_URL_ERROR_VALUE;

    /* renamed from: c  reason: collision with root package name */
    private boolean f19926c = true;

    /* renamed from: e  reason: collision with root package name */
    private List<com.google.gson.a> f19928e = Collections.emptyList();

    /* renamed from: f  reason: collision with root package name */
    private List<com.google.gson.a> f19929f = Collections.emptyList();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: com.google.gson.internal.Excluder$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass1<T> extends TypeAdapter<T> {

        /* renamed from: a  reason: collision with root package name */
        private TypeAdapter<T> f19930a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f19931b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f19932c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Gson f19933d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ com.google.gson.reflect.a f19934e;

        AnonymousClass1(boolean z10, boolean z11, Gson gson, com.google.gson.reflect.a aVar) {
            this.f19931b = z10;
            this.f19932c = z11;
            this.f19933d = gson;
            this.f19934e = aVar;
        }

        private TypeAdapter<T> a() {
            TypeAdapter<T> typeAdapter = this.f19930a;
            if (typeAdapter == null) {
                TypeAdapter<T> s10 = this.f19933d.s(Excluder.this, this.f19934e);
                this.f19930a = s10;
                return s10;
            }
            return typeAdapter;
        }

        @Override // com.google.gson.TypeAdapter
        public T read(com.google.gson.stream.a aVar) {
            if (this.f19931b) {
                aVar.skipValue();
                return null;
            }
            return a().read(aVar);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(com.google.gson.stream.b bVar, T t10) {
            if (this.f19932c) {
                bVar.x();
            } else {
                a().write(bVar, t10);
            }
        }
    }

    private boolean c(Class<?> cls) {
        if (this.f19924a != -1.0d && !m((md.d) cls.getAnnotation(md.d.class), (md.e) cls.getAnnotation(md.e.class))) {
            return true;
        }
        if (!this.f19926c && i(cls)) {
            return true;
        }
        return h(cls);
    }

    private boolean d(Class<?> cls, boolean z10) {
        List<com.google.gson.a> list;
        if (z10) {
            list = this.f19928e;
        } else {
            list = this.f19929f;
        }
        for (com.google.gson.a aVar : list) {
            if (aVar.b(cls)) {
                return true;
            }
        }
        return false;
    }

    private boolean h(Class<?> cls) {
        if (!Enum.class.isAssignableFrom(cls) && !j(cls) && (cls.isAnonymousClass() || cls.isLocalClass())) {
            return true;
        }
        return false;
    }

    private boolean i(Class<?> cls) {
        if (cls.isMemberClass() && !j(cls)) {
            return true;
        }
        return false;
    }

    private boolean j(Class<?> cls) {
        if ((cls.getModifiers() & 8) != 0) {
            return true;
        }
        return false;
    }

    private boolean k(md.d dVar) {
        if (dVar == null) {
            return true;
        }
        if (this.f19924a >= dVar.value()) {
            return true;
        }
        return false;
    }

    private boolean l(md.e eVar) {
        if (eVar == null) {
            return true;
        }
        if (this.f19924a < eVar.value()) {
            return true;
        }
        return false;
    }

    private boolean m(md.d dVar, md.e eVar) {
        if (k(dVar) && l(eVar)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Excluder clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    public boolean b(Class<?> cls, boolean z10) {
        if (!c(cls) && !d(cls, z10)) {
            return false;
        }
        return true;
    }

    @Override // com.google.gson.q
    public <T> TypeAdapter<T> create(Gson gson, com.google.gson.reflect.a<T> aVar) {
        boolean z10;
        boolean z11;
        Class<? super T> rawType = aVar.getRawType();
        boolean c10 = c(rawType);
        if (!c10 && !d(rawType, true)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!c10 && !d(rawType, false)) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z10 && !z11) {
            return null;
        }
        return new AnonymousClass1(z11, z10, gson, aVar);
    }

    public boolean e(Field field, boolean z10) {
        List<com.google.gson.a> list;
        md.a aVar;
        if ((this.f19925b & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f19924a != -1.0d && !m((md.d) field.getAnnotation(md.d.class), (md.e) field.getAnnotation(md.e.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.f19927d && ((aVar = (md.a) field.getAnnotation(md.a.class)) == null || (!z10 ? !aVar.deserialize() : !aVar.serialize()))) {
            return true;
        }
        if ((!this.f19926c && i(field.getType())) || h(field.getType())) {
            return true;
        }
        if (z10) {
            list = this.f19928e;
        } else {
            list = this.f19929f;
        }
        if (!list.isEmpty()) {
            com.google.gson.b bVar = new com.google.gson.b(field);
            for (com.google.gson.a aVar2 : list) {
                if (aVar2.a(bVar)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public Excluder g() {
        Excluder clone = clone();
        clone.f19927d = true;
        return clone;
    }

    public Excluder o(int... iArr) {
        Excluder clone = clone();
        clone.f19925b = 0;
        for (int i10 : iArr) {
            clone.f19925b = i10 | clone.f19925b;
        }
        return clone;
    }
}
