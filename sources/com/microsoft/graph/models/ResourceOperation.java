package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ResourceOperation extends Entity {
    @a
    @c(alternate = {"ActionName"}, value = b9.h.f23651v0)

    /* renamed from: d  reason: collision with root package name */
    public String f36441d;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f36442e;
    @a
    @c(alternate = {"ResourceName"}, value = "resourceName")

    /* renamed from: f  reason: collision with root package name */
    public String f36443f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
