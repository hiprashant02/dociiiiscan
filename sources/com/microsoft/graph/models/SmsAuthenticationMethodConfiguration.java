package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.SmsAuthenticationMethodTargetCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SmsAuthenticationMethodConfiguration extends AuthenticationMethodConfiguration {
    @a
    @c(alternate = {"IncludeTargets"}, value = "includeTargets")

    /* renamed from: f  reason: collision with root package name */
    public SmsAuthenticationMethodTargetCollectionPage f37235f;

    @Override // com.microsoft.graph.models.AuthenticationMethodConfiguration, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("includeTargets")) {
            this.f37235f = (SmsAuthenticationMethodTargetCollectionPage) g0Var.b(kVar.s("includeTargets"), SmsAuthenticationMethodTargetCollectionPage.class);
        }
    }
}
