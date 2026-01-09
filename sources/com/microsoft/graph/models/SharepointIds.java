package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SharepointIds implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37028a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37029b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ListId"}, value = "listId")

    /* renamed from: c  reason: collision with root package name */
    public String f37030c;
    @a
    @c(alternate = {"ListItemId"}, value = "listItemId")

    /* renamed from: d  reason: collision with root package name */
    public String f37031d;
    @a
    @c(alternate = {"ListItemUniqueId"}, value = "listItemUniqueId")

    /* renamed from: e  reason: collision with root package name */
    public String f37032e;
    @a
    @c(alternate = {"SiteId"}, value = "siteId")

    /* renamed from: f  reason: collision with root package name */
    public String f37033f;
    @a
    @c(alternate = {"SiteUrl"}, value = "siteUrl")

    /* renamed from: g  reason: collision with root package name */
    public String f37034g;
    @a
    @c(alternate = {"TenantId"}, value = "tenantId")

    /* renamed from: h  reason: collision with root package name */
    public String f37035h;
    @a
    @c(alternate = {"WebId"}, value = "webId")

    /* renamed from: i  reason: collision with root package name */
    public String f37036i;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37029b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
