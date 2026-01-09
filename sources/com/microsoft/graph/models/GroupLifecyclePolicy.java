package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class GroupLifecyclePolicy extends Entity {
    @a
    @c(alternate = {"AlternateNotificationEmails"}, value = "alternateNotificationEmails")

    /* renamed from: d  reason: collision with root package name */
    public String f33918d;
    @a
    @c(alternate = {"GroupLifetimeInDays"}, value = "groupLifetimeInDays")

    /* renamed from: e  reason: collision with root package name */
    public Integer f33919e;
    @a
    @c(alternate = {"ManagedGroupTypes"}, value = "managedGroupTypes")

    /* renamed from: f  reason: collision with root package name */
    public String f33920f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
