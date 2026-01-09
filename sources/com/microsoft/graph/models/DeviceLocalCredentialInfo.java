package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceLocalCredentialInfo extends Entity {
    @a
    @c(alternate = {"Credentials"}, value = "credentials")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<DeviceLocalCredential> f33125d;
    @a
    @c(alternate = {"DeviceName"}, value = "deviceName")

    /* renamed from: e  reason: collision with root package name */
    public String f33126e;
    @a
    @c(alternate = {"LastBackupDateTime"}, value = "lastBackupDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f33127f;
    @a
    @c(alternate = {"RefreshDateTime"}, value = "refreshDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f33128g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
