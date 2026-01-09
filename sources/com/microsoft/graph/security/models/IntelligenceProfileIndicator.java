package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IntelligenceProfileIndicator extends Indicator {
    @a
    @c(alternate = {"FirstSeenDateTime"}, value = "firstSeenDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f39751f;
    @a
    @c(alternate = {"LastSeenDateTime"}, value = "lastSeenDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f39752g;

    @Override // com.microsoft.graph.security.models.Indicator, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
