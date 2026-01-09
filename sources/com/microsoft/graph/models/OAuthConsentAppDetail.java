package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class OAuthConsentAppDetail implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35199a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35200b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AppScope"}, value = "appScope")

    /* renamed from: c  reason: collision with root package name */
    public OAuthAppScope f35201c;
    @a
    @c(alternate = {"DisplayLogo"}, value = "displayLogo")

    /* renamed from: d  reason: collision with root package name */
    public String f35202d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f35203e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35200b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
