package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TimeSlot implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37825a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37826b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"End"}, value = "end")

    /* renamed from: c  reason: collision with root package name */
    public DateTimeTimeZone f37827c;
    @a
    @c(alternate = {"Start"}, value = "start")

    /* renamed from: d  reason: collision with root package name */
    public DateTimeTimeZone f37828d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37826b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
