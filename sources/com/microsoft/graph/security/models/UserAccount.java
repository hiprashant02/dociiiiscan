package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserAccount implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f40002a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f40003b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AccountName"}, value = "accountName")

    /* renamed from: c  reason: collision with root package name */
    public String f40004c;
    @a
    @c(alternate = {"AzureAdUserId"}, value = "azureAdUserId")

    /* renamed from: d  reason: collision with root package name */
    public String f40005d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f40006e;
    @a
    @c(alternate = {"DomainName"}, value = "domainName")

    /* renamed from: f  reason: collision with root package name */
    public String f40007f;
    @a
    @c(alternate = {"UserPrincipalName"}, value = "userPrincipalName")

    /* renamed from: g  reason: collision with root package name */
    public String f40008g;
    @a
    @c(alternate = {"UserSid"}, value = "userSid")

    /* renamed from: h  reason: collision with root package name */
    public String f40009h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f40003b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
