package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BlobContainerEvidence extends AlertEvidence {
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: j  reason: collision with root package name */
    public String f39436j;
    @a
    @c(alternate = {"StorageResource"}, value = "storageResource")

    /* renamed from: k  reason: collision with root package name */
    public AzureResourceEvidence f39437k;
    @a
    @c(alternate = {"Url"}, value = "url")

    /* renamed from: l  reason: collision with root package name */
    public String f39438l;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
