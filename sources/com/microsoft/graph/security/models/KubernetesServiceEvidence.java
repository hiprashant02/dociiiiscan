package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class KubernetesServiceEvidence extends AlertEvidence {
    @a
    @c(alternate = {"ClusterIP"}, value = "clusterIP")

    /* renamed from: j  reason: collision with root package name */
    public IpEvidence f39802j;
    @a
    @c(alternate = {"ExternalIPs"}, value = "externalIPs")

    /* renamed from: k  reason: collision with root package name */
    public List<IpEvidence> f39803k;
    @a
    @c(alternate = {"Labels"}, value = "labels")

    /* renamed from: l  reason: collision with root package name */
    public Dictionary f39804l;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: m  reason: collision with root package name */
    public String f39805m;
    @a
    @c(alternate = {"Namespace"}, value = "namespace")

    /* renamed from: n  reason: collision with root package name */
    public KubernetesNamespaceEvidence f39806n;
    @a
    @c(alternate = {"Selector"}, value = "selector")

    /* renamed from: o  reason: collision with root package name */
    public Dictionary f39807o;
    @a
    @c(alternate = {"ServicePorts"}, value = "servicePorts")

    /* renamed from: p  reason: collision with root package name */
    public List<KubernetesServicePort> f39808p;
    @a
    @c(alternate = {"ServiceType"}, value = "serviceType")

    /* renamed from: q  reason: collision with root package name */
    public KubernetesServiceType f39809q;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
