package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IosLobApp extends MobileLobApp {
    @a
    @c(alternate = {"MinimumSupportedOperatingSystem"}, value = "minimumSupportedOperatingSystem")
    public IosMinimumOperatingSystem A;
    @a
    @c(alternate = {"VersionNumber"}, value = "versionNumber")
    public String B;
    @a
    @c(alternate = {"ApplicableDeviceType"}, value = "applicableDeviceType")

    /* renamed from: w  reason: collision with root package name */
    public IosDeviceType f34241w;
    @a
    @c(alternate = {"BuildNumber"}, value = "buildNumber")

    /* renamed from: x  reason: collision with root package name */
    public String f34242x;
    @a
    @c(alternate = {"BundleId"}, value = "bundleId")

    /* renamed from: y  reason: collision with root package name */
    public String f34243y;
    @a
    @c(alternate = {"ExpirationDateTime"}, value = "expirationDateTime")

    /* renamed from: z  reason: collision with root package name */
    public OffsetDateTime f34244z;

    @Override // com.microsoft.graph.models.MobileLobApp, com.microsoft.graph.models.MobileApp, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
