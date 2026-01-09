package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BitlockerRecoveryKey extends Entity {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f31765d;
    @a
    @c(alternate = {"DeviceId"}, value = "deviceId")

    /* renamed from: e  reason: collision with root package name */
    public String f31766e;
    @a
    @c(alternate = {"Key"}, value = b9.h.W)

    /* renamed from: f  reason: collision with root package name */
    public String f31767f;
    @a
    @c(alternate = {"VolumeType"}, value = "volumeType")

    /* renamed from: g  reason: collision with root package name */
    public VolumeType f31768g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
