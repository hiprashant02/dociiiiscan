package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Simulation extends Entity {
    @a
    @c(alternate = {"Payload"}, value = "payload")
    public Payload A;
    @a
    @c(alternate = {"AttackTechnique"}, value = "attackTechnique")

    /* renamed from: d  reason: collision with root package name */
    public SimulationAttackTechnique f37150d;
    @a
    @c(alternate = {"AttackType"}, value = "attackType")

    /* renamed from: e  reason: collision with root package name */
    public SimulationAttackType f37151e;
    @a
    @c(alternate = {"AutomationId"}, value = "automationId")

    /* renamed from: f  reason: collision with root package name */
    public String f37152f;
    @a
    @c(alternate = {"CompletionDateTime"}, value = "completionDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f37153g;
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: h  reason: collision with root package name */
    public EmailIdentity f37154h;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f37155i;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: j  reason: collision with root package name */
    public String f37156j;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: k  reason: collision with root package name */
    public String f37157k;
    @a
    @c(alternate = {"DurationInDays"}, value = "durationInDays")

    /* renamed from: l  reason: collision with root package name */
    public Integer f37158l;
    @a
    @c(alternate = {"EndUserNotificationSetting"}, value = "endUserNotificationSetting")

    /* renamed from: m  reason: collision with root package name */
    public EndUserNotificationSetting f37159m;
    @a
    @c(alternate = {"ExcludedAccountTarget"}, value = "excludedAccountTarget")

    /* renamed from: n  reason: collision with root package name */
    public AccountTargetContent f37160n;
    @a
    @c(alternate = {"IncludedAccountTarget"}, value = "includedAccountTarget")

    /* renamed from: o  reason: collision with root package name */
    public AccountTargetContent f37161o;
    @a
    @c(alternate = {"IsAutomated"}, value = "isAutomated")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f37162p;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: q  reason: collision with root package name */
    public EmailIdentity f37163q;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: r  reason: collision with root package name */
    public OffsetDateTime f37164r;
    @a
    @c(alternate = {"LaunchDateTime"}, value = "launchDateTime")

    /* renamed from: s  reason: collision with root package name */
    public OffsetDateTime f37165s;
    @a
    @c(alternate = {"OAuthConsentAppDetail"}, value = "oAuthConsentAppDetail")

    /* renamed from: t  reason: collision with root package name */
    public OAuthConsentAppDetail f37166t;
    @a
    @c(alternate = {"PayloadDeliveryPlatform"}, value = "payloadDeliveryPlatform")

    /* renamed from: u  reason: collision with root package name */
    public PayloadDeliveryPlatform f37167u;
    @a
    @c(alternate = {"Report"}, value = "report")

    /* renamed from: v  reason: collision with root package name */
    public SimulationReport f37168v;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: w  reason: collision with root package name */
    public SimulationStatus f37169w;
    @a
    @c(alternate = {"TrainingSetting"}, value = "trainingSetting")

    /* renamed from: x  reason: collision with root package name */
    public TrainingSetting f37170x;
    @a
    @c(alternate = {"LandingPage"}, value = "landingPage")

    /* renamed from: y  reason: collision with root package name */
    public LandingPage f37171y;
    @a
    @c(alternate = {"LoginPage"}, value = "loginPage")

    /* renamed from: z  reason: collision with root package name */
    public LoginPage f37172z;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
