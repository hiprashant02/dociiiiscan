package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxGroup;
import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.ColumnDefinitionCollectionPage;
import com.microsoft.graph.requests.ColumnLinkCollectionPage;
import com.microsoft.graph.requests.ContentTypeCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ContentType extends Entity {
    @a
    @c(alternate = {"AssociatedHubsUrls"}, value = "associatedHubsUrls")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<String> f32518d;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f32519e;
    @a
    @c(alternate = {"DocumentSet"}, value = "documentSet")

    /* renamed from: f  reason: collision with root package name */
    public DocumentSet f32520f;
    @a
    @c(alternate = {"DocumentTemplate"}, value = "documentTemplate")

    /* renamed from: g  reason: collision with root package name */
    public DocumentSetContent f32521g;
    @a
    @c(alternate = {"Group"}, value = BoxGroup.TYPE)

    /* renamed from: h  reason: collision with root package name */
    public String f32522h;
    @a
    @c(alternate = {"Hidden"}, value = "hidden")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f32523i;
    @a
    @c(alternate = {"InheritedFrom"}, value = "inheritedFrom")

    /* renamed from: j  reason: collision with root package name */
    public ItemReference f32524j;
    @a
    @c(alternate = {"IsBuiltIn"}, value = "isBuiltIn")

    /* renamed from: k  reason: collision with root package name */
    public Boolean f32525k;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: l  reason: collision with root package name */
    public String f32526l;
    @a
    @c(alternate = {"Order"}, value = "order")

    /* renamed from: m  reason: collision with root package name */
    public ContentTypeOrder f32527m;
    @a
    @c(alternate = {"ParentId"}, value = "parentId")

    /* renamed from: n  reason: collision with root package name */
    public String f32528n;
    @a
    @c(alternate = {"PropagateChanges"}, value = "propagateChanges")

    /* renamed from: o  reason: collision with root package name */
    public Boolean f32529o;
    @a
    @c(alternate = {"ReadOnly"}, value = "readOnly")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f32530p;
    @a
    @c(alternate = {"Sealed"}, value = "sealed")

    /* renamed from: q  reason: collision with root package name */
    public Boolean f32531q;
    @a
    @c(alternate = {"Base"}, value = "base")

    /* renamed from: r  reason: collision with root package name */
    public ContentType f32532r;

    /* renamed from: s  reason: collision with root package name */
    public ContentTypeCollectionPage f32533s;
    @a
    @c(alternate = {"ColumnLinks"}, value = "columnLinks")

    /* renamed from: t  reason: collision with root package name */
    public ColumnLinkCollectionPage f32534t;

    /* renamed from: u  reason: collision with root package name */
    public ColumnDefinitionCollectionPage f32535u;
    @a
    @c(alternate = {"Columns"}, value = "columns")

    /* renamed from: v  reason: collision with root package name */
    public ColumnDefinitionCollectionPage f32536v;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("baseTypes")) {
            this.f32533s = (ContentTypeCollectionPage) g0Var.b(kVar.s("baseTypes"), ContentTypeCollectionPage.class);
        }
        if (kVar.v("columnLinks")) {
            this.f32534t = (ColumnLinkCollectionPage) g0Var.b(kVar.s("columnLinks"), ColumnLinkCollectionPage.class);
        }
        if (kVar.v("columnPositions")) {
            this.f32535u = (ColumnDefinitionCollectionPage) g0Var.b(kVar.s("columnPositions"), ColumnDefinitionCollectionPage.class);
        }
        if (kVar.v("columns")) {
            this.f32536v = (ColumnDefinitionCollectionPage) g0Var.b(kVar.s("columns"), ColumnDefinitionCollectionPage.class);
        }
    }
}
