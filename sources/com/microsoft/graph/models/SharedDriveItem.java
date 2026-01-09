package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.DriveItemCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SharedDriveItem extends BaseItem {
    @a
    @c(alternate = {"Owner"}, value = "owner")

    /* renamed from: o  reason: collision with root package name */
    public IdentitySet f36993o;
    @a
    @c(alternate = {"DriveItem"}, value = "driveItem")

    /* renamed from: p  reason: collision with root package name */
    public DriveItem f36994p;
    @a
    @c(alternate = {"Items"}, value = "items")

    /* renamed from: q  reason: collision with root package name */
    public DriveItemCollectionPage f36995q;
    @a
    @c(alternate = {"List"}, value = "list")

    /* renamed from: r  reason: collision with root package name */
    public List f36996r;
    @a
    @c(alternate = {"ListItem"}, value = "listItem")

    /* renamed from: s  reason: collision with root package name */
    public ListItem f36997s;
    @a
    @c(alternate = {"Permission"}, value = "permission")

    /* renamed from: t  reason: collision with root package name */
    public Permission f36998t;
    @a
    @c(alternate = {"Root"}, value = "root")

    /* renamed from: u  reason: collision with root package name */
    public DriveItem f36999u;
    @a
    @c(alternate = {"Site"}, value = "site")

    /* renamed from: v  reason: collision with root package name */
    public Site f37000v;

    @Override // com.microsoft.graph.models.BaseItem, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("items")) {
            this.f36995q = (DriveItemCollectionPage) g0Var.b(kVar.s("items"), DriveItemCollectionPage.class);
        }
    }
}
