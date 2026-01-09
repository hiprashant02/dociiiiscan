package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ColumnDefinition extends Entity {
    @a
    @c(alternate = {"ReadOnly"}, value = "readOnly")
    public Boolean A;
    @a
    @c(alternate = {"Required"}, value = "required")
    public Boolean B;
    @a
    @c(alternate = {"SourceContentType"}, value = "sourceContentType")
    public ContentTypeInfo C;
    @a
    @c(alternate = {"Term"}, value = "term")
    public TermColumn D;
    @a
    @c(alternate = {"Text"}, value = b9.h.K0)
    public TextColumn E;
    @a
    @c(alternate = {"Thumbnail"}, value = "thumbnail")
    public ThumbnailColumn F;
    @a
    @c(alternate = {"Type"}, value = "type")
    public ColumnTypes G;
    @a
    @c(alternate = {"Validation"}, value = "validation")
    public ColumnValidation H;
    @a
    @c(alternate = {"SourceColumn"}, value = "sourceColumn")
    public ColumnDefinition I;
    @a
    @c(alternate = {"Boolean"}, value = "boolean")

    /* renamed from: d  reason: collision with root package name */
    public BooleanColumn f32292d;
    @a
    @c(alternate = {"Calculated"}, value = "calculated")

    /* renamed from: e  reason: collision with root package name */
    public CalculatedColumn f32293e;
    @a
    @c(alternate = {"Choice"}, value = "choice")

    /* renamed from: f  reason: collision with root package name */
    public ChoiceColumn f32294f;
    @a
    @c(alternate = {"ColumnGroup"}, value = "columnGroup")

    /* renamed from: g  reason: collision with root package name */
    public String f32295g;
    @a
    @c(alternate = {"ContentApprovalStatus"}, value = "contentApprovalStatus")

    /* renamed from: h  reason: collision with root package name */
    public ContentApprovalStatusColumn f32296h;
    @a
    @c(alternate = {"Currency"}, value = "currency")

    /* renamed from: i  reason: collision with root package name */
    public CurrencyColumn f32297i;
    @a
    @c(alternate = {"DateTime"}, value = "dateTime")

    /* renamed from: j  reason: collision with root package name */
    public DateTimeColumn f32298j;
    @a
    @c(alternate = {"DefaultValue"}, value = "defaultValue")

    /* renamed from: k  reason: collision with root package name */
    public DefaultColumnValue f32299k;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: l  reason: collision with root package name */
    public String f32300l;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: m  reason: collision with root package name */
    public String f32301m;
    @a
    @c(alternate = {"EnforceUniqueValues"}, value = "enforceUniqueValues")

    /* renamed from: n  reason: collision with root package name */
    public Boolean f32302n;
    @a
    @c(alternate = {"Geolocation"}, value = "geolocation")

    /* renamed from: o  reason: collision with root package name */
    public GeolocationColumn f32303o;
    @a
    @c(alternate = {"Hidden"}, value = "hidden")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f32304p;
    @a
    @c(alternate = {"HyperlinkOrPicture"}, value = "hyperlinkOrPicture")

    /* renamed from: q  reason: collision with root package name */
    public HyperlinkOrPictureColumn f32305q;
    @a
    @c(alternate = {"Indexed"}, value = "indexed")

    /* renamed from: r  reason: collision with root package name */
    public Boolean f32306r;
    @a
    @c(alternate = {"IsDeletable"}, value = "isDeletable")

    /* renamed from: s  reason: collision with root package name */
    public Boolean f32307s;
    @a
    @c(alternate = {"IsReorderable"}, value = "isReorderable")

    /* renamed from: t  reason: collision with root package name */
    public Boolean f32308t;
    @a
    @c(alternate = {"IsSealed"}, value = "isSealed")

    /* renamed from: u  reason: collision with root package name */
    public Boolean f32309u;
    @a
    @c(alternate = {"Lookup"}, value = "lookup")

    /* renamed from: v  reason: collision with root package name */
    public LookupColumn f32310v;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: w  reason: collision with root package name */
    public String f32311w;
    @a
    @c(alternate = {"Number"}, value = "number")

    /* renamed from: x  reason: collision with root package name */
    public NumberColumn f32312x;
    @a
    @c(alternate = {"PersonOrGroup"}, value = "personOrGroup")

    /* renamed from: y  reason: collision with root package name */
    public PersonOrGroupColumn f32313y;
    @a
    @c(alternate = {"PropagateChanges"}, value = "propagateChanges")

    /* renamed from: z  reason: collision with root package name */
    public Boolean f32314z;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
