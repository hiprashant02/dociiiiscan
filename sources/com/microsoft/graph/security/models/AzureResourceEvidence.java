package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AzureResourceEvidence extends AlertEvidence {
    @a
    @c(alternate = {"ResourceId"}, value = "resourceId")

    /* renamed from: j  reason: collision with root package name */
    public String f39433j;
    @a
    @c(alternate = {"ResourceName"}, value = "resourceName")

    /* renamed from: k  reason: collision with root package name */
    public String f39434k;
    @a
    @c(alternate = {"ResourceType"}, value = "resourceType")

    /* renamed from: l  reason: collision with root package name */
    public String f39435l;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
