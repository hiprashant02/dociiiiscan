package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ConnectedOrganizationMembers extends SubjectSet {
    @a
    @c(alternate = {"ConnectedOrganizationId"}, value = "connectedOrganizationId")

    /* renamed from: c  reason: collision with root package name */
    public String f32483c;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: d  reason: collision with root package name */
    public String f32484d;

    @Override // com.microsoft.graph.models.SubjectSet, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
