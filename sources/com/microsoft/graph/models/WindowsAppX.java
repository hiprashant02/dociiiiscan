package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.util.EnumSet;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WindowsAppX extends MobileLobApp {
    @a
    @c(alternate = {"IdentityVersion"}, value = "identityVersion")
    public String A;
    @a
    @c(alternate = {"IsBundle"}, value = "isBundle")
    public Boolean B;
    @a
    @c(alternate = {"MinimumSupportedOperatingSystem"}, value = "minimumSupportedOperatingSystem")
    public WindowsMinimumOperatingSystem C;
    @a
    @c(alternate = {"ApplicableArchitectures"}, value = "applicableArchitectures")

    /* renamed from: w  reason: collision with root package name */
    public EnumSet<WindowsArchitecture> f38847w;
    @a
    @c(alternate = {"IdentityName"}, value = "identityName")

    /* renamed from: x  reason: collision with root package name */
    public String f38848x;
    @a
    @c(alternate = {"IdentityPublisherHash"}, value = "identityPublisherHash")

    /* renamed from: y  reason: collision with root package name */
    public String f38849y;
    @a
    @c(alternate = {"IdentityResourceIdentifier"}, value = "identityResourceIdentifier")

    /* renamed from: z  reason: collision with root package name */
    public String f38850z;

    @Override // com.microsoft.graph.models.MobileLobApp, com.microsoft.graph.models.MobileApp, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
