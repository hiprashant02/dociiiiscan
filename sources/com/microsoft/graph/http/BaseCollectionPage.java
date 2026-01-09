package com.microsoft.graph.http;

import com.google.gson.k;
import com.microsoft.graph.serializer.a;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kg.f;
/* loaded from: classes4.dex */
public class BaseCollectionPage<T, T2 extends f<T>> implements f0 {

    /* renamed from: a  reason: collision with root package name */
    private a f30550a;

    /* renamed from: b  reason: collision with root package name */
    private final List<T> f30551b;

    /* renamed from: c  reason: collision with root package name */
    private final T2 f30552c;

    public BaseCollectionPage(ICollectionResponse<T> iCollectionResponse, T2 t22) {
        this(iCollectionResponse.values(), t22, iCollectionResponse.c());
    }

    public List<T> a() {
        return new ArrayList(this.f30551b);
    }

    public T2 b() {
        return this.f30552c;
    }

    @Override // com.microsoft.graph.serializer.f0
    public final a c() {
        return this.f30550a;
    }

    public BaseCollectionPage(List<T> list, T2 t22) {
        this.f30550a = new a(this);
        this.f30551b = Collections.unmodifiableList(list == null ? new ArrayList<>() : list);
        this.f30552c = t22;
    }

    public BaseCollectionPage(List<T> list, T2 t22, a aVar) {
        this(list, t22);
        c().putAll(aVar);
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
