package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.WorkbookRangeBorderCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkbookRangeFormat extends Entity {
    @a
    @c(alternate = {"ColumnWidth"}, value = "columnWidth")

    /* renamed from: d  reason: collision with root package name */
    public Double f39245d;
    @a
    @c(alternate = {"HorizontalAlignment"}, value = "horizontalAlignment")

    /* renamed from: e  reason: collision with root package name */
    public String f39246e;
    @a
    @c(alternate = {"RowHeight"}, value = "rowHeight")

    /* renamed from: f  reason: collision with root package name */
    public Double f39247f;
    @a
    @c(alternate = {"VerticalAlignment"}, value = "verticalAlignment")

    /* renamed from: g  reason: collision with root package name */
    public String f39248g;
    @a
    @c(alternate = {"WrapText"}, value = "wrapText")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f39249h;
    @a
    @c(alternate = {"Borders"}, value = "borders")

    /* renamed from: i  reason: collision with root package name */
    public WorkbookRangeBorderCollectionPage f39250i;
    @a
    @c(alternate = {"Fill"}, value = "fill")

    /* renamed from: j  reason: collision with root package name */
    public WorkbookRangeFill f39251j;
    @a
    @c(alternate = {"Font"}, value = "font")

    /* renamed from: k  reason: collision with root package name */
    public WorkbookRangeFont f39252k;
    @a
    @c(alternate = {"Protection"}, value = "protection")

    /* renamed from: l  reason: collision with root package name */
    public WorkbookFormatProtection f39253l;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("borders")) {
            this.f39250i = (WorkbookRangeBorderCollectionPage) g0Var.b(kVar.s("borders"), WorkbookRangeBorderCollectionPage.class);
        }
    }
}
