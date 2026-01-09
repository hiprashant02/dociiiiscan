package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IdentityUserFlowAttribute extends Entity {
    @a
    @c(alternate = {"DataType"}, value = "dataType")

    /* renamed from: d  reason: collision with root package name */
    public IdentityUserFlowAttributeDataType f33996d;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f33997e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f33998f;
    @a
    @c(alternate = {"UserFlowAttributeType"}, value = "userFlowAttributeType")

    /* renamed from: g  reason: collision with root package name */
    public IdentityUserFlowAttributeType f33999g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
