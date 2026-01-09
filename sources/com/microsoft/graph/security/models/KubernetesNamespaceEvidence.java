package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class KubernetesNamespaceEvidence extends AlertEvidence {
    @a
    @c(alternate = {"Cluster"}, value = "cluster")

    /* renamed from: j  reason: collision with root package name */
    public KubernetesClusterEvidence f39785j;
    @a
    @c(alternate = {"Labels"}, value = "labels")

    /* renamed from: k  reason: collision with root package name */
    public Dictionary f39786k;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: l  reason: collision with root package name */
    public String f39787l;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
