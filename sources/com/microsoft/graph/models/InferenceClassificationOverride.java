package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class InferenceClassificationOverride extends Entity {
    @a
    @c(alternate = {"ClassifyAs"}, value = "classifyAs")

    /* renamed from: d  reason: collision with root package name */
    public InferenceClassificationType f34056d;
    @a
    @c(alternate = {"SenderEmailAddress"}, value = "senderEmailAddress")

    /* renamed from: e  reason: collision with root package name */
    public EmailAddress f34057e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
