package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TelecomExpenseManagementPartner extends Entity {
    @a
    @c(alternate = {"AppAuthorized"}, value = "appAuthorized")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f37676d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f37677e;
    @a
    @c(alternate = {"Enabled"}, value = "enabled")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f37678f;
    @a
    @c(alternate = {"LastConnectionDateTime"}, value = "lastConnectionDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f37679g;
    @a
    @c(alternate = {"Url"}, value = "url")

    /* renamed from: h  reason: collision with root package name */
    public String f37680h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
