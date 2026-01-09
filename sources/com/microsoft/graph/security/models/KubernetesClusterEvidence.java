package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.ironsource.ge;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class KubernetesClusterEvidence extends AlertEvidence {
    @a
    @c(alternate = {"CloudResource"}, value = "cloudResource")

    /* renamed from: j  reason: collision with root package name */
    public AlertEvidence f39776j;
    @a
    @c(alternate = {"Distribution"}, value = "distribution")

    /* renamed from: k  reason: collision with root package name */
    public String f39777k;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: l  reason: collision with root package name */
    public String f39778l;
    @a
    @c(alternate = {"Platform"}, value = ge.G)

    /* renamed from: m  reason: collision with root package name */
    public KubernetesPlatform f39779m;
    @a
    @c(alternate = {"Version"}, value = "version")

    /* renamed from: n  reason: collision with root package name */
    public String f39780n;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
