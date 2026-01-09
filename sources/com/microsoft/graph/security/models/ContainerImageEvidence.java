package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ContainerImageEvidence extends AlertEvidence {
    @a
    @c(alternate = {"DigestImage"}, value = "digestImage")

    /* renamed from: j  reason: collision with root package name */
    public ContainerImageEvidence f39470j;
    @a
    @c(alternate = {"ImageId"}, value = "imageId")

    /* renamed from: k  reason: collision with root package name */
    public String f39471k;
    @a
    @c(alternate = {"Registry"}, value = "registry")

    /* renamed from: l  reason: collision with root package name */
    public ContainerRegistryEvidence f39472l;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
