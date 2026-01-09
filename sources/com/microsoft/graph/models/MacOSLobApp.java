package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MacOSLobApp extends MobileLobApp {
    @a
    @c(alternate = {"InstallAsManaged"}, value = "installAsManaged")
    public Boolean A;
    @a
    @c(alternate = {"Md5Hash"}, value = "md5Hash")
    public java.util.List<String> B;
    @a
    @c(alternate = {"Md5HashChunkSize"}, value = "md5HashChunkSize")
    public Integer C;
    @a
    @c(alternate = {"MinimumSupportedOperatingSystem"}, value = "minimumSupportedOperatingSystem")
    public MacOSMinimumOperatingSystem D;
    @a
    @c(alternate = {"VersionNumber"}, value = "versionNumber")
    public String E;
    @a
    @c(alternate = {"BuildNumber"}, value = "buildNumber")

    /* renamed from: w  reason: collision with root package name */
    public String f34604w;
    @a
    @c(alternate = {"BundleId"}, value = "bundleId")

    /* renamed from: x  reason: collision with root package name */
    public String f34605x;
    @a
    @c(alternate = {"ChildApps"}, value = "childApps")

    /* renamed from: y  reason: collision with root package name */
    public java.util.List<MacOSLobChildApp> f34606y;
    @a
    @c(alternate = {"IgnoreVersionDetection"}, value = "ignoreVersionDetection")

    /* renamed from: z  reason: collision with root package name */
    public Boolean f34607z;

    @Override // com.microsoft.graph.models.MobileLobApp, com.microsoft.graph.models.MobileApp, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
