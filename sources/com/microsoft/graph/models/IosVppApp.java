package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IosVppApp extends MobileApp {
    @a
    @c(alternate = {"VppTokenAppleId"}, value = "vppTokenAppleId")
    public String A;
    @a
    @c(alternate = {"VppTokenOrganizationName"}, value = "vppTokenOrganizationName")
    public String B;
    @a
    @c(alternate = {"ApplicableDeviceType"}, value = "applicableDeviceType")

    /* renamed from: s  reason: collision with root package name */
    public IosDeviceType f34300s;
    @a
    @c(alternate = {"AppStoreUrl"}, value = "appStoreUrl")

    /* renamed from: t  reason: collision with root package name */
    public String f34301t;
    @a
    @c(alternate = {"BundleId"}, value = "bundleId")

    /* renamed from: u  reason: collision with root package name */
    public String f34302u;
    @a
    @c(alternate = {"LicensingType"}, value = "licensingType")

    /* renamed from: v  reason: collision with root package name */
    public VppLicensingType f34303v;
    @a
    @c(alternate = {"ReleaseDateTime"}, value = "releaseDateTime")

    /* renamed from: w  reason: collision with root package name */
    public OffsetDateTime f34304w;
    @a
    @c(alternate = {"TotalLicenseCount"}, value = "totalLicenseCount")

    /* renamed from: x  reason: collision with root package name */
    public Integer f34305x;
    @a
    @c(alternate = {"UsedLicenseCount"}, value = "usedLicenseCount")

    /* renamed from: y  reason: collision with root package name */
    public Integer f34306y;
    @a
    @c(alternate = {"VppTokenAccountType"}, value = "vppTokenAccountType")

    /* renamed from: z  reason: collision with root package name */
    public VppTokenAccountType f34307z;

    @Override // com.microsoft.graph.models.MobileApp, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
