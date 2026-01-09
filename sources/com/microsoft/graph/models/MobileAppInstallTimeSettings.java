package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MobileAppInstallTimeSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35109a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35110b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DeadlineDateTime"}, value = "deadlineDateTime")

    /* renamed from: c  reason: collision with root package name */
    public OffsetDateTime f35111c;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f35112d;
    @a
    @c(alternate = {"UseLocalTime"}, value = "useLocalTime")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f35113e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35110b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
