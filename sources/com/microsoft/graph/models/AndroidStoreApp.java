package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AndroidStoreApp extends MobileApp {
    @a
    @c(alternate = {"AppStoreUrl"}, value = "appStoreUrl")

    /* renamed from: s  reason: collision with root package name */
    public String f31246s;
    @a
    @c(alternate = {"MinimumSupportedOperatingSystem"}, value = "minimumSupportedOperatingSystem")

    /* renamed from: t  reason: collision with root package name */
    public AndroidMinimumOperatingSystem f31247t;
    @a
    @c(alternate = {"PackageId"}, value = "packageId")

    /* renamed from: u  reason: collision with root package name */
    public String f31248u;

    @Override // com.microsoft.graph.models.MobileApp, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
