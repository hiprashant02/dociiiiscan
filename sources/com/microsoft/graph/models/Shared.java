package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Shared implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36987a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36988b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Owner"}, value = "owner")

    /* renamed from: c  reason: collision with root package name */
    public IdentitySet f36989c;
    @a
    @c(alternate = {"Scope"}, value = "scope")

    /* renamed from: d  reason: collision with root package name */
    public String f36990d;
    @a
    @c(alternate = {"SharedBy"}, value = "sharedBy")

    /* renamed from: e  reason: collision with root package name */
    public IdentitySet f36991e;
    @a
    @c(alternate = {"SharedDateTime"}, value = "sharedDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f36992f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36988b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
