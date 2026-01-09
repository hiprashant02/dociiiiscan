package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserTrainingContentEventInfo implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38497a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38498b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Browser"}, value = "browser")

    /* renamed from: c  reason: collision with root package name */
    public String f38499c;
    @a
    @c(alternate = {"ContentDateTime"}, value = "contentDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f38500d;
    @a
    @c(alternate = {"IpAddress"}, value = "ipAddress")

    /* renamed from: e  reason: collision with root package name */
    public String f38501e;
    @a
    @c(alternate = {"OsPlatformDeviceDetails"}, value = "osPlatformDeviceDetails")

    /* renamed from: f  reason: collision with root package name */
    public String f38502f;
    @a
    @c(alternate = {"PotentialScoreImpact"}, value = "potentialScoreImpact")

    /* renamed from: g  reason: collision with root package name */
    public Double f38503g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38498b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
