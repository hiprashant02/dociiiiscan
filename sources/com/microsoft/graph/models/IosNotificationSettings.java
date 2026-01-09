package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.im;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IosNotificationSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34267a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34268b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AlertType"}, value = "alertType")

    /* renamed from: c  reason: collision with root package name */
    public IosNotificationAlertType f34269c;
    @a
    @c(alternate = {"AppName"}, value = "appName")

    /* renamed from: d  reason: collision with root package name */
    public String f34270d;
    @a
    @c(alternate = {"BadgesEnabled"}, value = "badgesEnabled")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f34271e;
    @a
    @c(alternate = {"BundleID"}, value = "bundleID")

    /* renamed from: f  reason: collision with root package name */
    public String f34272f;
    @a
    @c(alternate = {"Enabled"}, value = "enabled")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f34273g;
    @a
    @c(alternate = {"Publisher"}, value = im.f24805b)

    /* renamed from: h  reason: collision with root package name */
    public String f34274h;
    @a
    @c(alternate = {"ShowInNotificationCenter"}, value = "showInNotificationCenter")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f34275i;
    @a
    @c(alternate = {"ShowOnLockScreen"}, value = "showOnLockScreen")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f34276j;
    @a
    @c(alternate = {"SoundsEnabled"}, value = "soundsEnabled")

    /* renamed from: k  reason: collision with root package name */
    public Boolean f34277k;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34268b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
