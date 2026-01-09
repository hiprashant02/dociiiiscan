package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SocialIdentitySource extends IdentitySource {
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: c  reason: collision with root package name */
    public String f37240c;
    @a
    @c(alternate = {"SocialIdentitySourceType"}, value = "socialIdentitySourceType")

    /* renamed from: d  reason: collision with root package name */
    public SocialIdentitySourceType f37241d;

    @Override // com.microsoft.graph.models.IdentitySource, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
