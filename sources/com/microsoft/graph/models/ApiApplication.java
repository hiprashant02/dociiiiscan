package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ApiApplication implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31274a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31275b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AcceptMappedClaims"}, value = "acceptMappedClaims")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f31276c;
    @a
    @c(alternate = {"KnownClientApplications"}, value = "knownClientApplications")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<UUID> f31277d;
    @a
    @c(alternate = {"Oauth2PermissionScopes"}, value = "oauth2PermissionScopes")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<PermissionScope> f31278e;
    @a
    @c(alternate = {"PreAuthorizedApplications"}, value = "preAuthorizedApplications")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<PreAuthorizedApplication> f31279f;
    @a
    @c(alternate = {"RequestedAccessTokenVersion"}, value = "requestedAccessTokenVersion")

    /* renamed from: g  reason: collision with root package name */
    public Integer f31280g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31275b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
