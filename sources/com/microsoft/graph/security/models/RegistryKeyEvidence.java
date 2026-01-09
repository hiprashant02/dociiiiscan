package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RegistryKeyEvidence extends AlertEvidence {
    @a
    @c(alternate = {"RegistryHive"}, value = "registryHive")

    /* renamed from: j  reason: collision with root package name */
    public String f39874j;
    @a
    @c(alternate = {"RegistryKey"}, value = "registryKey")

    /* renamed from: k  reason: collision with root package name */
    public String f39875k;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
