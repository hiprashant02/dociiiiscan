package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.UserConsentRequestCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AppConsentRequest extends Entity {
    @a
    @c(alternate = {"AppDisplayName"}, value = "appDisplayName")

    /* renamed from: d  reason: collision with root package name */
    public String f31290d;
    @a
    @c(alternate = {"AppId"}, value = "appId")

    /* renamed from: e  reason: collision with root package name */
    public String f31291e;
    @a
    @c(alternate = {"PendingScopes"}, value = "pendingScopes")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<AppConsentRequestScope> f31292f;
    @a
    @c(alternate = {"UserConsentRequests"}, value = "userConsentRequests")

    /* renamed from: g  reason: collision with root package name */
    public UserConsentRequestCollectionPage f31293g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("userConsentRequests")) {
            this.f31293g = (UserConsentRequestCollectionPage) g0Var.b(kVar.s("userConsentRequests"), UserConsentRequestCollectionPage.class);
        }
    }
}
