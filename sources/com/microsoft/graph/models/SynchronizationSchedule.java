package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftAuthorizationResponse;
import java.time.OffsetDateTime;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SynchronizationSchedule implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37443a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37444b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Expiration"}, value = "expiration")

    /* renamed from: c  reason: collision with root package name */
    public OffsetDateTime f37445c;
    @a
    @c(alternate = {"Interval"}, value = MicrosoftAuthorizationResponse.INTERVAL)

    /* renamed from: d  reason: collision with root package name */
    public Duration f37446d;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: e  reason: collision with root package name */
    public SynchronizationScheduleState f37447e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37444b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
