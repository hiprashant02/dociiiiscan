package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.java.marker.PerfConstants;
import jg.d;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class StandardTimeZoneOffset implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37278a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37279b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DayOccurrence"}, value = "dayOccurrence")

    /* renamed from: c  reason: collision with root package name */
    public Integer f37280c;
    @a
    @c(alternate = {"DayOfWeek"}, value = "dayOfWeek")

    /* renamed from: d  reason: collision with root package name */
    public DayOfWeek f37281d;
    @a
    @c(alternate = {"Month"}, value = "month")

    /* renamed from: e  reason: collision with root package name */
    public Integer f37282e;
    @a
    @c(alternate = {PerfConstants.CodeMarkerParameters.TIME}, value = "time")

    /* renamed from: f  reason: collision with root package name */
    public d f37283f;
    @a
    @c(alternate = {"Year"}, value = "year")

    /* renamed from: g  reason: collision with root package name */
    public Integer f37284g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37279b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
