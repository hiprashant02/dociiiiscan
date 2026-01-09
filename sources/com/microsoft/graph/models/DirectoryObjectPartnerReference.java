package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DirectoryObjectPartnerReference extends DirectoryObject {
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f33273e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f33274f;
    @a
    @c(alternate = {"ExternalPartnerTenantId"}, value = "externalPartnerTenantId")

    /* renamed from: g  reason: collision with root package name */
    public UUID f33275g;
    @a
    @c(alternate = {"ObjectType"}, value = "objectType")

    /* renamed from: h  reason: collision with root package name */
    public String f33276h;

    @Override // com.microsoft.graph.models.DirectoryObject, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
