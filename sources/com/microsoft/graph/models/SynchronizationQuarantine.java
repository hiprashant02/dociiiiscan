package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SynchronizationQuarantine implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37423a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37424b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CurrentBegan"}, value = "currentBegan")

    /* renamed from: c  reason: collision with root package name */
    public OffsetDateTime f37425c;
    @a
    @c(alternate = {"Error"}, value = "error")

    /* renamed from: d  reason: collision with root package name */
    public SynchronizationError f37426d;
    @a
    @c(alternate = {"NextAttempt"}, value = "nextAttempt")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f37427e;
    @a
    @c(alternate = {"Reason"}, value = "reason")

    /* renamed from: f  reason: collision with root package name */
    public QuarantineReason f37428f;
    @a
    @c(alternate = {"SeriesBegan"}, value = "seriesBegan")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f37429g;
    @a
    @c(alternate = {"SeriesCount"}, value = "seriesCount")

    /* renamed from: h  reason: collision with root package name */
    public Long f37430h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37424b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
