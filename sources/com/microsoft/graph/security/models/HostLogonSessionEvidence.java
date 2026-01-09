package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class HostLogonSessionEvidence extends AlertEvidence {
    @a
    @c(alternate = {"Account"}, value = "account")

    /* renamed from: j  reason: collision with root package name */
    public UserEvidence f39648j;
    @a
    @c(alternate = {"EndUtcDateTime"}, value = "endUtcDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f39649k;
    @a
    @c(alternate = {"Host"}, value = "host")

    /* renamed from: l  reason: collision with root package name */
    public DeviceEvidence f39650l;
    @a
    @c(alternate = {"SessionId"}, value = "sessionId")

    /* renamed from: m  reason: collision with root package name */
    public String f39651m;
    @a
    @c(alternate = {"StartUtcDateTime"}, value = "startUtcDateTime")

    /* renamed from: n  reason: collision with root package name */
    public OffsetDateTime f39652n;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
