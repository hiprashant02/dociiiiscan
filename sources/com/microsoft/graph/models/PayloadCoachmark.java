package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.box.androidsdk.content.models.BoxUser;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PayloadCoachmark implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35594a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35595b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CoachmarkLocation"}, value = "coachmarkLocation")

    /* renamed from: c  reason: collision with root package name */
    public CoachmarkLocation f35596c;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: d  reason: collision with root package name */
    public String f35597d;
    @a
    @c(alternate = {"Indicator"}, value = "indicator")

    /* renamed from: e  reason: collision with root package name */
    public String f35598e;
    @a
    @c(alternate = {"IsValid"}, value = "isValid")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f35599f;
    @a
    @c(alternate = {"Language"}, value = BoxUser.FIELD_LANGUAGE)

    /* renamed from: g  reason: collision with root package name */
    public String f35600g;
    @a
    @c(alternate = {"Order"}, value = "order")

    /* renamed from: h  reason: collision with root package name */
    public String f35601h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35595b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
