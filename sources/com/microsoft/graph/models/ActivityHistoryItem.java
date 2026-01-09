package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ActivityHistoryItem extends Entity {
    @a
    @c(alternate = {"ActiveDurationSeconds"}, value = "activeDurationSeconds")

    /* renamed from: d  reason: collision with root package name */
    public Integer f31057d;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f31058e;
    @a
    @c(alternate = {"ExpirationDateTime"}, value = "expirationDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f31059f;
    @a
    @c(alternate = {"LastActiveDateTime"}, value = "lastActiveDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f31060g;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f31061h;
    @a
    @c(alternate = {"StartedDateTime"}, value = "startedDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f31062i;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: j  reason: collision with root package name */
    public Status f31063j;
    @a
    @c(alternate = {"UserTimezone"}, value = "userTimezone")

    /* renamed from: k  reason: collision with root package name */
    public String f31064k;
    @a
    @c(alternate = {"Activity"}, value = "activity")

    /* renamed from: l  reason: collision with root package name */
    public UserActivity f31065l;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
