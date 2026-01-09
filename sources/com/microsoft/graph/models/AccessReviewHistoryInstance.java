package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessReviewHistoryInstance extends Entity {
    @a
    @c(alternate = {"DownloadUri"}, value = "downloadUri")

    /* renamed from: d  reason: collision with root package name */
    public String f30935d;
    @a
    @c(alternate = {"ExpirationDateTime"}, value = "expirationDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f30936e;
    @a
    @c(alternate = {"FulfilledDateTime"}, value = "fulfilledDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f30937f;
    @a
    @c(alternate = {"ReviewHistoryPeriodEndDateTime"}, value = "reviewHistoryPeriodEndDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f30938g;
    @a
    @c(alternate = {"ReviewHistoryPeriodStartDateTime"}, value = "reviewHistoryPeriodStartDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f30939h;
    @a
    @c(alternate = {"RunDateTime"}, value = "runDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f30940i;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: j  reason: collision with root package name */
    public AccessReviewHistoryStatus f30941j;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
