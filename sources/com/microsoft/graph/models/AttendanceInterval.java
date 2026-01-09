package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AttendanceInterval implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31502a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31503b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DurationInSeconds"}, value = "durationInSeconds")

    /* renamed from: c  reason: collision with root package name */
    public Integer f31504c;
    @a
    @c(alternate = {"JoinDateTime"}, value = "joinDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f31505d;
    @a
    @c(alternate = {"LeaveDateTime"}, value = "leaveDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f31506e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31503b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
