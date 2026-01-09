package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AuthenticationMethodsRegistrationCampaign implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31667a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31668b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ExcludeTargets"}, value = "excludeTargets")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<ExcludeTarget> f31669c;
    @a
    @c(alternate = {"IncludeTargets"}, value = "includeTargets")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<AuthenticationMethodsRegistrationCampaignIncludeTarget> f31670d;
    @a
    @c(alternate = {"SnoozeDurationInDays"}, value = "snoozeDurationInDays")

    /* renamed from: e  reason: collision with root package name */
    public Integer f31671e;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: f  reason: collision with root package name */
    public AdvancedConfigState f31672f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31668b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
