package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.security.requests.RetentionEventCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TriggersRoot extends Entity {
    @a
    @c(alternate = {"RetentionEvents"}, value = "retentionEvents")

    /* renamed from: d  reason: collision with root package name */
    public RetentionEventCollectionPage f39996d;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("retentionEvents")) {
            this.f39996d = (RetentionEventCollectionPage) g0Var.b(kVar.s("retentionEvents"), RetentionEventCollectionPage.class);
        }
    }
}
