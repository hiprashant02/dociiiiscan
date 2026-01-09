package com.microsoft.graph.identitygovernance.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Parameter implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30589a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30590b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: c  reason: collision with root package name */
    public String f30591c;
    @a
    @c(alternate = {"Values"}, value = "values")

    /* renamed from: d  reason: collision with root package name */
    public List<String> f30592d;
    @a
    @c(alternate = {"ValueType"}, value = "valueType")

    /* renamed from: e  reason: collision with root package name */
    public ValueType f30593e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30590b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
