package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SecurityGroupEvidence extends AlertEvidence {
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: j  reason: collision with root package name */
    public String f39921j;
    @a
    @c(alternate = {"SecurityGroupId"}, value = "securityGroupId")

    /* renamed from: k  reason: collision with root package name */
    public String f39922k;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
