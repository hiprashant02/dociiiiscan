package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class KubernetesSecretEvidence extends AlertEvidence {
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: j  reason: collision with root package name */
    public String f39797j;
    @a
    @c(alternate = {"Namespace"}, value = "namespace")

    /* renamed from: k  reason: collision with root package name */
    public KubernetesNamespaceEvidence f39798k;
    @a
    @c(alternate = {"SecretType"}, value = "secretType")

    /* renamed from: l  reason: collision with root package name */
    public String f39799l;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
