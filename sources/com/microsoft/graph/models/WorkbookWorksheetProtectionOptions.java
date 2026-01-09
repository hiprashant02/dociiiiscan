package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkbookWorksheetProtectionOptions implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39314a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39315b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AllowAutoFilter"}, value = "allowAutoFilter")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f39316c;
    @a
    @c(alternate = {"AllowDeleteColumns"}, value = "allowDeleteColumns")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f39317d;
    @a
    @c(alternate = {"AllowDeleteRows"}, value = "allowDeleteRows")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f39318e;
    @a
    @c(alternate = {"AllowFormatCells"}, value = "allowFormatCells")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f39319f;
    @a
    @c(alternate = {"AllowFormatColumns"}, value = "allowFormatColumns")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f39320g;
    @a
    @c(alternate = {"AllowFormatRows"}, value = "allowFormatRows")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f39321h;
    @a
    @c(alternate = {"AllowInsertColumns"}, value = "allowInsertColumns")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f39322i;
    @a
    @c(alternate = {"AllowInsertHyperlinks"}, value = "allowInsertHyperlinks")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f39323j;
    @a
    @c(alternate = {"AllowInsertRows"}, value = "allowInsertRows")

    /* renamed from: k  reason: collision with root package name */
    public Boolean f39324k;
    @a
    @c(alternate = {"AllowPivotTables"}, value = "allowPivotTables")

    /* renamed from: l  reason: collision with root package name */
    public Boolean f39325l;
    @a
    @c(alternate = {"AllowSort"}, value = "allowSort")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f39326m;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39315b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
