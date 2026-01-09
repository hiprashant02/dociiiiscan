package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ItemActivity extends Entity {
    @a
    @c(alternate = {"Access"}, value = "access")

    /* renamed from: d  reason: collision with root package name */
    public AccessAction f34328d;
    @a
    @c(alternate = {"ActivityDateTime"}, value = "activityDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f34329e;
    @a
    @c(alternate = {"Actor"}, value = "actor")

    /* renamed from: f  reason: collision with root package name */
    public IdentitySet f34330f;
    @a
    @c(alternate = {"DriveItem"}, value = "driveItem")

    /* renamed from: g  reason: collision with root package name */
    public DriveItem f34331g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
