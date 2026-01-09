package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.WorkbookCommentCollectionPage;
import com.microsoft.graph.requests.WorkbookNamedItemCollectionPage;
import com.microsoft.graph.requests.WorkbookOperationCollectionPage;
import com.microsoft.graph.requests.WorkbookTableCollectionPage;
import com.microsoft.graph.requests.WorkbookWorksheetCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Workbook extends Entity {
    @a
    @c(alternate = {"Application"}, value = "application")

    /* renamed from: d  reason: collision with root package name */
    public WorkbookApplication f39089d;
    @a
    @c(alternate = {"Comments"}, value = "comments")

    /* renamed from: e  reason: collision with root package name */
    public WorkbookCommentCollectionPage f39090e;
    @a
    @c(alternate = {"Functions"}, value = "functions")

    /* renamed from: f  reason: collision with root package name */
    public WorkbookFunctions f39091f;
    @a
    @c(alternate = {"Names"}, value = "names")

    /* renamed from: g  reason: collision with root package name */
    public WorkbookNamedItemCollectionPage f39092g;
    @a
    @c(alternate = {"Operations"}, value = "operations")

    /* renamed from: h  reason: collision with root package name */
    public WorkbookOperationCollectionPage f39093h;
    @a
    @c(alternate = {"Tables"}, value = "tables")

    /* renamed from: i  reason: collision with root package name */
    public WorkbookTableCollectionPage f39094i;
    @a
    @c(alternate = {"Worksheets"}, value = "worksheets")

    /* renamed from: j  reason: collision with root package name */
    public WorkbookWorksheetCollectionPage f39095j;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("comments")) {
            this.f39090e = (WorkbookCommentCollectionPage) g0Var.b(kVar.s("comments"), WorkbookCommentCollectionPage.class);
        }
        if (kVar.v("names")) {
            this.f39092g = (WorkbookNamedItemCollectionPage) g0Var.b(kVar.s("names"), WorkbookNamedItemCollectionPage.class);
        }
        if (kVar.v("operations")) {
            this.f39093h = (WorkbookOperationCollectionPage) g0Var.b(kVar.s("operations"), WorkbookOperationCollectionPage.class);
        }
        if (kVar.v("tables")) {
            this.f39094i = (WorkbookTableCollectionPage) g0Var.b(kVar.s("tables"), WorkbookTableCollectionPage.class);
        }
        if (kVar.v("worksheets")) {
            this.f39095j = (WorkbookWorksheetCollectionPage) g0Var.b(kVar.s("worksheets"), WorkbookWorksheetCollectionPage.class);
        }
    }
}
