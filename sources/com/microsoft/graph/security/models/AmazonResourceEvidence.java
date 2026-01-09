package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AmazonResourceEvidence extends AlertEvidence {
    @a
    @c(alternate = {"AmazonAccountId"}, value = "amazonAccountId")

    /* renamed from: j  reason: collision with root package name */
    public String f39397j;
    @a
    @c(alternate = {"AmazonResourceId"}, value = "amazonResourceId")

    /* renamed from: k  reason: collision with root package name */
    public String f39398k;
    @a
    @c(alternate = {"ResourceName"}, value = "resourceName")

    /* renamed from: l  reason: collision with root package name */
    public String f39399l;
    @a
    @c(alternate = {"ResourceType"}, value = "resourceType")

    /* renamed from: m  reason: collision with root package name */
    public String f39400m;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
