package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ItemRetentionLabel extends Entity {
    @a
    @c(alternate = {"IsLabelAppliedExplicitly"}, value = "isLabelAppliedExplicitly")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f34365d;
    @a
    @c(alternate = {"LabelAppliedBy"}, value = "labelAppliedBy")

    /* renamed from: e  reason: collision with root package name */
    public IdentitySet f34366e;
    @a
    @c(alternate = {"LabelAppliedDateTime"}, value = "labelAppliedDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f34367f;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: g  reason: collision with root package name */
    public String f34368g;
    @a
    @c(alternate = {"RetentionSettings"}, value = "retentionSettings")

    /* renamed from: h  reason: collision with root package name */
    public RetentionLabelSettings f34369h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
