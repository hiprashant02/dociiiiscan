package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class KubernetesControllerEvidence extends AlertEvidence {
    @a
    @c(alternate = {"Labels"}, value = "labels")

    /* renamed from: j  reason: collision with root package name */
    public Dictionary f39781j;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: k  reason: collision with root package name */
    public String f39782k;
    @a
    @c(alternate = {"Namespace"}, value = "namespace")

    /* renamed from: l  reason: collision with root package name */
    public KubernetesNamespaceEvidence f39783l;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: m  reason: collision with root package name */
    public String f39784m;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
