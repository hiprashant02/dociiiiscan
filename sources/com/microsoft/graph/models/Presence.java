package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Presence extends Entity {
    @a
    @c(alternate = {"Activity"}, value = "activity")

    /* renamed from: d  reason: collision with root package name */
    public String f35876d;
    @a
    @c(alternate = {"Availability"}, value = "availability")

    /* renamed from: e  reason: collision with root package name */
    public String f35877e;
    @a
    @c(alternate = {"StatusMessage"}, value = "statusMessage")

    /* renamed from: f  reason: collision with root package name */
    public PresenceStatusMessage f35878f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
