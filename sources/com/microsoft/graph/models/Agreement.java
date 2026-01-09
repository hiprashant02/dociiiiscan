package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.AgreementAcceptanceCollectionPage;
import com.microsoft.graph.requests.AgreementFileLocalizationCollectionPage;
import com.microsoft.graph.serializer.g0;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Agreement extends Entity {
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f31095d;
    @a
    @c(alternate = {"IsPerDeviceAcceptanceRequired"}, value = "isPerDeviceAcceptanceRequired")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f31096e;
    @a
    @c(alternate = {"IsViewingBeforeAcceptanceRequired"}, value = "isViewingBeforeAcceptanceRequired")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f31097f;
    @a
    @c(alternate = {"TermsExpiration"}, value = "termsExpiration")

    /* renamed from: g  reason: collision with root package name */
    public TermsExpiration f31098g;
    @a
    @c(alternate = {"UserReacceptRequiredFrequency"}, value = "userReacceptRequiredFrequency")

    /* renamed from: h  reason: collision with root package name */
    public Duration f31099h;
    @a
    @c(alternate = {"Acceptances"}, value = "acceptances")

    /* renamed from: i  reason: collision with root package name */
    public AgreementAcceptanceCollectionPage f31100i;
    @a
    @c(alternate = {"File"}, value = "file")

    /* renamed from: j  reason: collision with root package name */
    public AgreementFile f31101j;
    @a
    @c(alternate = {"Files"}, value = "files")

    /* renamed from: k  reason: collision with root package name */
    public AgreementFileLocalizationCollectionPage f31102k;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("acceptances")) {
            this.f31100i = (AgreementAcceptanceCollectionPage) g0Var.b(kVar.s("acceptances"), AgreementAcceptanceCollectionPage.class);
        }
        if (kVar.v("files")) {
            this.f31102k = (AgreementFileLocalizationCollectionPage) g0Var.b(kVar.s("files"), AgreementFileLocalizationCollectionPage.class);
        }
    }
}
