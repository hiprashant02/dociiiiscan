package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxUser;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Place extends Entity {
    @a
    @c(alternate = {"Address"}, value = "address")

    /* renamed from: d  reason: collision with root package name */
    public PhysicalAddress f35720d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f35721e;
    @a
    @c(alternate = {"GeoCoordinates"}, value = "geoCoordinates")

    /* renamed from: f  reason: collision with root package name */
    public OutlookGeoCoordinates f35722f;
    @a
    @c(alternate = {"Phone"}, value = BoxUser.FIELD_PHONE)

    /* renamed from: g  reason: collision with root package name */
    public String f35723g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
