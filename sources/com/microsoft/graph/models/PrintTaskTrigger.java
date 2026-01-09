package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxEvent;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PrintTaskTrigger extends Entity {
    @a
    @c(alternate = {"Event"}, value = BoxEvent.TYPE)

    /* renamed from: d  reason: collision with root package name */
    public PrintEvent f35978d;
    @a
    @c(alternate = {"Definition"}, value = "definition")

    /* renamed from: e  reason: collision with root package name */
    public PrintTaskDefinition f35979e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
