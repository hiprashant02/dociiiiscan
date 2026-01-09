package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ScheduleEntity implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36655a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36656b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"EndDateTime"}, value = "endDateTime")

    /* renamed from: c  reason: collision with root package name */
    public OffsetDateTime f36657c;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f36658d;
    @a
    @c(alternate = {"Theme"}, value = "theme")

    /* renamed from: e  reason: collision with root package name */
    public ScheduleEntityTheme f36659e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36656b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
