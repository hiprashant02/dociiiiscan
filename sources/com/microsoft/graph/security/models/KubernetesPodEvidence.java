package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class KubernetesPodEvidence extends AlertEvidence {
    @a
    @c(alternate = {"Containers"}, value = "containers")

    /* renamed from: j  reason: collision with root package name */
    public List<ContainerEvidence> f39788j;
    @a
    @c(alternate = {"Controller"}, value = "controller")

    /* renamed from: k  reason: collision with root package name */
    public KubernetesControllerEvidence f39789k;
    @a
    @c(alternate = {"EphemeralContainers"}, value = "ephemeralContainers")

    /* renamed from: l  reason: collision with root package name */
    public List<ContainerEvidence> f39790l;
    @a
    @c(alternate = {"InitContainers"}, value = "initContainers")

    /* renamed from: m  reason: collision with root package name */
    public List<ContainerEvidence> f39791m;
    @a
    @c(alternate = {"Labels"}, value = "labels")

    /* renamed from: n  reason: collision with root package name */
    public Dictionary f39792n;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: o  reason: collision with root package name */
    public String f39793o;
    @a
    @c(alternate = {"Namespace"}, value = "namespace")

    /* renamed from: p  reason: collision with root package name */
    public KubernetesNamespaceEvidence f39794p;
    @a
    @c(alternate = {"PodIp"}, value = "podIp")

    /* renamed from: q  reason: collision with root package name */
    public IpEvidence f39795q;
    @a
    @c(alternate = {"ServiceAccount"}, value = "serviceAccount")

    /* renamed from: r  reason: collision with root package name */
    public KubernetesServiceAccountEvidence f39796r;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
