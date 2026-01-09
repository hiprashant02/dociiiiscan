package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackageAnswer implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30737a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30738b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DisplayValue"}, value = "displayValue")

    /* renamed from: c  reason: collision with root package name */
    public String f30739c;
    @a
    @c(alternate = {"AnsweredQuestion"}, value = "answeredQuestion")

    /* renamed from: d  reason: collision with root package name */
    public AccessPackageQuestion f30740d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30738b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
