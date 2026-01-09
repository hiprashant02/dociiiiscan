package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.SynchronizationJobCollectionPage;
import com.microsoft.graph.requests.SynchronizationTemplateCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Synchronization extends Entity {
    @a
    @c(alternate = {"Secrets"}, value = "secrets")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<SynchronizationSecretKeyStringValuePair> f37383d;
    @a
    @c(alternate = {"Jobs"}, value = "jobs")

    /* renamed from: e  reason: collision with root package name */
    public SynchronizationJobCollectionPage f37384e;
    @a
    @c(alternate = {"Templates"}, value = "templates")

    /* renamed from: f  reason: collision with root package name */
    public SynchronizationTemplateCollectionPage f37385f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("jobs")) {
            this.f37384e = (SynchronizationJobCollectionPage) g0Var.b(kVar.s("jobs"), SynchronizationJobCollectionPage.class);
        }
        if (kVar.v("templates")) {
            this.f37385f = (SynchronizationTemplateCollectionPage) g0Var.b(kVar.s("templates"), SynchronizationTemplateCollectionPage.class);
        }
    }
}
