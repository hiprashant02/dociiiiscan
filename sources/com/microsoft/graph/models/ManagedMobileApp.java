package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ManagedMobileApp extends Entity {
    @a
    @c(alternate = {"MobileAppIdentifier"}, value = "mobileAppIdentifier")

    /* renamed from: d  reason: collision with root package name */
    public MobileAppIdentifier f34856d;
    @a
    @c(alternate = {"Version"}, value = "version")

    /* renamed from: e  reason: collision with root package name */
    public String f34857e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
