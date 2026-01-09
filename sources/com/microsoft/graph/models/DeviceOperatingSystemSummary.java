package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceOperatingSystemSummary implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33215a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33216b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AndroidCorporateWorkProfileCount"}, value = "androidCorporateWorkProfileCount")

    /* renamed from: c  reason: collision with root package name */
    public Integer f33217c;
    @a
    @c(alternate = {"AndroidCount"}, value = "androidCount")

    /* renamed from: d  reason: collision with root package name */
    public Integer f33218d;
    @a
    @c(alternate = {"AndroidDedicatedCount"}, value = "androidDedicatedCount")

    /* renamed from: e  reason: collision with root package name */
    public Integer f33219e;
    @a
    @c(alternate = {"AndroidDeviceAdminCount"}, value = "androidDeviceAdminCount")

    /* renamed from: f  reason: collision with root package name */
    public Integer f33220f;
    @a
    @c(alternate = {"AndroidFullyManagedCount"}, value = "androidFullyManagedCount")

    /* renamed from: g  reason: collision with root package name */
    public Integer f33221g;
    @a
    @c(alternate = {"AndroidWorkProfileCount"}, value = "androidWorkProfileCount")

    /* renamed from: h  reason: collision with root package name */
    public Integer f33222h;
    @a
    @c(alternate = {"ConfigMgrDeviceCount"}, value = "configMgrDeviceCount")

    /* renamed from: i  reason: collision with root package name */
    public Integer f33223i;
    @a
    @c(alternate = {"IosCount"}, value = "iosCount")

    /* renamed from: j  reason: collision with root package name */
    public Integer f33224j;
    @a
    @c(alternate = {"MacOSCount"}, value = "macOSCount")

    /* renamed from: k  reason: collision with root package name */
    public Integer f33225k;
    @a
    @c(alternate = {"UnknownCount"}, value = "unknownCount")

    /* renamed from: l  reason: collision with root package name */
    public Integer f33226l;
    @a
    @c(alternate = {"WindowsCount"}, value = "windowsCount")

    /* renamed from: m  reason: collision with root package name */
    public Integer f33227m;
    @a
    @c(alternate = {"WindowsMobileCount"}, value = "windowsMobileCount")

    /* renamed from: n  reason: collision with root package name */
    public Integer f33228n;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33216b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
