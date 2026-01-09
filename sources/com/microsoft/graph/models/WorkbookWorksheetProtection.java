package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkbookWorksheetProtection extends Entity {
    @a
    @c(alternate = {"Options"}, value = "options")

    /* renamed from: d  reason: collision with root package name */
    public WorkbookWorksheetProtectionOptions f39312d;
    @a
    @c(alternate = {"Protected"}, value = "protected")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f39313e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
