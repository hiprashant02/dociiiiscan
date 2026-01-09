package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AuditActor implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31596a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31597b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ApplicationDisplayName"}, value = "applicationDisplayName")

    /* renamed from: c  reason: collision with root package name */
    public String f31598c;
    @a
    @c(alternate = {"ApplicationId"}, value = "applicationId")

    /* renamed from: d  reason: collision with root package name */
    public String f31599d;
    @a
    @c(alternate = {"AuditActorType"}, value = "auditActorType")

    /* renamed from: e  reason: collision with root package name */
    public String f31600e;
    @a
    @c(alternate = {"IpAddress"}, value = "ipAddress")

    /* renamed from: f  reason: collision with root package name */
    public String f31601f;
    @a
    @c(alternate = {"ServicePrincipalName"}, value = "servicePrincipalName")

    /* renamed from: g  reason: collision with root package name */
    public String f31602g;
    @a
    @c(alternate = {"UserId"}, value = "userId")

    /* renamed from: h  reason: collision with root package name */
    public String f31603h;
    @a
    @c(alternate = {"UserPermissions"}, value = "userPermissions")

    /* renamed from: i  reason: collision with root package name */
    public java.util.List<String> f31604i;
    @a
    @c(alternate = {"UserPrincipalName"}, value = "userPrincipalName")

    /* renamed from: j  reason: collision with root package name */
    public String f31605j;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31597b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
