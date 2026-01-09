package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CertificateBasedAuthConfiguration extends Entity {
    @a
    @c(alternate = {"CertificateAuthorities"}, value = "certificateAuthorities")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<CertificateAuthority> f32087d;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
