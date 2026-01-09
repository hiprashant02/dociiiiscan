package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.MobileContainedAppCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.util.EnumSet;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WindowsUniversalAppX extends MobileLobApp {
    @a
    @c(alternate = {"IdentityResourceIdentifier"}, value = "identityResourceIdentifier")
    public String A;
    @a
    @c(alternate = {"IdentityVersion"}, value = "identityVersion")
    public String B;
    @a
    @c(alternate = {"IsBundle"}, value = "isBundle")
    public Boolean C;
    @a
    @c(alternate = {"MinimumSupportedOperatingSystem"}, value = "minimumSupportedOperatingSystem")
    public WindowsMinimumOperatingSystem D;
    @a
    @c(alternate = {"CommittedContainedApps"}, value = "committedContainedApps")
    public MobileContainedAppCollectionPage E;
    @a
    @c(alternate = {"ApplicableArchitectures"}, value = "applicableArchitectures")

    /* renamed from: w  reason: collision with root package name */
    public EnumSet<WindowsArchitecture> f39064w;
    @a
    @c(alternate = {"ApplicableDeviceTypes"}, value = "applicableDeviceTypes")

    /* renamed from: x  reason: collision with root package name */
    public EnumSet<WindowsDeviceType> f39065x;
    @a
    @c(alternate = {"IdentityName"}, value = "identityName")

    /* renamed from: y  reason: collision with root package name */
    public String f39066y;
    @a
    @c(alternate = {"IdentityPublisherHash"}, value = "identityPublisherHash")

    /* renamed from: z  reason: collision with root package name */
    public String f39067z;

    @Override // com.microsoft.graph.models.MobileLobApp, com.microsoft.graph.models.MobileApp, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("committedContainedApps")) {
            this.E = (MobileContainedAppCollectionPage) g0Var.b(kVar.s("committedContainedApps"), MobileContainedAppCollectionPage.class);
        }
    }
}
