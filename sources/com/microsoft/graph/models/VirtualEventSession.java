package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class VirtualEventSession extends OnlineMeetingBase {
    @a
    @c(alternate = {"EndDateTime"}, value = "endDateTime")

    /* renamed from: w  reason: collision with root package name */
    public DateTimeTimeZone f38566w;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: x  reason: collision with root package name */
    public DateTimeTimeZone f38567x;

    @Override // com.microsoft.graph.models.OnlineMeetingBase, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
