package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ConditionalAccessPolicy extends Entity {
    @a
    @c(alternate = {"Conditions"}, value = "conditions")

    /* renamed from: d  reason: collision with root package name */
    public ConditionalAccessConditionSet f32423d;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f32424e;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: f  reason: collision with root package name */
    public String f32425f;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: g  reason: collision with root package name */
    public String f32426g;
    @a
    @c(alternate = {"GrantControls"}, value = "grantControls")

    /* renamed from: h  reason: collision with root package name */
    public ConditionalAccessGrantControls f32427h;
    @a
    @c(alternate = {"ModifiedDateTime"}, value = "modifiedDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f32428i;
    @a
    @c(alternate = {"SessionControls"}, value = "sessionControls")

    /* renamed from: j  reason: collision with root package name */
    public ConditionalAccessSessionControls f32429j;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: k  reason: collision with root package name */
    public ConditionalAccessPolicyState f32430k;
    @a
    @c(alternate = {"TemplateId"}, value = "templateId")

    /* renamed from: l  reason: collision with root package name */
    public String f32431l;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
