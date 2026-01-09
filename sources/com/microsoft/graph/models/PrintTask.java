package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PrintTask extends Entity {
    @a
    @c(alternate = {"ParentUrl"}, value = "parentUrl")

    /* renamed from: d  reason: collision with root package name */
    public String f35967d;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: e  reason: collision with root package name */
    public PrintTaskStatus f35968e;
    @a
    @c(alternate = {"Definition"}, value = "definition")

    /* renamed from: f  reason: collision with root package name */
    public PrintTaskDefinition f35969f;
    @a
    @c(alternate = {"Trigger"}, value = "trigger")

    /* renamed from: g  reason: collision with root package name */
    public PrintTaskTrigger f35970g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
