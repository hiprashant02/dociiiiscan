package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.ironsource.im;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ApplicationTemplate extends Entity {
    @a
    @c(alternate = {"Categories"}, value = "categories")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<String> f31382d;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f31383e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f31384f;
    @a
    @c(alternate = {"HomePageUrl"}, value = "homePageUrl")

    /* renamed from: g  reason: collision with root package name */
    public String f31385g;
    @a
    @c(alternate = {"LogoUrl"}, value = "logoUrl")

    /* renamed from: h  reason: collision with root package name */
    public String f31386h;
    @a
    @c(alternate = {"Publisher"}, value = im.f24805b)

    /* renamed from: i  reason: collision with root package name */
    public String f31387i;
    @a
    @c(alternate = {"SupportedProvisioningTypes"}, value = "supportedProvisioningTypes")

    /* renamed from: j  reason: collision with root package name */
    public java.util.List<String> f31388j;
    @a
    @c(alternate = {"SupportedSingleSignOnModes"}, value = "supportedSingleSignOnModes")

    /* renamed from: k  reason: collision with root package name */
    public java.util.List<String> f31389k;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
