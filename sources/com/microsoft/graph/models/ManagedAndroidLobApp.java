package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ManagedAndroidLobApp extends ManagedMobileLobApp {
    @a
    @c(alternate = {"VersionCode"}, value = "versionCode")
    public String A;
    @a
    @c(alternate = {"VersionName"}, value = "versionName")
    public String B;
    @a
    @c(alternate = {"MinimumSupportedOperatingSystem"}, value = "minimumSupportedOperatingSystem")

    /* renamed from: y  reason: collision with root package name */
    public AndroidMinimumOperatingSystem f34692y;
    @a
    @c(alternate = {"PackageId"}, value = "packageId")

    /* renamed from: z  reason: collision with root package name */
    public String f34693z;

    @Override // com.microsoft.graph.models.ManagedMobileLobApp, com.microsoft.graph.models.ManagedApp, com.microsoft.graph.models.MobileApp, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
