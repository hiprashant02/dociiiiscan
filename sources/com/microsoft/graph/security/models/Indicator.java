package com.microsoft.graph.security.models;

import com.box.androidsdk.content.models.BoxEvent;
import com.google.gson.k;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Indicator extends Entity {
    @a
    @c(alternate = {"Source"}, value = BoxEvent.FIELD_SOURCE)

    /* renamed from: d  reason: collision with root package name */
    public IndicatorSource f39735d;
    @a
    @c(alternate = {"Artifact"}, value = "artifact")

    /* renamed from: e  reason: collision with root package name */
    public Artifact f39736e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
