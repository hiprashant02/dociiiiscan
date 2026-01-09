package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SynchronizationProgress implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37417a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37418b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CompletedUnits"}, value = "completedUnits")

    /* renamed from: c  reason: collision with root package name */
    public Long f37419c;
    @a
    @c(alternate = {"ProgressObservationDateTime"}, value = "progressObservationDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f37420d;
    @a
    @c(alternate = {"TotalUnits"}, value = "totalUnits")

    /* renamed from: e  reason: collision with root package name */
    public Long f37421e;
    @a
    @c(alternate = {"Units"}, value = "units")

    /* renamed from: f  reason: collision with root package name */
    public String f37422f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37418b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
