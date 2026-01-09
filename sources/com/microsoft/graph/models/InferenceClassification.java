package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.InferenceClassificationOverrideCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class InferenceClassification extends Entity {
    @a
    @c(alternate = {"Overrides"}, value = "overrides")

    /* renamed from: d  reason: collision with root package name */
    public InferenceClassificationOverrideCollectionPage f34055d;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("overrides")) {
            this.f34055d = (InferenceClassificationOverrideCollectionPage) g0Var.b(kVar.s("overrides"), InferenceClassificationOverrideCollectionPage.class);
        }
    }
}
