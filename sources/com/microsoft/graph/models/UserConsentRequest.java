package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserConsentRequest extends Request {
    @a
    @c(alternate = {"Reason"}, value = "reason")

    /* renamed from: j  reason: collision with root package name */
    public String f38165j;
    @a
    @c(alternate = {"Approval"}, value = "approval")

    /* renamed from: k  reason: collision with root package name */
    public Approval f38166k;

    @Override // com.microsoft.graph.models.Request, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
