package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.AllowedValueCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CustomSecurityAttributeDefinition extends Entity {
    @a
    @c(alternate = {"AttributeSet"}, value = "attributeSet")

    /* renamed from: d  reason: collision with root package name */
    public String f32691d;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f32692e;
    @a
    @c(alternate = {"IsCollection"}, value = "isCollection")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f32693f;
    @a
    @c(alternate = {"IsSearchable"}, value = "isSearchable")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f32694g;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: h  reason: collision with root package name */
    public String f32695h;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: i  reason: collision with root package name */
    public String f32696i;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: j  reason: collision with root package name */
    public String f32697j;
    @a
    @c(alternate = {"UsePreDefinedValuesOnly"}, value = "usePreDefinedValuesOnly")

    /* renamed from: k  reason: collision with root package name */
    public Boolean f32698k;
    @a
    @c(alternate = {"AllowedValues"}, value = "allowedValues")

    /* renamed from: l  reason: collision with root package name */
    public AllowedValueCollectionPage f32699l;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("allowedValues")) {
            this.f32699l = (AllowedValueCollectionPage) g0Var.b(kVar.s("allowedValues"), AllowedValueCollectionPage.class);
        }
    }
}
