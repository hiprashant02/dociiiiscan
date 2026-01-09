package com.microsoft.graph.security.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.models.IdentitySet;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RetentionEvent extends Entity {
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: d  reason: collision with root package name */
    public IdentitySet f39882d;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f39883e;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: f  reason: collision with root package name */
    public String f39884f;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: g  reason: collision with root package name */
    public String f39885g;
    @a
    @c(alternate = {"EventPropagationResults"}, value = "eventPropagationResults")

    /* renamed from: h  reason: collision with root package name */
    public List<EventPropagationResult> f39886h;
    @a
    @c(alternate = {"EventQueries"}, value = "eventQueries")

    /* renamed from: i  reason: collision with root package name */
    public List<EventQuery> f39887i;
    @a
    @c(alternate = {"EventStatus"}, value = "eventStatus")

    /* renamed from: j  reason: collision with root package name */
    public RetentionEventStatus f39888j;
    @a
    @c(alternate = {"EventTriggerDateTime"}, value = "eventTriggerDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f39889k;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: l  reason: collision with root package name */
    public IdentitySet f39890l;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: m  reason: collision with root package name */
    public OffsetDateTime f39891m;
    @a
    @c(alternate = {"LastStatusUpdateDateTime"}, value = "lastStatusUpdateDateTime")

    /* renamed from: n  reason: collision with root package name */
    public OffsetDateTime f39892n;
    @a
    @c(alternate = {"RetentionEventType"}, value = "retentionEventType")

    /* renamed from: o  reason: collision with root package name */
    public RetentionEventType f39893o;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
