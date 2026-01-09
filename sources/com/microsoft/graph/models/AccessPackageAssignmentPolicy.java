package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.AccessPackageQuestionCollectionPage;
import com.microsoft.graph.requests.CustomExtensionStageSettingCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackageAssignmentPolicy extends Entity {
    @a
    @c(alternate = {"AllowedTargetScope"}, value = "allowedTargetScope")

    /* renamed from: d  reason: collision with root package name */
    public AllowedTargetScope f30770d;
    @a
    @c(alternate = {"AutomaticRequestSettings"}, value = "automaticRequestSettings")

    /* renamed from: e  reason: collision with root package name */
    public AccessPackageAutomaticRequestSettings f30771e;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f30772f;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: g  reason: collision with root package name */
    public String f30773g;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: h  reason: collision with root package name */
    public String f30774h;
    @a
    @c(alternate = {"Expiration"}, value = "expiration")

    /* renamed from: i  reason: collision with root package name */
    public ExpirationPattern f30775i;
    @a
    @c(alternate = {"ModifiedDateTime"}, value = "modifiedDateTime")

    /* renamed from: j  reason: collision with root package name */
    public OffsetDateTime f30776j;
    @a
    @c(alternate = {"RequestApprovalSettings"}, value = "requestApprovalSettings")

    /* renamed from: k  reason: collision with root package name */
    public AccessPackageAssignmentApprovalSettings f30777k;
    @a
    @c(alternate = {"RequestorSettings"}, value = "requestorSettings")

    /* renamed from: l  reason: collision with root package name */
    public AccessPackageAssignmentRequestorSettings f30778l;
    @a
    @c(alternate = {"ReviewSettings"}, value = "reviewSettings")

    /* renamed from: m  reason: collision with root package name */
    public AccessPackageAssignmentReviewSettings f30779m;
    @a
    @c(alternate = {"SpecificAllowedTargets"}, value = "specificAllowedTargets")

    /* renamed from: n  reason: collision with root package name */
    public java.util.List<SubjectSet> f30780n;
    @a
    @c(alternate = {"AccessPackage"}, value = "accessPackage")

    /* renamed from: o  reason: collision with root package name */
    public AccessPackage f30781o;
    @a
    @c(alternate = {"Catalog"}, value = "catalog")

    /* renamed from: p  reason: collision with root package name */
    public AccessPackageCatalog f30782p;
    @a
    @c(alternate = {"CustomExtensionStageSettings"}, value = "customExtensionStageSettings")

    /* renamed from: q  reason: collision with root package name */
    public CustomExtensionStageSettingCollectionPage f30783q;
    @a
    @c(alternate = {"Questions"}, value = "questions")

    /* renamed from: r  reason: collision with root package name */
    public AccessPackageQuestionCollectionPage f30784r;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("customExtensionStageSettings")) {
            this.f30783q = (CustomExtensionStageSettingCollectionPage) g0Var.b(kVar.s("customExtensionStageSettings"), CustomExtensionStageSettingCollectionPage.class);
        }
        if (kVar.v("questions")) {
            this.f30784r = (AccessPackageQuestionCollectionPage) g0Var.b(kVar.s("questions"), AccessPackageQuestionCollectionPage.class);
        }
    }
}
