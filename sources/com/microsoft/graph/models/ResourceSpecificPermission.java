package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ResourceSpecificPermission implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36453a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36454b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: c  reason: collision with root package name */
    public String f36455c;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f36456d;
    @a
    @c(alternate = {"Id"}, value = "id")

    /* renamed from: e  reason: collision with root package name */
    public UUID f36457e;
    @a
    @c(alternate = {"IsEnabled"}, value = "isEnabled")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f36458f;
    @a
    @c(alternate = {"Value"}, value = "value")

    /* renamed from: g  reason: collision with root package name */
    public String f36459g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36454b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
