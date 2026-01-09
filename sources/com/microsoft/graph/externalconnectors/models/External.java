package com.microsoft.graph.externalconnectors.models;

import com.google.gson.k;
import com.microsoft.graph.externalconnectors.requests.ExternalConnectionCollectionPage;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class External implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30488a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30489b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Connections"}, value = "connections")

    /* renamed from: c  reason: collision with root package name */
    public ExternalConnectionCollectionPage f30490c;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30489b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("connections")) {
            this.f30490c = (ExternalConnectionCollectionPage) g0Var.b(kVar.s("connections"), ExternalConnectionCollectionPage.class);
        }
    }
}
