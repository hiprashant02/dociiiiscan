package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ManagedIOSLobApp extends ManagedMobileLobApp {
    @a
    @c(alternate = {"BundleId"}, value = "bundleId")
    public String A;
    @a
    @c(alternate = {"ExpirationDateTime"}, value = "expirationDateTime")
    public OffsetDateTime B;
    @a
    @c(alternate = {"MinimumSupportedOperatingSystem"}, value = "minimumSupportedOperatingSystem")
    public IosMinimumOperatingSystem C;
    @a
    @c(alternate = {"VersionNumber"}, value = "versionNumber")
    public String D;
    @a
    @c(alternate = {"ApplicableDeviceType"}, value = "applicableDeviceType")

    /* renamed from: y  reason: collision with root package name */
    public IosDeviceType f34850y;
    @a
    @c(alternate = {"BuildNumber"}, value = "buildNumber")

    /* renamed from: z  reason: collision with root package name */
    public String f34851z;

    @Override // com.microsoft.graph.models.ManagedMobileLobApp, com.microsoft.graph.models.ManagedApp, com.microsoft.graph.models.MobileApp, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
