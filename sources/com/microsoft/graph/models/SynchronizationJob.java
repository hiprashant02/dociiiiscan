package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SynchronizationJob extends Entity {
    @a
    @c(alternate = {"Schedule"}, value = "schedule")

    /* renamed from: d  reason: collision with root package name */
    public SynchronizationSchedule f37391d;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: e  reason: collision with root package name */
    public SynchronizationStatus f37392e;
    @a
    @c(alternate = {"SynchronizationJobSettings"}, value = "synchronizationJobSettings")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<KeyValuePair> f37393f;
    @a
    @c(alternate = {"TemplateId"}, value = "templateId")

    /* renamed from: g  reason: collision with root package name */
    public String f37394g;
    @a
    @c(alternate = {"Schema"}, value = "schema")

    /* renamed from: h  reason: collision with root package name */
    public SynchronizationSchema f37395h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
