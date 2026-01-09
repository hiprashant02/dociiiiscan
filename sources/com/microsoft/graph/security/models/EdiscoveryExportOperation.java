package com.microsoft.graph.security.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.util.EnumSet;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EdiscoveryExportOperation extends CaseOperation {
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: k  reason: collision with root package name */
    public String f39540k;
    @a
    @c(alternate = {"ExportFileMetadata"}, value = "exportFileMetadata")

    /* renamed from: l  reason: collision with root package name */
    public List<ExportFileMetadata> f39541l;
    @a
    @c(alternate = {"ExportOptions"}, value = "exportOptions")

    /* renamed from: m  reason: collision with root package name */
    public EnumSet<ExportOptions> f39542m;
    @a
    @c(alternate = {"ExportStructure"}, value = "exportStructure")

    /* renamed from: n  reason: collision with root package name */
    public ExportFileStructure f39543n;
    @a
    @c(alternate = {"OutputName"}, value = "outputName")

    /* renamed from: o  reason: collision with root package name */
    public String f39544o;
    @a
    @c(alternate = {"ReviewSet"}, value = "reviewSet")

    /* renamed from: p  reason: collision with root package name */
    public EdiscoveryReviewSet f39545p;
    @a
    @c(alternate = {"ReviewSetQuery"}, value = "reviewSetQuery")

    /* renamed from: q  reason: collision with root package name */
    public EdiscoveryReviewSetQuery f39546q;

    @Override // com.microsoft.graph.security.models.CaseOperation, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
