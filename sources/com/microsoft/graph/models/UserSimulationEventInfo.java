package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserSimulationEventInfo implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38488a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38489b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Browser"}, value = "browser")

    /* renamed from: c  reason: collision with root package name */
    public String f38490c;
    @a
    @c(alternate = {"EventDateTime"}, value = "eventDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f38491d;
    @a
    @c(alternate = {"EventName"}, value = b9.h.f23627j0)

    /* renamed from: e  reason: collision with root package name */
    public String f38492e;
    @a
    @c(alternate = {"IpAddress"}, value = "ipAddress")

    /* renamed from: f  reason: collision with root package name */
    public String f38493f;
    @a
    @c(alternate = {"OsPlatformDeviceDetails"}, value = "osPlatformDeviceDetails")

    /* renamed from: g  reason: collision with root package name */
    public String f38494g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38489b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
