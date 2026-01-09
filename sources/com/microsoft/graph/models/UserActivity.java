package com.microsoft.graph.models;

import com.google.gson.i;
import com.google.gson.k;
import com.microsoft.graph.requests.ActivityHistoryItemCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserActivity extends Entity {
    @a
    @c(alternate = {"ActivationUrl"}, value = "activationUrl")

    /* renamed from: d  reason: collision with root package name */
    public String f38146d;
    @a
    @c(alternate = {"ActivitySourceHost"}, value = "activitySourceHost")

    /* renamed from: e  reason: collision with root package name */
    public String f38147e;
    @a
    @c(alternate = {"AppActivityId"}, value = "appActivityId")

    /* renamed from: f  reason: collision with root package name */
    public String f38148f;
    @a
    @c(alternate = {"AppDisplayName"}, value = "appDisplayName")

    /* renamed from: g  reason: collision with root package name */
    public String f38149g;
    @a
    @c(alternate = {"ContentInfo"}, value = "contentInfo")

    /* renamed from: h  reason: collision with root package name */
    public i f38150h;
    @a
    @c(alternate = {"ContentUrl"}, value = "contentUrl")

    /* renamed from: i  reason: collision with root package name */
    public String f38151i;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: j  reason: collision with root package name */
    public OffsetDateTime f38152j;
    @a
    @c(alternate = {"ExpirationDateTime"}, value = "expirationDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f38153k;
    @a
    @c(alternate = {"FallbackUrl"}, value = "fallbackUrl")

    /* renamed from: l  reason: collision with root package name */
    public String f38154l;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: m  reason: collision with root package name */
    public OffsetDateTime f38155m;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: n  reason: collision with root package name */
    public Status f38156n;
    @a
    @c(alternate = {"UserTimezone"}, value = "userTimezone")

    /* renamed from: o  reason: collision with root package name */
    public String f38157o;
    @a
    @c(alternate = {"VisualElements"}, value = "visualElements")

    /* renamed from: p  reason: collision with root package name */
    public VisualInfo f38158p;
    @a
    @c(alternate = {"HistoryItems"}, value = "historyItems")

    /* renamed from: q  reason: collision with root package name */
    public ActivityHistoryItemCollectionPage f38159q;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("historyItems")) {
            this.f38159q = (ActivityHistoryItemCollectionPage) g0Var.b(kVar.s("historyItems"), ActivityHistoryItemCollectionPage.class);
        }
    }
}
