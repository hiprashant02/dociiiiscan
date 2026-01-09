package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.ItemActivityStatCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ItemAnalytics extends Entity {
    @a
    @c(alternate = {"AllTime"}, value = "allTime")

    /* renamed from: d  reason: collision with root package name */
    public ItemActivityStat f34342d;
    @a
    @c(alternate = {"ItemActivityStats"}, value = "itemActivityStats")

    /* renamed from: e  reason: collision with root package name */
    public ItemActivityStatCollectionPage f34343e;
    @a
    @c(alternate = {"LastSevenDays"}, value = "lastSevenDays")

    /* renamed from: f  reason: collision with root package name */
    public ItemActivityStat f34344f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("itemActivityStats")) {
            this.f34343e = (ItemActivityStatCollectionPage) g0Var.b(kVar.s("itemActivityStats"), ItemActivityStatCollectionPage.class);
        }
    }
}
