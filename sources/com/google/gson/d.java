package com.google.gson;

import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.DefaultDateTypeAdapter;
import com.google.gson.internal.bind.TreeTypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
/* compiled from: GsonBuilder.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private Excluder f19902a = Excluder.f19923g;

    /* renamed from: b  reason: collision with root package name */
    private LongSerializationPolicy f19903b = LongSerializationPolicy.DEFAULT;

    /* renamed from: c  reason: collision with root package name */
    private c f19904c = FieldNamingPolicy.IDENTITY;

    /* renamed from: d  reason: collision with root package name */
    private final Map<Type, e<?>> f19905d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private final List<q> f19906e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private final List<q> f19907f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private boolean f19908g = false;

    /* renamed from: h  reason: collision with root package name */
    private String f19909h = Gson.f19869z;

    /* renamed from: i  reason: collision with root package name */
    private int f19910i = 2;

    /* renamed from: j  reason: collision with root package name */
    private int f19911j = 2;

    /* renamed from: k  reason: collision with root package name */
    private boolean f19912k = false;

    /* renamed from: l  reason: collision with root package name */
    private boolean f19913l = false;

    /* renamed from: m  reason: collision with root package name */
    private boolean f19914m = true;

    /* renamed from: n  reason: collision with root package name */
    private boolean f19915n = false;

    /* renamed from: o  reason: collision with root package name */
    private boolean f19916o = false;

    /* renamed from: p  reason: collision with root package name */
    private boolean f19917p = false;

    /* renamed from: q  reason: collision with root package name */
    private boolean f19918q = true;

    /* renamed from: r  reason: collision with root package name */
    private p f19919r = Gson.B;

    /* renamed from: s  reason: collision with root package name */
    private p f19920s = Gson.C;

    /* renamed from: t  reason: collision with root package name */
    private final LinkedList<ReflectionAccessFilter> f19921t = new LinkedList<>();

    private void a(String str, int i10, int i11, List<q> list) {
        q qVar;
        q qVar2;
        boolean z10 = com.google.gson.internal.sql.a.f20140a;
        q qVar3 = null;
        if (str != null && !str.trim().isEmpty()) {
            qVar = DefaultDateTypeAdapter.b.f19953b.b(str);
            if (z10) {
                qVar3 = com.google.gson.internal.sql.a.f20142c.b(str);
                qVar2 = com.google.gson.internal.sql.a.f20141b.b(str);
            }
            qVar2 = null;
        } else if (i10 != 2 && i11 != 2) {
            q a10 = DefaultDateTypeAdapter.b.f19953b.a(i10, i11);
            if (z10) {
                qVar3 = com.google.gson.internal.sql.a.f20142c.a(i10, i11);
                q a11 = com.google.gson.internal.sql.a.f20141b.a(i10, i11);
                qVar = a10;
                qVar2 = a11;
            } else {
                qVar = a10;
                qVar2 = null;
            }
        } else {
            return;
        }
        list.add(qVar);
        if (z10) {
            list.add(qVar3);
            list.add(qVar2);
        }
    }

    public Gson b() {
        List<q> arrayList = new ArrayList<>(this.f19906e.size() + this.f19907f.size() + 3);
        arrayList.addAll(this.f19906e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f19907f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        a(this.f19909h, this.f19910i, this.f19911j, arrayList);
        return new Gson(this.f19902a, this.f19904c, new HashMap(this.f19905d), this.f19908g, this.f19912k, this.f19916o, this.f19914m, this.f19915n, this.f19917p, this.f19913l, this.f19918q, this.f19903b, this.f19909h, this.f19910i, this.f19911j, new ArrayList(this.f19906e), new ArrayList(this.f19907f), arrayList, this.f19919r, this.f19920s, new ArrayList(this.f19921t));
    }

    public d c(int... iArr) {
        Objects.requireNonNull(iArr);
        this.f19902a = this.f19902a.o(iArr);
        return this;
    }

    public d d() {
        this.f19902a = this.f19902a.g();
        return this;
    }

    public d e(Type type, Object obj) {
        boolean z10;
        Objects.requireNonNull(type);
        boolean z11 = obj instanceof o;
        if (!z11 && !(obj instanceof h) && !(obj instanceof e) && !(obj instanceof TypeAdapter)) {
            z10 = false;
        } else {
            z10 = true;
        }
        com.google.gson.internal.a.a(z10);
        if (obj instanceof e) {
            this.f19905d.put(type, (e) obj);
        }
        if (z11 || (obj instanceof h)) {
            this.f19906e.add(TreeTypeAdapter.c(com.google.gson.reflect.a.get(type), obj));
        }
        if (obj instanceof TypeAdapter) {
            this.f19906e.add(TypeAdapters.a(com.google.gson.reflect.a.get(type), (TypeAdapter) obj));
        }
        return this;
    }

    public d f(q qVar) {
        Objects.requireNonNull(qVar);
        this.f19906e.add(qVar);
        return this;
    }

    public d g(Class<?> cls, Object obj) {
        boolean z10;
        Objects.requireNonNull(cls);
        boolean z11 = obj instanceof o;
        if (!z11 && !(obj instanceof h) && !(obj instanceof TypeAdapter)) {
            z10 = false;
        } else {
            z10 = true;
        }
        com.google.gson.internal.a.a(z10);
        if ((obj instanceof h) || z11) {
            this.f19907f.add(TreeTypeAdapter.d(cls, obj));
        }
        if (obj instanceof TypeAdapter) {
            this.f19906e.add(TypeAdapters.e(cls, (TypeAdapter) obj));
        }
        return this;
    }

    public d h() {
        this.f19908g = true;
        return this;
    }

    public d i(FieldNamingPolicy fieldNamingPolicy) {
        return j(fieldNamingPolicy);
    }

    public d j(c cVar) {
        Objects.requireNonNull(cVar);
        this.f19904c = cVar;
        return this;
    }

    public d k() {
        this.f19915n = true;
        return this;
    }
}
