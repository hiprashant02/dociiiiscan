package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ShiftActivity implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37085a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37086b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Code"}, value = "code")

    /* renamed from: c  reason: collision with root package name */
    public String f37087c;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f37088d;
    @a
    @c(alternate = {"EndDateTime"}, value = "endDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f37089e;
    @a
    @c(alternate = {"IsPaid"}, value = "isPaid")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f37090f;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f37091g;
    @a
    @c(alternate = {"Theme"}, value = "theme")

    /* renamed from: h  reason: collision with root package name */
    public ScheduleEntityTheme f37092h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37086b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
