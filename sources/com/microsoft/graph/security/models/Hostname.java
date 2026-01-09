package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Hostname extends Host {
    @a
    @c(alternate = {"Registrant"}, value = "registrant")

    /* renamed from: s  reason: collision with root package name */
    public String f39706s;
    @a
    @c(alternate = {"Registrar"}, value = "registrar")

    /* renamed from: t  reason: collision with root package name */
    public String f39707t;

    @Override // com.microsoft.graph.security.models.Host, com.microsoft.graph.security.models.Artifact, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
