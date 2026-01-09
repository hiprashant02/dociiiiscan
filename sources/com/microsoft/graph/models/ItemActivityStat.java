package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.ItemActivityCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ItemActivityStat extends Entity {
    @a
    @c(alternate = {"Access"}, value = "access")

    /* renamed from: d  reason: collision with root package name */
    public ItemActionStat f34332d;
    @a
    @c(alternate = {"Create"}, value = "create")

    /* renamed from: e  reason: collision with root package name */
    public ItemActionStat f34333e;
    @a
    @c(alternate = {"Delete"}, value = "delete")

    /* renamed from: f  reason: collision with root package name */
    public ItemActionStat f34334f;
    @a
    @c(alternate = {"Edit"}, value = "edit")

    /* renamed from: g  reason: collision with root package name */
    public ItemActionStat f34335g;
    @a
    @c(alternate = {"EndDateTime"}, value = "endDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f34336h;
    @a
    @c(alternate = {"IncompleteData"}, value = "incompleteData")

    /* renamed from: i  reason: collision with root package name */
    public IncompleteData f34337i;
    @a
    @c(alternate = {"IsTrending"}, value = "isTrending")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f34338j;
    @a
    @c(alternate = {"Move"}, value = "move")

    /* renamed from: k  reason: collision with root package name */
    public ItemActionStat f34339k;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: l  reason: collision with root package name */
    public OffsetDateTime f34340l;
    @a
    @c(alternate = {"Activities"}, value = "activities")

    /* renamed from: m  reason: collision with root package name */
    public ItemActivityCollectionPage f34341m;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("activities")) {
            this.f34341m = (ItemActivityCollectionPage) g0Var.b(kVar.s("activities"), ItemActivityCollectionPage.class);
        }
    }
}
