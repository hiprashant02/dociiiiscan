package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceConfigurationDeviceOverview extends Entity {
    @a
    @c(alternate = {"ConfigurationVersion"}, value = "configurationVersion")

    /* renamed from: d  reason: collision with root package name */
    public Integer f32977d;
    @a
    @c(alternate = {"ErrorCount"}, value = "errorCount")

    /* renamed from: e  reason: collision with root package name */
    public Integer f32978e;
    @a
    @c(alternate = {"FailedCount"}, value = "failedCount")

    /* renamed from: f  reason: collision with root package name */
    public Integer f32979f;
    @a
    @c(alternate = {"LastUpdateDateTime"}, value = "lastUpdateDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f32980g;
    @a
    @c(alternate = {"NotApplicableCount"}, value = "notApplicableCount")

    /* renamed from: h  reason: collision with root package name */
    public Integer f32981h;
    @a
    @c(alternate = {"PendingCount"}, value = "pendingCount")

    /* renamed from: i  reason: collision with root package name */
    public Integer f32982i;
    @a
    @c(alternate = {"SuccessCount"}, value = "successCount")

    /* renamed from: j  reason: collision with root package name */
    public Integer f32983j;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
