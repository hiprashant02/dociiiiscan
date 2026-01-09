package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxGroup;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SharePointIdentitySet extends IdentitySet {
    @a
    @c(alternate = {"Group"}, value = BoxGroup.TYPE)

    /* renamed from: f  reason: collision with root package name */
    public Identity f36981f;
    @a
    @c(alternate = {"SiteGroup"}, value = "siteGroup")

    /* renamed from: g  reason: collision with root package name */
    public SharePointIdentity f36982g;
    @a
    @c(alternate = {"SiteUser"}, value = "siteUser")

    /* renamed from: h  reason: collision with root package name */
    public SharePointIdentity f36983h;

    @Override // com.microsoft.graph.models.IdentitySet, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
