package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceEnrollmentPlatformRestriction implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33047a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33048b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"OsMaximumVersion"}, value = "osMaximumVersion")

    /* renamed from: c  reason: collision with root package name */
    public String f33049c;
    @a
    @c(alternate = {"OsMinimumVersion"}, value = "osMinimumVersion")

    /* renamed from: d  reason: collision with root package name */
    public String f33050d;
    @a
    @c(alternate = {"PersonalDeviceEnrollmentBlocked"}, value = "personalDeviceEnrollmentBlocked")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f33051e;
    @a
    @c(alternate = {"PlatformBlocked"}, value = "platformBlocked")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f33052f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33048b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
