package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SettingTemplateValue implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36967a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36968b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DefaultValue"}, value = "defaultValue")

    /* renamed from: c  reason: collision with root package name */
    public String f36969c;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: d  reason: collision with root package name */
    public String f36970d;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: e  reason: collision with root package name */
    public String f36971e;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: f  reason: collision with root package name */
    public String f36972f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36968b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
