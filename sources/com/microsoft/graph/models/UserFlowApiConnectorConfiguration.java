package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserFlowApiConnectorConfiguration implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38401a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38402b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"PostAttributeCollection"}, value = "postAttributeCollection")

    /* renamed from: c  reason: collision with root package name */
    public IdentityApiConnector f38403c;
    @a
    @c(alternate = {"PostFederationSignup"}, value = "postFederationSignup")

    /* renamed from: d  reason: collision with root package name */
    public IdentityApiConnector f38404d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38402b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
