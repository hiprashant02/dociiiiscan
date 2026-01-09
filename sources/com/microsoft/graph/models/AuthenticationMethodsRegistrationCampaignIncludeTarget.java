package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AuthenticationMethodsRegistrationCampaignIncludeTarget implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31673a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31674b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Id"}, value = "id")

    /* renamed from: c  reason: collision with root package name */
    public String f31675c;
    @a
    @c(alternate = {"TargetedAuthenticationMethod"}, value = "targetedAuthenticationMethod")

    /* renamed from: d  reason: collision with root package name */
    public String f31676d;
    @a
    @c(alternate = {"TargetType"}, value = "targetType")

    /* renamed from: e  reason: collision with root package name */
    public AuthenticationMethodTargetType f31677e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31674b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
