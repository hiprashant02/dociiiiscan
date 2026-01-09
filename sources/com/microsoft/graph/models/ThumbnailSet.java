package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxEvent;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ThumbnailSet extends Entity {
    @a
    @c(alternate = {"Large"}, value = "large")

    /* renamed from: d  reason: collision with root package name */
    public Thumbnail f37799d;
    @a
    @c(alternate = {"Medium"}, value = "medium")

    /* renamed from: e  reason: collision with root package name */
    public Thumbnail f37800e;
    @a
    @c(alternate = {"Small"}, value = "small")

    /* renamed from: f  reason: collision with root package name */
    public Thumbnail f37801f;
    @a
    @c(alternate = {"Source"}, value = BoxEvent.FIELD_SOURCE)

    /* renamed from: g  reason: collision with root package name */
    public Thumbnail f37802g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
