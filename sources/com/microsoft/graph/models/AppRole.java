package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AppRole implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31326a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31327b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AllowedMemberTypes"}, value = "allowedMemberTypes")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<String> f31328c;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: d  reason: collision with root package name */
    public String f31329d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f31330e;
    @a
    @c(alternate = {"Id"}, value = "id")

    /* renamed from: f  reason: collision with root package name */
    public UUID f31331f;
    @a
    @c(alternate = {"IsEnabled"}, value = "isEnabled")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f31332g;
    @a
    @c(alternate = {"Origin"}, value = "origin")

    /* renamed from: h  reason: collision with root package name */
    public String f31333h;
    @a
    @c(alternate = {"Value"}, value = "value")

    /* renamed from: i  reason: collision with root package name */
    public String f31334i;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31327b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
