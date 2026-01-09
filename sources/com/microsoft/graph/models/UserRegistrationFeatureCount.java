package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserRegistrationFeatureCount implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38436a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38437b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Feature"}, value = "feature")

    /* renamed from: c  reason: collision with root package name */
    public AuthenticationMethodFeature f38438c;
    @a
    @c(alternate = {"UserCount"}, value = "userCount")

    /* renamed from: d  reason: collision with root package name */
    public Long f38439d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38437b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
