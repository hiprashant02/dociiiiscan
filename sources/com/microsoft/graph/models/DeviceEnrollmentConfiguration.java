package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.EnrollmentConfigurationAssignmentCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceEnrollmentConfiguration extends Entity {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f33039d;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f33040e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f33041f;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f33042g;
    @a
    @c(alternate = {"Priority"}, value = "priority")

    /* renamed from: h  reason: collision with root package name */
    public Integer f33043h;
    @a
    @c(alternate = {"Version"}, value = "version")

    /* renamed from: i  reason: collision with root package name */
    public Integer f33044i;
    @a
    @c(alternate = {"Assignments"}, value = "assignments")

    /* renamed from: j  reason: collision with root package name */
    public EnrollmentConfigurationAssignmentCollectionPage f33045j;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("assignments")) {
            this.f33045j = (EnrollmentConfigurationAssignmentCollectionPage) g0Var.b(kVar.s("assignments"), EnrollmentConfigurationAssignmentCollectionPage.class);
        }
    }
}
