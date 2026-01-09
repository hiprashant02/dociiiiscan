package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceInstallState extends Entity {
    @a
    @c(alternate = {"DeviceId"}, value = "deviceId")

    /* renamed from: d  reason: collision with root package name */
    public String f33113d;
    @a
    @c(alternate = {"DeviceName"}, value = "deviceName")

    /* renamed from: e  reason: collision with root package name */
    public String f33114e;
    @a
    @c(alternate = {"ErrorCode"}, value = "errorCode")

    /* renamed from: f  reason: collision with root package name */
    public String f33115f;
    @a
    @c(alternate = {"InstallState"}, value = "installState")

    /* renamed from: g  reason: collision with root package name */
    public InstallState f33116g;
    @a
    @c(alternate = {"LastSyncDateTime"}, value = "lastSyncDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f33117h;
    @a
    @c(alternate = {"OsDescription"}, value = "osDescription")

    /* renamed from: i  reason: collision with root package name */
    public String f33118i;
    @a
    @c(alternate = {"OsVersion"}, value = "osVersion")

    /* renamed from: j  reason: collision with root package name */
    public String f33119j;
    @a
    @c(alternate = {"UserName"}, value = "userName")

    /* renamed from: k  reason: collision with root package name */
    public String f33120k;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
