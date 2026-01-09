package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Windows81GeneralConfiguration extends DeviceConfiguration {
    @a
    @c(alternate = {"BrowserIntranetSecurityLevel"}, value = "browserIntranetSecurityLevel")
    public SiteSecurityLevel A;
    @a
    @c(alternate = {"BrowserLoggingReportLocation"}, value = "browserLoggingReportLocation")
    public String B;
    @a
    @c(alternate = {"BrowserRequireFirewall"}, value = "browserRequireFirewall")
    public Boolean C;
    @a
    @c(alternate = {"BrowserRequireFraudWarning"}, value = "browserRequireFraudWarning")
    public Boolean D;
    @a
    @c(alternate = {"BrowserRequireHighSecurityForRestrictedSites"}, value = "browserRequireHighSecurityForRestrictedSites")
    public Boolean E;
    @a
    @c(alternate = {"BrowserRequireSmartScreen"}, value = "browserRequireSmartScreen")
    public Boolean F;
    @a
    @c(alternate = {"BrowserTrustedSitesSecurityLevel"}, value = "browserTrustedSitesSecurityLevel")
    public SiteSecurityLevel G;
    @a
    @c(alternate = {"CellularBlockDataRoaming"}, value = "cellularBlockDataRoaming")
    public Boolean H;
    @a
    @c(alternate = {"DiagnosticsBlockDataSubmission"}, value = "diagnosticsBlockDataSubmission")
    public Boolean I;
    @a
    @c(alternate = {"PasswordBlockPicturePasswordAndPin"}, value = "passwordBlockPicturePasswordAndPin")
    public Boolean J;
    @a
    @c(alternate = {"PasswordExpirationDays"}, value = "passwordExpirationDays")
    public Integer K;
    @a
    @c(alternate = {"PasswordMinimumCharacterSetCount"}, value = "passwordMinimumCharacterSetCount")
    public Integer L;
    @a
    @c(alternate = {"PasswordMinimumLength"}, value = "passwordMinimumLength")
    public Integer M;
    @a
    @c(alternate = {"PasswordMinutesOfInactivityBeforeScreenTimeout"}, value = "passwordMinutesOfInactivityBeforeScreenTimeout")
    public Integer N;
    @a
    @c(alternate = {"PasswordPreviousPasswordBlockCount"}, value = "passwordPreviousPasswordBlockCount")
    public Integer O;
    @a
    @c(alternate = {"PasswordRequiredType"}, value = "passwordRequiredType")
    public RequiredPasswordType P;
    @a
    @c(alternate = {"PasswordSignInFailureCountBeforeFactoryReset"}, value = "passwordSignInFailureCountBeforeFactoryReset")
    public Integer Q;
    @a
    @c(alternate = {"StorageRequireDeviceEncryption"}, value = "storageRequireDeviceEncryption")
    public Boolean R;
    @a
    @c(alternate = {"UpdatesRequireAutomaticUpdates"}, value = "updatesRequireAutomaticUpdates")
    public Boolean S;
    @a
    @c(alternate = {"UserAccountControlSettings"}, value = "userAccountControlSettings")
    public WindowsUserAccountControlSettings T;
    @a
    @c(alternate = {"WorkFoldersUrl"}, value = "workFoldersUrl")
    public String U;
    @a
    @c(alternate = {"AccountsBlockAddingNonMicrosoftAccountEmail"}, value = "accountsBlockAddingNonMicrosoftAccountEmail")

    /* renamed from: o  reason: collision with root package name */
    public Boolean f38835o;
    @a
    @c(alternate = {"ApplyOnlyToWindows81"}, value = "applyOnlyToWindows81")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f38836p;
    @a
    @c(alternate = {"BrowserBlockAutofill"}, value = "browserBlockAutofill")

    /* renamed from: q  reason: collision with root package name */
    public Boolean f38837q;
    @a
    @c(alternate = {"BrowserBlockAutomaticDetectionOfIntranetSites"}, value = "browserBlockAutomaticDetectionOfIntranetSites")

    /* renamed from: r  reason: collision with root package name */
    public Boolean f38838r;
    @a
    @c(alternate = {"BrowserBlockEnterpriseModeAccess"}, value = "browserBlockEnterpriseModeAccess")

    /* renamed from: s  reason: collision with root package name */
    public Boolean f38839s;
    @a
    @c(alternate = {"BrowserBlockJavaScript"}, value = "browserBlockJavaScript")

    /* renamed from: t  reason: collision with root package name */
    public Boolean f38840t;
    @a
    @c(alternate = {"BrowserBlockPlugins"}, value = "browserBlockPlugins")

    /* renamed from: u  reason: collision with root package name */
    public Boolean f38841u;
    @a
    @c(alternate = {"BrowserBlockPopups"}, value = "browserBlockPopups")

    /* renamed from: v  reason: collision with root package name */
    public Boolean f38842v;
    @a
    @c(alternate = {"BrowserBlockSendingDoNotTrackHeader"}, value = "browserBlockSendingDoNotTrackHeader")

    /* renamed from: w  reason: collision with root package name */
    public Boolean f38843w;
    @a
    @c(alternate = {"BrowserBlockSingleWordEntryOnIntranetSites"}, value = "browserBlockSingleWordEntryOnIntranetSites")

    /* renamed from: x  reason: collision with root package name */
    public Boolean f38844x;
    @a
    @c(alternate = {"BrowserEnterpriseModeSiteListLocation"}, value = "browserEnterpriseModeSiteListLocation")

    /* renamed from: y  reason: collision with root package name */
    public String f38845y;
    @a
    @c(alternate = {"BrowserInternetSecurityLevel"}, value = "browserInternetSecurityLevel")

    /* renamed from: z  reason: collision with root package name */
    public InternetSiteSecurityLevel f38846z;

    @Override // com.microsoft.graph.models.DeviceConfiguration, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
