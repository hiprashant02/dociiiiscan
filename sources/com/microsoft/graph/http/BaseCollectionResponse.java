package com.microsoft.graph.http;

import com.google.gson.f;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.List;
import java.util.Objects;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public abstract class BaseCollectionResponse<T> implements ICollectionResponse<T> {
    @a
    @c("value")

    /* renamed from: a  reason: collision with root package name */
    public List<T> f30553a;
    @a(serialize = false)
    @c("@odata.nextLink")

    /* renamed from: b  reason: collision with root package name */
    public String f30554b;

    /* renamed from: c  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30555c = new com.microsoft.graph.serializer.a(this);

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30555c;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        List<T> list;
        Objects.requireNonNull(g0Var, "parameter serializer cannot be null");
        Objects.requireNonNull(kVar, "parameter json cannot be null");
        if (kVar.v("value") && (list = this.f30553a) != null && !list.isEmpty()) {
            f t10 = kVar.t("value");
            for (int i10 = 0; i10 < t10.size() && i10 < this.f30553a.size(); i10++) {
                T t11 = this.f30553a.get(i10);
                if ((t11 instanceof f0) && t10.q(i10).m()) {
                    ((f0) t11).d(g0Var, t10.q(i10).g());
                }
            }
        }
    }

    @Override // com.microsoft.graph.http.ICollectionResponse
    public String g() {
        return this.f30554b;
    }

    @Override // com.microsoft.graph.http.ICollectionResponse
    public List<T> values() {
        return this.f30553a;
    }
}
