package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.ironsource.sdk.controller.f;
import com.microsoft.graph.serializer.g0;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ContainerEvidence extends AlertEvidence {
    @a
    @c(alternate = {"Args"}, value = "args")

    /* renamed from: j  reason: collision with root package name */
    public List<String> f39463j;
    @a
    @c(alternate = {"Command"}, value = f.b.f27264g)

    /* renamed from: k  reason: collision with root package name */
    public List<String> f39464k;
    @a
    @c(alternate = {"ContainerId"}, value = "containerId")

    /* renamed from: l  reason: collision with root package name */
    public String f39465l;
    @a
    @c(alternate = {"Image"}, value = "image")

    /* renamed from: m  reason: collision with root package name */
    public ContainerImageEvidence f39466m;
    @a
    @c(alternate = {"IsPrivileged"}, value = "isPrivileged")

    /* renamed from: n  reason: collision with root package name */
    public Boolean f39467n;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: o  reason: collision with root package name */
    public String f39468o;
    @a
    @c(alternate = {"Pod"}, value = "pod")

    /* renamed from: p  reason: collision with root package name */
    public KubernetesPodEvidence f39469p;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
