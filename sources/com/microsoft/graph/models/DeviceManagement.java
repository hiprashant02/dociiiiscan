package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.AuditEventCollectionPage;
import com.microsoft.graph.requests.ComplianceManagementPartnerCollectionPage;
import com.microsoft.graph.requests.DetectedAppCollectionPage;
import com.microsoft.graph.requests.DeviceAndAppManagementRoleAssignmentCollectionPage;
import com.microsoft.graph.requests.DeviceCategoryCollectionPage;
import com.microsoft.graph.requests.DeviceCompliancePolicyCollectionPage;
import com.microsoft.graph.requests.DeviceCompliancePolicySettingStateSummaryCollectionPage;
import com.microsoft.graph.requests.DeviceConfigurationCollectionPage;
import com.microsoft.graph.requests.DeviceEnrollmentConfigurationCollectionPage;
import com.microsoft.graph.requests.DeviceManagementExchangeConnectorCollectionPage;
import com.microsoft.graph.requests.DeviceManagementPartnerCollectionPage;
import com.microsoft.graph.requests.DeviceManagementTroubleshootingEventCollectionPage;
import com.microsoft.graph.requests.ImportedWindowsAutopilotDeviceIdentityCollectionPage;
import com.microsoft.graph.requests.IosUpdateDeviceStatusCollectionPage;
import com.microsoft.graph.requests.ManagedDeviceCollectionPage;
import com.microsoft.graph.requests.MobileAppTroubleshootingEventCollectionPage;
import com.microsoft.graph.requests.MobileThreatDefenseConnectorCollectionPage;
import com.microsoft.graph.requests.NotificationMessageTemplateCollectionPage;
import com.microsoft.graph.requests.RemoteAssistancePartnerCollectionPage;
import com.microsoft.graph.requests.ResourceOperationCollectionPage;
import com.microsoft.graph.requests.RoleDefinitionCollectionPage;
import com.microsoft.graph.requests.TelecomExpenseManagementPartnerCollectionPage;
import com.microsoft.graph.requests.TermsAndConditionsCollectionPage;
import com.microsoft.graph.requests.UserExperienceAnalyticsAppHealthAppPerformanceByAppVersionDetailsCollectionPage;
import com.microsoft.graph.requests.UserExperienceAnalyticsAppHealthAppPerformanceByAppVersionDeviceIdCollectionPage;
import com.microsoft.graph.requests.UserExperienceAnalyticsAppHealthAppPerformanceByOSVersionCollectionPage;
import com.microsoft.graph.requests.UserExperienceAnalyticsAppHealthApplicationPerformanceCollectionPage;
import com.microsoft.graph.requests.UserExperienceAnalyticsAppHealthDeviceModelPerformanceCollectionPage;
import com.microsoft.graph.requests.UserExperienceAnalyticsAppHealthDevicePerformanceCollectionPage;
import com.microsoft.graph.requests.UserExperienceAnalyticsAppHealthDevicePerformanceDetailsCollectionPage;
import com.microsoft.graph.requests.UserExperienceAnalyticsAppHealthOSVersionPerformanceCollectionPage;
import com.microsoft.graph.requests.UserExperienceAnalyticsBaselineCollectionPage;
import com.microsoft.graph.requests.UserExperienceAnalyticsCategoryCollectionPage;
import com.microsoft.graph.requests.UserExperienceAnalyticsDevicePerformanceCollectionPage;
import com.microsoft.graph.requests.UserExperienceAnalyticsDeviceScoresCollectionPage;
import com.microsoft.graph.requests.UserExperienceAnalyticsDeviceStartupHistoryCollectionPage;
import com.microsoft.graph.requests.UserExperienceAnalyticsDeviceStartupProcessCollectionPage;
import com.microsoft.graph.requests.UserExperienceAnalyticsDeviceStartupProcessPerformanceCollectionPage;
import com.microsoft.graph.requests.UserExperienceAnalyticsMetricHistoryCollectionPage;
import com.microsoft.graph.requests.UserExperienceAnalyticsModelScoresCollectionPage;
import com.microsoft.graph.requests.UserExperienceAnalyticsScoreHistoryCollectionPage;
import com.microsoft.graph.requests.UserExperienceAnalyticsWorkFromAnywhereMetricCollectionPage;
import com.microsoft.graph.requests.UserExperienceAnalyticsWorkFromAnywhereModelPerformanceCollectionPage;
import com.microsoft.graph.requests.WindowsAutopilotDeviceIdentityCollectionPage;
import com.microsoft.graph.requests.WindowsInformationProtectionAppLearningSummaryCollectionPage;
import com.microsoft.graph.requests.WindowsInformationProtectionNetworkLearningSummaryCollectionPage;
import com.microsoft.graph.requests.WindowsMalwareInformationCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceManagement extends Entity {
    @a
    @c(alternate = {"MobileThreatDefenseConnectors"}, value = "mobileThreatDefenseConnectors")
    public MobileThreatDefenseConnectorCollectionPage A;
    @a
    @c(alternate = {"ApplePushNotificationCertificate"}, value = "applePushNotificationCertificate")
    public ApplePushNotificationCertificate B;
    @a
    @c(alternate = {"DetectedApps"}, value = "detectedApps")
    public DetectedAppCollectionPage C;
    @a
    @c(alternate = {"ManagedDeviceOverview"}, value = "managedDeviceOverview")
    public ManagedDeviceOverview D;
    @a
    @c(alternate = {"ManagedDevices"}, value = "managedDevices")
    public ManagedDeviceCollectionPage E;
    @a
    @c(alternate = {"MobileAppTroubleshootingEvents"}, value = "mobileAppTroubleshootingEvents")
    public MobileAppTroubleshootingEventCollectionPage F;
    @a
    @c(alternate = {"UserExperienceAnalyticsAppHealthApplicationPerformance"}, value = "userExperienceAnalyticsAppHealthApplicationPerformance")
    public UserExperienceAnalyticsAppHealthApplicationPerformanceCollectionPage G;
    @a
    @c(alternate = {"UserExperienceAnalyticsAppHealthApplicationPerformanceByAppVersionDetails"}, value = "userExperienceAnalyticsAppHealthApplicationPerformanceByAppVersionDetails")
    public UserExperienceAnalyticsAppHealthAppPerformanceByAppVersionDetailsCollectionPage H;
    @a
    @c(alternate = {"UserExperienceAnalyticsAppHealthApplicationPerformanceByAppVersionDeviceId"}, value = "userExperienceAnalyticsAppHealthApplicationPerformanceByAppVersionDeviceId")
    public UserExperienceAnalyticsAppHealthAppPerformanceByAppVersionDeviceIdCollectionPage I;
    @a
    @c(alternate = {"UserExperienceAnalyticsAppHealthApplicationPerformanceByOSVersion"}, value = "userExperienceAnalyticsAppHealthApplicationPerformanceByOSVersion")
    public UserExperienceAnalyticsAppHealthAppPerformanceByOSVersionCollectionPage J;
    @a
    @c(alternate = {"UserExperienceAnalyticsAppHealthDeviceModelPerformance"}, value = "userExperienceAnalyticsAppHealthDeviceModelPerformance")
    public UserExperienceAnalyticsAppHealthDeviceModelPerformanceCollectionPage K;
    @a
    @c(alternate = {"UserExperienceAnalyticsAppHealthDevicePerformance"}, value = "userExperienceAnalyticsAppHealthDevicePerformance")
    public UserExperienceAnalyticsAppHealthDevicePerformanceCollectionPage L;
    @a
    @c(alternate = {"UserExperienceAnalyticsAppHealthDevicePerformanceDetails"}, value = "userExperienceAnalyticsAppHealthDevicePerformanceDetails")
    public UserExperienceAnalyticsAppHealthDevicePerformanceDetailsCollectionPage M;
    @a
    @c(alternate = {"UserExperienceAnalyticsAppHealthOSVersionPerformance"}, value = "userExperienceAnalyticsAppHealthOSVersionPerformance")
    public UserExperienceAnalyticsAppHealthOSVersionPerformanceCollectionPage N;
    @a
    @c(alternate = {"UserExperienceAnalyticsAppHealthOverview"}, value = "userExperienceAnalyticsAppHealthOverview")
    public UserExperienceAnalyticsCategory O;
    @a
    @c(alternate = {"UserExperienceAnalyticsBaselines"}, value = "userExperienceAnalyticsBaselines")
    public UserExperienceAnalyticsBaselineCollectionPage P;
    @a
    @c(alternate = {"UserExperienceAnalyticsCategories"}, value = "userExperienceAnalyticsCategories")
    public UserExperienceAnalyticsCategoryCollectionPage Q;
    @a
    @c(alternate = {"UserExperienceAnalyticsDevicePerformance"}, value = "userExperienceAnalyticsDevicePerformance")
    public UserExperienceAnalyticsDevicePerformanceCollectionPage R;
    @a
    @c(alternate = {"UserExperienceAnalyticsDeviceScores"}, value = "userExperienceAnalyticsDeviceScores")
    public UserExperienceAnalyticsDeviceScoresCollectionPage S;
    @a
    @c(alternate = {"UserExperienceAnalyticsDeviceStartupHistory"}, value = "userExperienceAnalyticsDeviceStartupHistory")
    public UserExperienceAnalyticsDeviceStartupHistoryCollectionPage T;
    @a
    @c(alternate = {"UserExperienceAnalyticsDeviceStartupProcesses"}, value = "userExperienceAnalyticsDeviceStartupProcesses")
    public UserExperienceAnalyticsDeviceStartupProcessCollectionPage U;
    @a
    @c(alternate = {"UserExperienceAnalyticsDeviceStartupProcessPerformance"}, value = "userExperienceAnalyticsDeviceStartupProcessPerformance")
    public UserExperienceAnalyticsDeviceStartupProcessPerformanceCollectionPage V;
    @a
    @c(alternate = {"UserExperienceAnalyticsMetricHistory"}, value = "userExperienceAnalyticsMetricHistory")
    public UserExperienceAnalyticsMetricHistoryCollectionPage W;
    @a
    @c(alternate = {"UserExperienceAnalyticsModelScores"}, value = "userExperienceAnalyticsModelScores")
    public UserExperienceAnalyticsModelScoresCollectionPage X;
    @a
    @c(alternate = {"UserExperienceAnalyticsOverview"}, value = "userExperienceAnalyticsOverview")
    public UserExperienceAnalyticsOverview Y;
    @a
    @c(alternate = {"UserExperienceAnalyticsScoreHistory"}, value = "userExperienceAnalyticsScoreHistory")
    public UserExperienceAnalyticsScoreHistoryCollectionPage Z;
    @a
    @c(alternate = {"UserExperienceAnalyticsWorkFromAnywhereHardwareReadinessMetric"}, value = "userExperienceAnalyticsWorkFromAnywhereHardwareReadinessMetric")

    /* renamed from: a0  reason: collision with root package name */
    public UserExperienceAnalyticsWorkFromAnywhereHardwareReadinessMetric f33137a0;
    @a
    @c(alternate = {"UserExperienceAnalyticsWorkFromAnywhereMetrics"}, value = "userExperienceAnalyticsWorkFromAnywhereMetrics")

    /* renamed from: b0  reason: collision with root package name */
    public UserExperienceAnalyticsWorkFromAnywhereMetricCollectionPage f33138b0;
    @a
    @c(alternate = {"UserExperienceAnalyticsWorkFromAnywhereModelPerformance"}, value = "userExperienceAnalyticsWorkFromAnywhereModelPerformance")

    /* renamed from: c0  reason: collision with root package name */
    public UserExperienceAnalyticsWorkFromAnywhereModelPerformanceCollectionPage f33139c0;
    @a
    @c(alternate = {"IntuneAccountId"}, value = "intuneAccountId")

    /* renamed from: d  reason: collision with root package name */
    public UUID f33140d;
    @a
    @c(alternate = {"WindowsMalwareInformation"}, value = "windowsMalwareInformation")

    /* renamed from: d0  reason: collision with root package name */
    public WindowsMalwareInformationCollectionPage f33141d0;
    @a
    @c(alternate = {"Settings"}, value = "settings")

    /* renamed from: e  reason: collision with root package name */
    public DeviceManagementSettings f33142e;
    @a
    @c(alternate = {"ImportedWindowsAutopilotDeviceIdentities"}, value = "importedWindowsAutopilotDeviceIdentities")

    /* renamed from: e0  reason: collision with root package name */
    public ImportedWindowsAutopilotDeviceIdentityCollectionPage f33143e0;
    @a
    @c(alternate = {"IntuneBrand"}, value = "intuneBrand")

    /* renamed from: f  reason: collision with root package name */
    public IntuneBrand f33144f;
    @a
    @c(alternate = {"WindowsAutopilotDeviceIdentities"}, value = "windowsAutopilotDeviceIdentities")

    /* renamed from: f0  reason: collision with root package name */
    public WindowsAutopilotDeviceIdentityCollectionPage f33145f0;
    @a
    @c(alternate = {"DeviceProtectionOverview"}, value = "deviceProtectionOverview")

    /* renamed from: g  reason: collision with root package name */
    public DeviceProtectionOverview f33146g;
    @a
    @c(alternate = {"NotificationMessageTemplates"}, value = "notificationMessageTemplates")

    /* renamed from: g0  reason: collision with root package name */
    public NotificationMessageTemplateCollectionPage f33147g0;
    @a
    @c(alternate = {"SubscriptionState"}, value = "subscriptionState")

    /* renamed from: h  reason: collision with root package name */
    public DeviceManagementSubscriptionState f33148h;
    @a
    @c(alternate = {"ResourceOperations"}, value = "resourceOperations")

    /* renamed from: h0  reason: collision with root package name */
    public ResourceOperationCollectionPage f33149h0;
    @a
    @c(alternate = {"UserExperienceAnalyticsSettings"}, value = "userExperienceAnalyticsSettings")

    /* renamed from: i  reason: collision with root package name */
    public UserExperienceAnalyticsSettings f33150i;
    @a
    @c(alternate = {"RoleAssignments"}, value = "roleAssignments")

    /* renamed from: i0  reason: collision with root package name */
    public DeviceAndAppManagementRoleAssignmentCollectionPage f33151i0;
    @a
    @c(alternate = {"WindowsMalwareOverview"}, value = "windowsMalwareOverview")

    /* renamed from: j  reason: collision with root package name */
    public WindowsMalwareOverview f33152j;
    @a
    @c(alternate = {"RoleDefinitions"}, value = "roleDefinitions")

    /* renamed from: j0  reason: collision with root package name */
    public RoleDefinitionCollectionPage f33153j0;
    @a
    @c(alternate = {"AuditEvents"}, value = "auditEvents")

    /* renamed from: k  reason: collision with root package name */
    public AuditEventCollectionPage f33154k;
    @a
    @c(alternate = {"RemoteAssistancePartners"}, value = "remoteAssistancePartners")

    /* renamed from: k0  reason: collision with root package name */
    public RemoteAssistancePartnerCollectionPage f33155k0;
    @a
    @c(alternate = {"VirtualEndpoint"}, value = "virtualEndpoint")

    /* renamed from: l  reason: collision with root package name */
    public VirtualEndpoint f33156l;
    @a
    @c(alternate = {"Reports"}, value = "reports")

    /* renamed from: l0  reason: collision with root package name */
    public DeviceManagementReports f33157l0;
    @a
    @c(alternate = {"TermsAndConditions"}, value = "termsAndConditions")

    /* renamed from: m  reason: collision with root package name */
    public TermsAndConditionsCollectionPage f33158m;
    @a
    @c(alternate = {"TelecomExpenseManagementPartners"}, value = "telecomExpenseManagementPartners")

    /* renamed from: m0  reason: collision with root package name */
    public TelecomExpenseManagementPartnerCollectionPage f33159m0;
    @a
    @c(alternate = {"DeviceCompliancePolicies"}, value = "deviceCompliancePolicies")

    /* renamed from: n  reason: collision with root package name */
    public DeviceCompliancePolicyCollectionPage f33160n;
    @a
    @c(alternate = {"TroubleshootingEvents"}, value = "troubleshootingEvents")

    /* renamed from: n0  reason: collision with root package name */
    public DeviceManagementTroubleshootingEventCollectionPage f33161n0;
    @a
    @c(alternate = {"DeviceCompliancePolicyDeviceStateSummary"}, value = "deviceCompliancePolicyDeviceStateSummary")

    /* renamed from: o  reason: collision with root package name */
    public DeviceCompliancePolicyDeviceStateSummary f33162o;
    @a
    @c(alternate = {"WindowsInformationProtectionAppLearningSummaries"}, value = "windowsInformationProtectionAppLearningSummaries")

    /* renamed from: o0  reason: collision with root package name */
    public WindowsInformationProtectionAppLearningSummaryCollectionPage f33163o0;
    @a
    @c(alternate = {"DeviceCompliancePolicySettingStateSummaries"}, value = "deviceCompliancePolicySettingStateSummaries")

    /* renamed from: p  reason: collision with root package name */
    public DeviceCompliancePolicySettingStateSummaryCollectionPage f33164p;
    @a
    @c(alternate = {"WindowsInformationProtectionNetworkLearningSummaries"}, value = "windowsInformationProtectionNetworkLearningSummaries")

    /* renamed from: p0  reason: collision with root package name */
    public WindowsInformationProtectionNetworkLearningSummaryCollectionPage f33165p0;
    @a
    @c(alternate = {"DeviceConfigurationDeviceStateSummaries"}, value = "deviceConfigurationDeviceStateSummaries")

    /* renamed from: q  reason: collision with root package name */
    public DeviceConfigurationDeviceStateSummary f33166q;
    @a
    @c(alternate = {"DeviceConfigurations"}, value = "deviceConfigurations")

    /* renamed from: r  reason: collision with root package name */
    public DeviceConfigurationCollectionPage f33167r;
    @a
    @c(alternate = {"IosUpdateStatuses"}, value = "iosUpdateStatuses")

    /* renamed from: s  reason: collision with root package name */
    public IosUpdateDeviceStatusCollectionPage f33168s;
    @a
    @c(alternate = {"SoftwareUpdateStatusSummary"}, value = "softwareUpdateStatusSummary")

    /* renamed from: t  reason: collision with root package name */
    public SoftwareUpdateStatusSummary f33169t;
    @a
    @c(alternate = {"ComplianceManagementPartners"}, value = "complianceManagementPartners")

    /* renamed from: u  reason: collision with root package name */
    public ComplianceManagementPartnerCollectionPage f33170u;
    @a
    @c(alternate = {"ConditionalAccessSettings"}, value = "conditionalAccessSettings")

    /* renamed from: v  reason: collision with root package name */
    public OnPremisesConditionalAccessSettings f33171v;
    @a
    @c(alternate = {"DeviceCategories"}, value = "deviceCategories")

    /* renamed from: w  reason: collision with root package name */
    public DeviceCategoryCollectionPage f33172w;
    @a
    @c(alternate = {"DeviceEnrollmentConfigurations"}, value = "deviceEnrollmentConfigurations")

    /* renamed from: x  reason: collision with root package name */
    public DeviceEnrollmentConfigurationCollectionPage f33173x;
    @a
    @c(alternate = {"DeviceManagementPartners"}, value = "deviceManagementPartners")

    /* renamed from: y  reason: collision with root package name */
    public DeviceManagementPartnerCollectionPage f33174y;
    @a
    @c(alternate = {"ExchangeConnectors"}, value = "exchangeConnectors")

    /* renamed from: z  reason: collision with root package name */
    public DeviceManagementExchangeConnectorCollectionPage f33175z;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("auditEvents")) {
            this.f33154k = (AuditEventCollectionPage) g0Var.b(kVar.s("auditEvents"), AuditEventCollectionPage.class);
        }
        if (kVar.v("termsAndConditions")) {
            this.f33158m = (TermsAndConditionsCollectionPage) g0Var.b(kVar.s("termsAndConditions"), TermsAndConditionsCollectionPage.class);
        }
        if (kVar.v("deviceCompliancePolicies")) {
            this.f33160n = (DeviceCompliancePolicyCollectionPage) g0Var.b(kVar.s("deviceCompliancePolicies"), DeviceCompliancePolicyCollectionPage.class);
        }
        if (kVar.v("deviceCompliancePolicySettingStateSummaries")) {
            this.f33164p = (DeviceCompliancePolicySettingStateSummaryCollectionPage) g0Var.b(kVar.s("deviceCompliancePolicySettingStateSummaries"), DeviceCompliancePolicySettingStateSummaryCollectionPage.class);
        }
        if (kVar.v("deviceConfigurations")) {
            this.f33167r = (DeviceConfigurationCollectionPage) g0Var.b(kVar.s("deviceConfigurations"), DeviceConfigurationCollectionPage.class);
        }
        if (kVar.v("iosUpdateStatuses")) {
            this.f33168s = (IosUpdateDeviceStatusCollectionPage) g0Var.b(kVar.s("iosUpdateStatuses"), IosUpdateDeviceStatusCollectionPage.class);
        }
        if (kVar.v("complianceManagementPartners")) {
            this.f33170u = (ComplianceManagementPartnerCollectionPage) g0Var.b(kVar.s("complianceManagementPartners"), ComplianceManagementPartnerCollectionPage.class);
        }
        if (kVar.v("deviceCategories")) {
            this.f33172w = (DeviceCategoryCollectionPage) g0Var.b(kVar.s("deviceCategories"), DeviceCategoryCollectionPage.class);
        }
        if (kVar.v("deviceEnrollmentConfigurations")) {
            this.f33173x = (DeviceEnrollmentConfigurationCollectionPage) g0Var.b(kVar.s("deviceEnrollmentConfigurations"), DeviceEnrollmentConfigurationCollectionPage.class);
        }
        if (kVar.v("deviceManagementPartners")) {
            this.f33174y = (DeviceManagementPartnerCollectionPage) g0Var.b(kVar.s("deviceManagementPartners"), DeviceManagementPartnerCollectionPage.class);
        }
        if (kVar.v("exchangeConnectors")) {
            this.f33175z = (DeviceManagementExchangeConnectorCollectionPage) g0Var.b(kVar.s("exchangeConnectors"), DeviceManagementExchangeConnectorCollectionPage.class);
        }
        if (kVar.v("mobileThreatDefenseConnectors")) {
            this.A = (MobileThreatDefenseConnectorCollectionPage) g0Var.b(kVar.s("mobileThreatDefenseConnectors"), MobileThreatDefenseConnectorCollectionPage.class);
        }
        if (kVar.v("detectedApps")) {
            this.C = (DetectedAppCollectionPage) g0Var.b(kVar.s("detectedApps"), DetectedAppCollectionPage.class);
        }
        if (kVar.v("managedDevices")) {
            this.E = (ManagedDeviceCollectionPage) g0Var.b(kVar.s("managedDevices"), ManagedDeviceCollectionPage.class);
        }
        if (kVar.v("mobileAppTroubleshootingEvents")) {
            this.F = (MobileAppTroubleshootingEventCollectionPage) g0Var.b(kVar.s("mobileAppTroubleshootingEvents"), MobileAppTroubleshootingEventCollectionPage.class);
        }
        if (kVar.v("userExperienceAnalyticsAppHealthApplicationPerformance")) {
            this.G = (UserExperienceAnalyticsAppHealthApplicationPerformanceCollectionPage) g0Var.b(kVar.s("userExperienceAnalyticsAppHealthApplicationPerformance"), UserExperienceAnalyticsAppHealthApplicationPerformanceCollectionPage.class);
        }
        if (kVar.v("userExperienceAnalyticsAppHealthApplicationPerformanceByAppVersionDetails")) {
            this.H = (UserExperienceAnalyticsAppHealthAppPerformanceByAppVersionDetailsCollectionPage) g0Var.b(kVar.s("userExperienceAnalyticsAppHealthApplicationPerformanceByAppVersionDetails"), UserExperienceAnalyticsAppHealthAppPerformanceByAppVersionDetailsCollectionPage.class);
        }
        if (kVar.v("userExperienceAnalyticsAppHealthApplicationPerformanceByAppVersionDeviceId")) {
            this.I = (UserExperienceAnalyticsAppHealthAppPerformanceByAppVersionDeviceIdCollectionPage) g0Var.b(kVar.s("userExperienceAnalyticsAppHealthApplicationPerformanceByAppVersionDeviceId"), UserExperienceAnalyticsAppHealthAppPerformanceByAppVersionDeviceIdCollectionPage.class);
        }
        if (kVar.v("userExperienceAnalyticsAppHealthApplicationPerformanceByOSVersion")) {
            this.J = (UserExperienceAnalyticsAppHealthAppPerformanceByOSVersionCollectionPage) g0Var.b(kVar.s("userExperienceAnalyticsAppHealthApplicationPerformanceByOSVersion"), UserExperienceAnalyticsAppHealthAppPerformanceByOSVersionCollectionPage.class);
        }
        if (kVar.v("userExperienceAnalyticsAppHealthDeviceModelPerformance")) {
            this.K = (UserExperienceAnalyticsAppHealthDeviceModelPerformanceCollectionPage) g0Var.b(kVar.s("userExperienceAnalyticsAppHealthDeviceModelPerformance"), UserExperienceAnalyticsAppHealthDeviceModelPerformanceCollectionPage.class);
        }
        if (kVar.v("userExperienceAnalyticsAppHealthDevicePerformance")) {
            this.L = (UserExperienceAnalyticsAppHealthDevicePerformanceCollectionPage) g0Var.b(kVar.s("userExperienceAnalyticsAppHealthDevicePerformance"), UserExperienceAnalyticsAppHealthDevicePerformanceCollectionPage.class);
        }
        if (kVar.v("userExperienceAnalyticsAppHealthDevicePerformanceDetails")) {
            this.M = (UserExperienceAnalyticsAppHealthDevicePerformanceDetailsCollectionPage) g0Var.b(kVar.s("userExperienceAnalyticsAppHealthDevicePerformanceDetails"), UserExperienceAnalyticsAppHealthDevicePerformanceDetailsCollectionPage.class);
        }
        if (kVar.v("userExperienceAnalyticsAppHealthOSVersionPerformance")) {
            this.N = (UserExperienceAnalyticsAppHealthOSVersionPerformanceCollectionPage) g0Var.b(kVar.s("userExperienceAnalyticsAppHealthOSVersionPerformance"), UserExperienceAnalyticsAppHealthOSVersionPerformanceCollectionPage.class);
        }
        if (kVar.v("userExperienceAnalyticsBaselines")) {
            this.P = (UserExperienceAnalyticsBaselineCollectionPage) g0Var.b(kVar.s("userExperienceAnalyticsBaselines"), UserExperienceAnalyticsBaselineCollectionPage.class);
        }
        if (kVar.v("userExperienceAnalyticsCategories")) {
            this.Q = (UserExperienceAnalyticsCategoryCollectionPage) g0Var.b(kVar.s("userExperienceAnalyticsCategories"), UserExperienceAnalyticsCategoryCollectionPage.class);
        }
        if (kVar.v("userExperienceAnalyticsDevicePerformance")) {
            this.R = (UserExperienceAnalyticsDevicePerformanceCollectionPage) g0Var.b(kVar.s("userExperienceAnalyticsDevicePerformance"), UserExperienceAnalyticsDevicePerformanceCollectionPage.class);
        }
        if (kVar.v("userExperienceAnalyticsDeviceScores")) {
            this.S = (UserExperienceAnalyticsDeviceScoresCollectionPage) g0Var.b(kVar.s("userExperienceAnalyticsDeviceScores"), UserExperienceAnalyticsDeviceScoresCollectionPage.class);
        }
        if (kVar.v("userExperienceAnalyticsDeviceStartupHistory")) {
            this.T = (UserExperienceAnalyticsDeviceStartupHistoryCollectionPage) g0Var.b(kVar.s("userExperienceAnalyticsDeviceStartupHistory"), UserExperienceAnalyticsDeviceStartupHistoryCollectionPage.class);
        }
        if (kVar.v("userExperienceAnalyticsDeviceStartupProcesses")) {
            this.U = (UserExperienceAnalyticsDeviceStartupProcessCollectionPage) g0Var.b(kVar.s("userExperienceAnalyticsDeviceStartupProcesses"), UserExperienceAnalyticsDeviceStartupProcessCollectionPage.class);
        }
        if (kVar.v("userExperienceAnalyticsDeviceStartupProcessPerformance")) {
            this.V = (UserExperienceAnalyticsDeviceStartupProcessPerformanceCollectionPage) g0Var.b(kVar.s("userExperienceAnalyticsDeviceStartupProcessPerformance"), UserExperienceAnalyticsDeviceStartupProcessPerformanceCollectionPage.class);
        }
        if (kVar.v("userExperienceAnalyticsMetricHistory")) {
            this.W = (UserExperienceAnalyticsMetricHistoryCollectionPage) g0Var.b(kVar.s("userExperienceAnalyticsMetricHistory"), UserExperienceAnalyticsMetricHistoryCollectionPage.class);
        }
        if (kVar.v("userExperienceAnalyticsModelScores")) {
            this.X = (UserExperienceAnalyticsModelScoresCollectionPage) g0Var.b(kVar.s("userExperienceAnalyticsModelScores"), UserExperienceAnalyticsModelScoresCollectionPage.class);
        }
        if (kVar.v("userExperienceAnalyticsScoreHistory")) {
            this.Z = (UserExperienceAnalyticsScoreHistoryCollectionPage) g0Var.b(kVar.s("userExperienceAnalyticsScoreHistory"), UserExperienceAnalyticsScoreHistoryCollectionPage.class);
        }
        if (kVar.v("userExperienceAnalyticsWorkFromAnywhereMetrics")) {
            this.f33138b0 = (UserExperienceAnalyticsWorkFromAnywhereMetricCollectionPage) g0Var.b(kVar.s("userExperienceAnalyticsWorkFromAnywhereMetrics"), UserExperienceAnalyticsWorkFromAnywhereMetricCollectionPage.class);
        }
        if (kVar.v("userExperienceAnalyticsWorkFromAnywhereModelPerformance")) {
            this.f33139c0 = (UserExperienceAnalyticsWorkFromAnywhereModelPerformanceCollectionPage) g0Var.b(kVar.s("userExperienceAnalyticsWorkFromAnywhereModelPerformance"), UserExperienceAnalyticsWorkFromAnywhereModelPerformanceCollectionPage.class);
        }
        if (kVar.v("windowsMalwareInformation")) {
            this.f33141d0 = (WindowsMalwareInformationCollectionPage) g0Var.b(kVar.s("windowsMalwareInformation"), WindowsMalwareInformationCollectionPage.class);
        }
        if (kVar.v("importedWindowsAutopilotDeviceIdentities")) {
            this.f33143e0 = (ImportedWindowsAutopilotDeviceIdentityCollectionPage) g0Var.b(kVar.s("importedWindowsAutopilotDeviceIdentities"), ImportedWindowsAutopilotDeviceIdentityCollectionPage.class);
        }
        if (kVar.v("windowsAutopilotDeviceIdentities")) {
            this.f33145f0 = (WindowsAutopilotDeviceIdentityCollectionPage) g0Var.b(kVar.s("windowsAutopilotDeviceIdentities"), WindowsAutopilotDeviceIdentityCollectionPage.class);
        }
        if (kVar.v("notificationMessageTemplates")) {
            this.f33147g0 = (NotificationMessageTemplateCollectionPage) g0Var.b(kVar.s("notificationMessageTemplates"), NotificationMessageTemplateCollectionPage.class);
        }
        if (kVar.v("resourceOperations")) {
            this.f33149h0 = (ResourceOperationCollectionPage) g0Var.b(kVar.s("resourceOperations"), ResourceOperationCollectionPage.class);
        }
        if (kVar.v("roleAssignments")) {
            this.f33151i0 = (DeviceAndAppManagementRoleAssignmentCollectionPage) g0Var.b(kVar.s("roleAssignments"), DeviceAndAppManagementRoleAssignmentCollectionPage.class);
        }
        if (kVar.v("roleDefinitions")) {
            this.f33153j0 = (RoleDefinitionCollectionPage) g0Var.b(kVar.s("roleDefinitions"), RoleDefinitionCollectionPage.class);
        }
        if (kVar.v("remoteAssistancePartners")) {
            this.f33155k0 = (RemoteAssistancePartnerCollectionPage) g0Var.b(kVar.s("remoteAssistancePartners"), RemoteAssistancePartnerCollectionPage.class);
        }
        if (kVar.v("telecomExpenseManagementPartners")) {
            this.f33159m0 = (TelecomExpenseManagementPartnerCollectionPage) g0Var.b(kVar.s("telecomExpenseManagementPartners"), TelecomExpenseManagementPartnerCollectionPage.class);
        }
        if (kVar.v("troubleshootingEvents")) {
            this.f33161n0 = (DeviceManagementTroubleshootingEventCollectionPage) g0Var.b(kVar.s("troubleshootingEvents"), DeviceManagementTroubleshootingEventCollectionPage.class);
        }
        if (kVar.v("windowsInformationProtectionAppLearningSummaries")) {
            this.f33163o0 = (WindowsInformationProtectionAppLearningSummaryCollectionPage) g0Var.b(kVar.s("windowsInformationProtectionAppLearningSummaries"), WindowsInformationProtectionAppLearningSummaryCollectionPage.class);
        }
        if (kVar.v("windowsInformationProtectionNetworkLearningSummaries")) {
            this.f33165p0 = (WindowsInformationProtectionNetworkLearningSummaryCollectionPage) g0Var.b(kVar.s("windowsInformationProtectionNetworkLearningSummaries"), WindowsInformationProtectionNetworkLearningSummaryCollectionPage.class);
        }
    }
}
