package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ManagedAndroidStoreApp extends ManagedApp {
    @a
    @c(alternate = {"AppStoreUrl"}, value = "appStoreUrl")

    /* renamed from: u  reason: collision with root package name */
    public String f34694u;
    @a
    @c(alternate = {"MinimumSupportedOperatingSystem"}, value = "minimumSupportedOperatingSystem")

    /* renamed from: v  reason: collision with root package name */
    public AndroidMinimumOperatingSystem f34695v;
    @a
    @c(alternate = {"PackageId"}, value = "packageId")

    /* renamed from: w  reason: collision with root package name */
    public String f34696w;

    @Override // com.microsoft.graph.models.ManagedApp, com.microsoft.graph.models.MobileApp, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
