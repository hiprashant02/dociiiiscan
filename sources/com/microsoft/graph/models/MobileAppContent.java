package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.MobileAppContentFileCollectionPage;
import com.microsoft.graph.requests.MobileContainedAppCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MobileAppContent extends Entity {
    @a
    @c(alternate = {"ContainedApps"}, value = "containedApps")

    /* renamed from: d  reason: collision with root package name */
    public MobileContainedAppCollectionPage f35096d;
    @a
    @c(alternate = {"Files"}, value = "files")

    /* renamed from: e  reason: collision with root package name */
    public MobileAppContentFileCollectionPage f35097e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("containedApps")) {
            this.f35096d = (MobileContainedAppCollectionPage) g0Var.b(kVar.s("containedApps"), MobileContainedAppCollectionPage.class);
        }
        if (kVar.v("files")) {
            this.f35097e = (MobileAppContentFileCollectionPage) g0Var.b(kVar.s("files"), MobileAppContentFileCollectionPage.class);
        }
    }
}
