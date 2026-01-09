package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.EnumSet;
import jg.b;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WindowsUpdateForBusinessConfiguration extends DeviceConfiguration {
    @a
    @c(alternate = {"FeatureUpdatesDeferralPeriodInDays"}, value = "featureUpdatesDeferralPeriodInDays")
    public Integer A;
    @a
    @c(alternate = {"FeatureUpdatesPaused"}, value = "featureUpdatesPaused")
    public Boolean B;
    @a
    @c(alternate = {"FeatureUpdatesPauseExpiryDateTime"}, value = "featureUpdatesPauseExpiryDateTime")
    public OffsetDateTime C;
    @a
    @c(alternate = {"FeatureUpdatesPauseStartDate"}, value = "featureUpdatesPauseStartDate")
    public b D;
    @a
    @c(alternate = {"FeatureUpdatesRollbackStartDateTime"}, value = "featureUpdatesRollbackStartDateTime")
    public OffsetDateTime E;
    @a
    @c(alternate = {"FeatureUpdatesRollbackWindowInDays"}, value = "featureUpdatesRollbackWindowInDays")
    public Integer F;
    @a
    @c(alternate = {"FeatureUpdatesWillBeRolledBack"}, value = "featureUpdatesWillBeRolledBack")
    public Boolean G;
    @a
    @c(alternate = {"InstallationSchedule"}, value = "installationSchedule")
    public WindowsUpdateInstallScheduleType H;
    @a
    @c(alternate = {"MicrosoftUpdateServiceAllowed"}, value = "microsoftUpdateServiceAllowed")
    public Boolean I;
    @a
    @c(alternate = {"PostponeRebootUntilAfterDeadline"}, value = "postponeRebootUntilAfterDeadline")
    public Boolean J;
    @a
    @c(alternate = {"PrereleaseFeatures"}, value = "prereleaseFeatures")
    public PrereleaseFeatures K;
    @a
    @c(alternate = {"QualityUpdatesDeferralPeriodInDays"}, value = "qualityUpdatesDeferralPeriodInDays")
    public Integer L;
    @a
    @c(alternate = {"QualityUpdatesPaused"}, value = "qualityUpdatesPaused")
    public Boolean M;
    @a
    @c(alternate = {"QualityUpdatesPauseExpiryDateTime"}, value = "qualityUpdatesPauseExpiryDateTime")
    public OffsetDateTime N;
    @a
    @c(alternate = {"QualityUpdatesPauseStartDate"}, value = "qualityUpdatesPauseStartDate")
    public b O;
    @a
    @c(alternate = {"QualityUpdatesRollbackStartDateTime"}, value = "qualityUpdatesRollbackStartDateTime")
    public OffsetDateTime P;
    @a
    @c(alternate = {"QualityUpdatesWillBeRolledBack"}, value = "qualityUpdatesWillBeRolledBack")
    public Boolean Q;
    @a
    @c(alternate = {"ScheduleImminentRestartWarningInMinutes"}, value = "scheduleImminentRestartWarningInMinutes")
    public Integer R;
    @a
    @c(alternate = {"ScheduleRestartWarningInHours"}, value = "scheduleRestartWarningInHours")
    public Integer S;
    @a
    @c(alternate = {"SkipChecksBeforeRestart"}, value = "skipChecksBeforeRestart")
    public Boolean T;
    @a
    @c(alternate = {"UpdateNotificationLevel"}, value = "updateNotificationLevel")
    public WindowsUpdateNotificationDisplayOption U;
    @a
    @c(alternate = {"UpdateWeeks"}, value = "updateWeeks")
    public EnumSet<WindowsUpdateForBusinessUpdateWeeks> V;
    @a
    @c(alternate = {"UserPauseAccess"}, value = "userPauseAccess")
    public Enablement W;
    @a
    @c(alternate = {"UserWindowsUpdateScanAccess"}, value = "userWindowsUpdateScanAccess")
    public Enablement X;
    @a
    @c(alternate = {"AllowWindows11Upgrade"}, value = "allowWindows11Upgrade")

    /* renamed from: o  reason: collision with root package name */
    public Boolean f39072o;
    @a
    @c(alternate = {"AutomaticUpdateMode"}, value = "automaticUpdateMode")

    /* renamed from: p  reason: collision with root package name */
    public AutomaticUpdateMode f39073p;
    @a
    @c(alternate = {"AutoRestartNotificationDismissal"}, value = "autoRestartNotificationDismissal")

    /* renamed from: q  reason: collision with root package name */
    public AutoRestartNotificationDismissalMethod f39074q;
    @a
    @c(alternate = {"BusinessReadyUpdatesOnly"}, value = "businessReadyUpdatesOnly")

    /* renamed from: r  reason: collision with root package name */
    public WindowsUpdateType f39075r;
    @a
    @c(alternate = {"DeadlineForFeatureUpdatesInDays"}, value = "deadlineForFeatureUpdatesInDays")

    /* renamed from: s  reason: collision with root package name */
    public Integer f39076s;
    @a
    @c(alternate = {"DeadlineForQualityUpdatesInDays"}, value = "deadlineForQualityUpdatesInDays")

    /* renamed from: t  reason: collision with root package name */
    public Integer f39077t;
    @a
    @c(alternate = {"DeadlineGracePeriodInDays"}, value = "deadlineGracePeriodInDays")

    /* renamed from: u  reason: collision with root package name */
    public Integer f39078u;
    @a
    @c(alternate = {"DeliveryOptimizationMode"}, value = "deliveryOptimizationMode")

    /* renamed from: v  reason: collision with root package name */
    public WindowsDeliveryOptimizationMode f39079v;
    @a
    @c(alternate = {"DriversExcluded"}, value = "driversExcluded")

    /* renamed from: w  reason: collision with root package name */
    public Boolean f39080w;
    @a
    @c(alternate = {"EngagedRestartDeadlineInDays"}, value = "engagedRestartDeadlineInDays")

    /* renamed from: x  reason: collision with root package name */
    public Integer f39081x;
    @a
    @c(alternate = {"EngagedRestartSnoozeScheduleInDays"}, value = "engagedRestartSnoozeScheduleInDays")

    /* renamed from: y  reason: collision with root package name */
    public Integer f39082y;
    @a
    @c(alternate = {"EngagedRestartTransitionScheduleInDays"}, value = "engagedRestartTransitionScheduleInDays")

    /* renamed from: z  reason: collision with root package name */
    public Integer f39083z;

    @Override // com.microsoft.graph.models.DeviceConfiguration, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
