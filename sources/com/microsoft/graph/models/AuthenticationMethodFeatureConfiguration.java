package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AuthenticationMethodFeatureConfiguration implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31650a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31651b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ExcludeTarget"}, value = "excludeTarget")

    /* renamed from: c  reason: collision with root package name */
    public FeatureTarget f31652c;
    @a
    @c(alternate = {"IncludeTarget"}, value = "includeTarget")

    /* renamed from: d  reason: collision with root package name */
    public FeatureTarget f31653d;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: e  reason: collision with root package name */
    public AdvancedConfigState f31654e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31651b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
