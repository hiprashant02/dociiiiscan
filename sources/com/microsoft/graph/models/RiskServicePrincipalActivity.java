package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RiskServicePrincipalActivity implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36529a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36530b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Detail"}, value = "detail")

    /* renamed from: c  reason: collision with root package name */
    public RiskDetail f36531c;
    @a
    @c(alternate = {"RiskEventTypes"}, value = "riskEventTypes")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<String> f36532d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36530b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
