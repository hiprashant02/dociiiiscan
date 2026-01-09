package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.UserRegistrationDetailsCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AuthenticationMethodsRoot extends Entity {
    @a
    @c(alternate = {"UserRegistrationDetails"}, value = "userRegistrationDetails")

    /* renamed from: d  reason: collision with root package name */
    public UserRegistrationDetailsCollectionPage f31678d;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("userRegistrationDetails")) {
            this.f31678d = (UserRegistrationDetailsCollectionPage) g0Var.b(kVar.s("userRegistrationDetails"), UserRegistrationDetailsCollectionPage.class);
        }
    }
}
