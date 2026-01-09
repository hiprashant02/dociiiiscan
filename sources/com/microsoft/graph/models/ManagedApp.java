package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ManagedApp extends MobileApp {
    @a
    @c(alternate = {"AppAvailability"}, value = "appAvailability")

    /* renamed from: s  reason: collision with root package name */
    public ManagedAppAvailability f34697s;
    @a
    @c(alternate = {"Version"}, value = "version")

    /* renamed from: t  reason: collision with root package name */
    public String f34698t;

    @Override // com.microsoft.graph.models.MobileApp, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
