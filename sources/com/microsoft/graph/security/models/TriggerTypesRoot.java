package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.security.requests.RetentionEventTypeCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TriggerTypesRoot extends Entity {
    @a
    @c(alternate = {"RetentionEventTypes"}, value = "retentionEventTypes")

    /* renamed from: d  reason: collision with root package name */
    public RetentionEventTypeCollectionPage f39995d;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("retentionEventTypes")) {
            this.f39995d = (RetentionEventTypeCollectionPage) g0Var.b(kVar.s("retentionEventTypes"), RetentionEventTypeCollectionPage.class);
        }
    }
}
