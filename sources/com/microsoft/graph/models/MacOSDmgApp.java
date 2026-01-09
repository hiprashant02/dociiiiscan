package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MacOSDmgApp extends MobileLobApp {
    @a
    @c(alternate = {"PrimaryBundleVersion"}, value = "primaryBundleVersion")
    public String A;
    @a
    @c(alternate = {"IgnoreVersionDetection"}, value = "ignoreVersionDetection")

    /* renamed from: w  reason: collision with root package name */
    public Boolean f34584w;
    @a
    @c(alternate = {"IncludedApps"}, value = "includedApps")

    /* renamed from: x  reason: collision with root package name */
    public java.util.List<MacOSIncludedApp> f34585x;
    @a
    @c(alternate = {"MinimumSupportedOperatingSystem"}, value = "minimumSupportedOperatingSystem")

    /* renamed from: y  reason: collision with root package name */
    public MacOSMinimumOperatingSystem f34586y;
    @a
    @c(alternate = {"PrimaryBundleId"}, value = "primaryBundleId")

    /* renamed from: z  reason: collision with root package name */
    public String f34587z;

    @Override // com.microsoft.graph.models.MobileLobApp, com.microsoft.graph.models.MobileApp, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
