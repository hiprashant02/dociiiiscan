package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ChecklistItem extends Entity {
    @a
    @c(alternate = {"CheckedDateTime"}, value = "checkedDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f32261d;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f32262e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f32263f;
    @a
    @c(alternate = {"IsChecked"}, value = "isChecked")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f32264g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
