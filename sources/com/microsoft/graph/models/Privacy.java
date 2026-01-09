package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.SubjectRightsRequestCollectionPage;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Privacy implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36090a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36091b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"SubjectRightsRequests"}, value = "subjectRightsRequests")
    @Deprecated

    /* renamed from: c  reason: collision with root package name */
    public SubjectRightsRequestCollectionPage f36092c;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36091b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("subjectRightsRequests")) {
            this.f36092c = (SubjectRightsRequestCollectionPage) g0Var.b(kVar.s("subjectRightsRequests"), SubjectRightsRequestCollectionPage.class);
        }
    }
}
