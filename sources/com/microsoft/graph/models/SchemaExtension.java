package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SchemaExtension extends Entity {
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: d  reason: collision with root package name */
    public String f36678d;
    @a
    @c(alternate = {"Owner"}, value = "owner")

    /* renamed from: e  reason: collision with root package name */
    public String f36679e;
    @a
    @c(alternate = {"Properties"}, value = "properties")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<ExtensionSchemaProperty> f36680f;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: g  reason: collision with root package name */
    public String f36681g;
    @a
    @c(alternate = {"TargetTypes"}, value = "targetTypes")

    /* renamed from: h  reason: collision with root package name */
    public java.util.List<String> f36682h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
