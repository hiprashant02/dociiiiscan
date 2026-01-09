package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IntuneBrand implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34097a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34098b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ContactITEmailAddress"}, value = "contactITEmailAddress")

    /* renamed from: c  reason: collision with root package name */
    public String f34099c;
    @a
    @c(alternate = {"ContactITName"}, value = "contactITName")

    /* renamed from: d  reason: collision with root package name */
    public String f34100d;
    @a
    @c(alternate = {"ContactITNotes"}, value = "contactITNotes")

    /* renamed from: e  reason: collision with root package name */
    public String f34101e;
    @a
    @c(alternate = {"ContactITPhoneNumber"}, value = "contactITPhoneNumber")

    /* renamed from: f  reason: collision with root package name */
    public String f34102f;
    @a
    @c(alternate = {"DarkBackgroundLogo"}, value = "darkBackgroundLogo")

    /* renamed from: g  reason: collision with root package name */
    public MimeContent f34103g;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: h  reason: collision with root package name */
    public String f34104h;
    @a
    @c(alternate = {"LightBackgroundLogo"}, value = "lightBackgroundLogo")

    /* renamed from: i  reason: collision with root package name */
    public MimeContent f34105i;
    @a
    @c(alternate = {"OnlineSupportSiteName"}, value = "onlineSupportSiteName")

    /* renamed from: j  reason: collision with root package name */
    public String f34106j;
    @a
    @c(alternate = {"OnlineSupportSiteUrl"}, value = "onlineSupportSiteUrl")

    /* renamed from: k  reason: collision with root package name */
    public String f34107k;
    @a
    @c(alternate = {"PrivacyUrl"}, value = "privacyUrl")

    /* renamed from: l  reason: collision with root package name */
    public String f34108l;
    @a
    @c(alternate = {"ShowDisplayNameNextToLogo"}, value = "showDisplayNameNextToLogo")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f34109m;
    @a
    @c(alternate = {"ShowLogo"}, value = "showLogo")

    /* renamed from: n  reason: collision with root package name */
    public Boolean f34110n;
    @a
    @c(alternate = {"ShowNameNextToLogo"}, value = "showNameNextToLogo")

    /* renamed from: o  reason: collision with root package name */
    public Boolean f34111o;
    @a
    @c(alternate = {"ThemeColor"}, value = "themeColor")

    /* renamed from: p  reason: collision with root package name */
    public RgbColor f34112p;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34098b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
