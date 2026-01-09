package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.GroupCollectionPage;
import com.microsoft.graph.requests.UserCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PrinterShare extends PrinterBase {
    @a
    @c(alternate = {"AllowAllUsers"}, value = "allowAllUsers")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f36076m;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: n  reason: collision with root package name */
    public OffsetDateTime f36077n;
    @a
    @c(alternate = {"ViewPoint"}, value = "viewPoint")

    /* renamed from: o  reason: collision with root package name */
    public PrinterShareViewpoint f36078o;

    /* renamed from: p  reason: collision with root package name */
    public GroupCollectionPage f36079p;

    /* renamed from: q  reason: collision with root package name */
    public UserCollectionPage f36080q;
    @a
    @c(alternate = {"Printer"}, value = "printer")

    /* renamed from: r  reason: collision with root package name */
    public Printer f36081r;

    @Override // com.microsoft.graph.models.PrinterBase, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("allowedGroups")) {
            this.f36079p = (GroupCollectionPage) g0Var.b(kVar.s("allowedGroups"), GroupCollectionPage.class);
        }
        if (kVar.v("allowedUsers")) {
            this.f36080q = (UserCollectionPage) g0Var.b(kVar.s("allowedUsers"), UserCollectionPage.class);
        }
    }
}
