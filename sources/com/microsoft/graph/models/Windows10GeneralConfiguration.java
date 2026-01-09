package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.util.EnumSet;
import jg.d;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Windows10GeneralConfiguration extends DeviceConfiguration {
    @a
    @c(alternate = {"CellularBlockVpnWhenRoaming"}, value = "cellularBlockVpnWhenRoaming")
    public Boolean A;
    @a
    @c(alternate = {"EdgeCookiePolicy"}, value = "edgeCookiePolicy")
    public EdgeCookiePolicy A0;
    @a
    @c(alternate = {"SettingsBlockChangePowerSleep"}, value = "settingsBlockChangePowerSleep")
    public Boolean A3;
    @a
    @c(alternate = {"UsbBlocked"}, value = "usbBlocked")
    public Boolean A4;
    @a
    @c(alternate = {"CertificatesBlockManualRootCertificateInstallation"}, value = "certificatesBlockManualRootCertificateInstallation")
    public Boolean B;
    @a
    @c(alternate = {"EdgeDisableFirstRunPage"}, value = "edgeDisableFirstRunPage")
    public Boolean B0;
    @a
    @c(alternate = {"SettingsBlockChangeRegion"}, value = "settingsBlockChangeRegion")
    public Boolean B3;
    @a
    @c(alternate = {"VoiceRecordingBlocked"}, value = "voiceRecordingBlocked")
    public Boolean B4;
    @a
    @c(alternate = {"ConnectedDevicesServiceBlocked"}, value = "connectedDevicesServiceBlocked")
    public Boolean C;
    @a
    @c(alternate = {"EdgeEnterpriseModeSiteListLocation"}, value = "edgeEnterpriseModeSiteListLocation")
    public String C0;
    @a
    @c(alternate = {"SettingsBlockChangeSystemTime"}, value = "settingsBlockChangeSystemTime")
    public Boolean C3;
    @a
    @c(alternate = {"WebRtcBlockLocalhostIpAddress"}, value = "webRtcBlockLocalhostIpAddress")
    public Boolean C4;
    @a
    @c(alternate = {"CopyPasteBlocked"}, value = "copyPasteBlocked")
    public Boolean D;
    @a
    @c(alternate = {"EdgeFirstRunUrl"}, value = "edgeFirstRunUrl")
    public String D0;
    @a
    @c(alternate = {"SettingsBlockDevicesPage"}, value = "settingsBlockDevicesPage")
    public Boolean D3;
    @a
    @c(alternate = {"WiFiBlockAutomaticConnectHotspots"}, value = "wiFiBlockAutomaticConnectHotspots")
    public Boolean D4;
    @a
    @c(alternate = {"CortanaBlocked"}, value = "cortanaBlocked")
    public Boolean E;
    @a
    @c(alternate = {"EdgeHomepageUrls"}, value = "edgeHomepageUrls")
    public java.util.List<String> E0;
    @a
    @c(alternate = {"SettingsBlockEaseOfAccessPage"}, value = "settingsBlockEaseOfAccessPage")
    public Boolean E3;
    @a
    @c(alternate = {"WiFiBlocked"}, value = "wiFiBlocked")
    public Boolean E4;
    @a
    @c(alternate = {"DefenderBlockEndUserAccess"}, value = "defenderBlockEndUserAccess")
    public Boolean F;
    @a
    @c(alternate = {"EdgeRequireSmartScreen"}, value = "edgeRequireSmartScreen")
    public Boolean F0;
    @a
    @c(alternate = {"SettingsBlockEditDeviceName"}, value = "settingsBlockEditDeviceName")
    public Boolean F3;
    @a
    @c(alternate = {"WiFiBlockManualConfiguration"}, value = "wiFiBlockManualConfiguration")
    public Boolean F4;
    @a
    @c(alternate = {"DefenderCloudBlockLevel"}, value = "defenderCloudBlockLevel")
    public DefenderCloudBlockLevelType G;
    @a
    @c(alternate = {"EdgeSearchEngine"}, value = "edgeSearchEngine")
    public EdgeSearchEngineBase G0;
    @a
    @c(alternate = {"SettingsBlockGamingPage"}, value = "settingsBlockGamingPage")
    public Boolean G3;
    @a
    @c(alternate = {"WiFiScanInterval"}, value = "wiFiScanInterval")
    public Integer G4;
    @a
    @c(alternate = {"DefenderDaysBeforeDeletingQuarantinedMalware"}, value = "defenderDaysBeforeDeletingQuarantinedMalware")
    public Integer H;
    @a
    @c(alternate = {"EdgeSendIntranetTrafficToInternetExplorer"}, value = "edgeSendIntranetTrafficToInternetExplorer")
    public Boolean H0;
    @a
    @c(alternate = {"GameDvrBlocked"}, value = "gameDvrBlocked")
    public Boolean H1;
    @a
    @c(alternate = {"LocationServicesBlocked"}, value = "locationServicesBlocked")
    public Boolean H2;
    @a
    @c(alternate = {"SettingsBlockNetworkInternetPage"}, value = "settingsBlockNetworkInternetPage")
    public Boolean H3;
    @a
    @c(alternate = {"WindowsSpotlightBlockConsumerSpecificFeatures"}, value = "windowsSpotlightBlockConsumerSpecificFeatures")
    public Boolean H4;
    @a
    @c(alternate = {"DefenderDetectedMalwareActions"}, value = "defenderDetectedMalwareActions")
    public DefenderDetectedMalwareActions I;
    @a
    @c(alternate = {"EdgeSyncFavoritesWithInternetExplorer"}, value = "edgeSyncFavoritesWithInternetExplorer")
    public Boolean I0;
    @a
    @c(alternate = {"SettingsBlockPersonalizationPage"}, value = "settingsBlockPersonalizationPage")
    public Boolean I3;
    @a
    @c(alternate = {"WindowsSpotlightBlocked"}, value = "windowsSpotlightBlocked")
    public Boolean I4;
    @a
    @c(alternate = {"DefenderFileExtensionsToExclude"}, value = "defenderFileExtensionsToExclude")
    public java.util.List<String> J;
    @a
    @c(alternate = {"EnterpriseCloudPrintDiscoveryEndPoint"}, value = "enterpriseCloudPrintDiscoveryEndPoint")
    public String J0;
    @a
    @c(alternate = {"LockScreenAllowTimeoutConfiguration"}, value = "lockScreenAllowTimeoutConfiguration")
    public Boolean J2;
    @a
    @c(alternate = {"SettingsBlockPrivacyPage"}, value = "settingsBlockPrivacyPage")
    public Boolean J3;
    @a
    @c(alternate = {"WindowsSpotlightBlockOnActionCenter"}, value = "windowsSpotlightBlockOnActionCenter")
    public Boolean J4;
    @a
    @c(alternate = {"DefenderFilesAndFoldersToExclude"}, value = "defenderFilesAndFoldersToExclude")
    public java.util.List<String> K;
    @a
    @c(alternate = {"EnterpriseCloudPrintDiscoveryMaxLimit"}, value = "enterpriseCloudPrintDiscoveryMaxLimit")
    public Integer K0;
    @a
    @c(alternate = {"LockScreenBlockActionCenterNotifications"}, value = "lockScreenBlockActionCenterNotifications")
    public Boolean K2;
    @a
    @c(alternate = {"SettingsBlockRemoveProvisioningPackage"}, value = "settingsBlockRemoveProvisioningPackage")
    public Boolean K3;
    @a
    @c(alternate = {"WindowsSpotlightBlockTailoredExperiences"}, value = "windowsSpotlightBlockTailoredExperiences")
    public Boolean K4;
    @a
    @c(alternate = {"DefenderMonitorFileActivity"}, value = "defenderMonitorFileActivity")
    public DefenderMonitorFileActivity L;
    @a
    @c(alternate = {"EnterpriseCloudPrintMopriaDiscoveryResourceIdentifier"}, value = "enterpriseCloudPrintMopriaDiscoveryResourceIdentifier")
    public String L0;
    @a
    @c(alternate = {"LockScreenBlockCortana"}, value = "lockScreenBlockCortana")
    public Boolean L2;
    @a
    @c(alternate = {"SettingsBlockSettingsApp"}, value = "settingsBlockSettingsApp")
    public Boolean L3;
    @a
    @c(alternate = {"WindowsSpotlightBlockThirdPartyNotifications"}, value = "windowsSpotlightBlockThirdPartyNotifications")
    public Boolean L4;
    @a
    @c(alternate = {"DefenderProcessesToExclude"}, value = "defenderProcessesToExclude")
    public java.util.List<String> M;
    @a
    @c(alternate = {"EnterpriseCloudPrintOAuthAuthority"}, value = "enterpriseCloudPrintOAuthAuthority")
    public String M0;
    @a
    @c(alternate = {"LockScreenBlockToastNotifications"}, value = "lockScreenBlockToastNotifications")
    public Boolean M2;
    @a
    @c(alternate = {"SettingsBlockSystemPage"}, value = "settingsBlockSystemPage")
    public Boolean M3;
    @a
    @c(alternate = {"WindowsSpotlightBlockWelcomeExperience"}, value = "windowsSpotlightBlockWelcomeExperience")
    public Boolean M4;
    @a
    @c(alternate = {"DefenderPromptForSampleSubmission"}, value = "defenderPromptForSampleSubmission")
    public DefenderPromptForSampleSubmission N;
    @a
    @c(alternate = {"EnterpriseCloudPrintOAuthClientIdentifier"}, value = "enterpriseCloudPrintOAuthClientIdentifier")
    public String N0;
    @a
    @c(alternate = {"LockScreenTimeoutInSeconds"}, value = "lockScreenTimeoutInSeconds")
    public Integer N2;
    @a
    @c(alternate = {"SettingsBlockTimeLanguagePage"}, value = "settingsBlockTimeLanguagePage")
    public Boolean N3;
    @a
    @c(alternate = {"WindowsSpotlightBlockWindowsTips"}, value = "windowsSpotlightBlockWindowsTips")
    public Boolean N4;
    @a
    @c(alternate = {"DefenderRequireBehaviorMonitoring"}, value = "defenderRequireBehaviorMonitoring")
    public Boolean O;
    @a
    @c(alternate = {"EnterpriseCloudPrintResourceIdentifier"}, value = "enterpriseCloudPrintResourceIdentifier")
    public String O0;
    @a
    @c(alternate = {"LogonBlockFastUserSwitching"}, value = "logonBlockFastUserSwitching")
    public Boolean O2;
    @a
    @c(alternate = {"SettingsBlockUpdateSecurityPage"}, value = "settingsBlockUpdateSecurityPage")
    public Boolean O3;
    @a
    @c(alternate = {"WindowsSpotlightConfigureOnLockScreen"}, value = "windowsSpotlightConfigureOnLockScreen")
    public WindowsSpotlightEnablementSettings O4;
    @a
    @c(alternate = {"DefenderRequireCloudProtection"}, value = "defenderRequireCloudProtection")
    public Boolean P;
    @a
    @c(alternate = {"ExperienceBlockDeviceDiscovery"}, value = "experienceBlockDeviceDiscovery")
    public Boolean P0;
    @a
    @c(alternate = {"MicrosoftAccountBlocked"}, value = "microsoftAccountBlocked")
    public Boolean P2;
    @a
    @c(alternate = {"SharedUserAppDataAllowed"}, value = "sharedUserAppDataAllowed")
    public Boolean P3;
    @a
    @c(alternate = {"WindowsStoreBlockAutoUpdate"}, value = "windowsStoreBlockAutoUpdate")
    public Boolean P4;
    @a
    @c(alternate = {"DefenderRequireNetworkInspectionSystem"}, value = "defenderRequireNetworkInspectionSystem")
    public Boolean Q;
    @a
    @c(alternate = {"ExperienceBlockErrorDialogWhenNoSIM"}, value = "experienceBlockErrorDialogWhenNoSIM")
    public Boolean Q0;
    @a
    @c(alternate = {"MicrosoftAccountBlockSettingsSync"}, value = "microsoftAccountBlockSettingsSync")
    public Boolean Q2;
    @a
    @c(alternate = {"SmartScreenBlockPromptOverride"}, value = "smartScreenBlockPromptOverride")
    public Boolean Q3;
    @a
    @c(alternate = {"WindowsStoreBlocked"}, value = "windowsStoreBlocked")
    public Boolean Q4;
    @a
    @c(alternate = {"DefenderRequireRealTimeMonitoring"}, value = "defenderRequireRealTimeMonitoring")
    public Boolean R;
    @a
    @c(alternate = {"ExperienceBlockTaskSwitcher"}, value = "experienceBlockTaskSwitcher")
    public Boolean R0;
    @a
    @c(alternate = {"NetworkProxyApplySettingsDeviceWide"}, value = "networkProxyApplySettingsDeviceWide")
    public Boolean R2;
    @a
    @c(alternate = {"SmartScreenBlockPromptOverrideForFiles"}, value = "smartScreenBlockPromptOverrideForFiles")
    public Boolean R3;
    @a
    @c(alternate = {"WindowsStoreEnablePrivateStoreOnly"}, value = "windowsStoreEnablePrivateStoreOnly")
    public Boolean R4;
    @a
    @c(alternate = {"DefenderScanArchiveFiles"}, value = "defenderScanArchiveFiles")
    public Boolean S;
    @a
    @c(alternate = {"NetworkProxyAutomaticConfigurationUrl"}, value = "networkProxyAutomaticConfigurationUrl")
    public String S2;
    @a
    @c(alternate = {"SmartScreenEnableAppInstallControl"}, value = "smartScreenEnableAppInstallControl")
    public Boolean S3;
    @a
    @c(alternate = {"WirelessDisplayBlockProjectionToThisDevice"}, value = "wirelessDisplayBlockProjectionToThisDevice")
    public Boolean S4;
    @a
    @c(alternate = {"DefenderScanDownloads"}, value = "defenderScanDownloads")
    public Boolean T;
    @a
    @c(alternate = {"NetworkProxyDisableAutoDetect"}, value = "networkProxyDisableAutoDetect")
    public Boolean T2;
    @a
    @c(alternate = {"StartBlockUnpinningAppsFromTaskbar"}, value = "startBlockUnpinningAppsFromTaskbar")
    public Boolean T3;
    @a
    @c(alternate = {"WirelessDisplayBlockUserInputFromReceiver"}, value = "wirelessDisplayBlockUserInputFromReceiver")
    public Boolean T4;
    @a
    @c(alternate = {"DefenderScanIncomingMail"}, value = "defenderScanIncomingMail")
    public Boolean U;
    @a
    @c(alternate = {"NetworkProxyServer"}, value = "networkProxyServer")
    public Windows10NetworkProxyServer U2;
    @a
    @c(alternate = {"StartMenuAppListVisibility"}, value = "startMenuAppListVisibility")
    public EnumSet<WindowsStartMenuAppListVisibilityType> U3;
    @a
    @c(alternate = {"WirelessDisplayRequirePinForPairing"}, value = "wirelessDisplayRequirePinForPairing")
    public Boolean U4;
    @a
    @c(alternate = {"DefenderScanMappedNetworkDrivesDuringFullScan"}, value = "defenderScanMappedNetworkDrivesDuringFullScan")
    public Boolean V;
    @a
    @c(alternate = {"InternetSharingBlocked"}, value = "internetSharingBlocked")
    public Boolean V1;
    @a
    @c(alternate = {"NfcBlocked"}, value = "nfcBlocked")
    public Boolean V2;
    @a
    @c(alternate = {"StartMenuHideChangeAccountSettings"}, value = "startMenuHideChangeAccountSettings")
    public Boolean V3;
    @a
    @c(alternate = {"DefenderScanMaxCpu"}, value = "defenderScanMaxCpu")
    public Integer W;
    @a
    @c(alternate = {"OneDriveDisableFileSync"}, value = "oneDriveDisableFileSync")
    public Boolean W2;
    @a
    @c(alternate = {"StartMenuHideFrequentlyUsedApps"}, value = "startMenuHideFrequentlyUsedApps")
    public Boolean W3;
    @a
    @c(alternate = {"DefenderScanNetworkFiles"}, value = "defenderScanNetworkFiles")
    public Boolean X;
    @a
    @c(alternate = {"PasswordBlockSimple"}, value = "passwordBlockSimple")
    public Boolean X2;
    @a
    @c(alternate = {"StartMenuHideHibernate"}, value = "startMenuHideHibernate")
    public Boolean X3;
    @a
    @c(alternate = {"DefenderScanRemovableDrivesDuringFullScan"}, value = "defenderScanRemovableDrivesDuringFullScan")
    public Boolean Y;
    @a
    @c(alternate = {"PasswordExpirationDays"}, value = "passwordExpirationDays")
    public Integer Y2;
    @a
    @c(alternate = {"StartMenuHideLock"}, value = "startMenuHideLock")
    public Boolean Y3;
    @a
    @c(alternate = {"DefenderScanScriptsLoadedInInternetExplorer"}, value = "defenderScanScriptsLoadedInInternetExplorer")
    public Boolean Z;
    @a
    @c(alternate = {"PasswordMinimumCharacterSetCount"}, value = "passwordMinimumCharacterSetCount")
    public Integer Z2;
    @a
    @c(alternate = {"StartMenuHidePowerButton"}, value = "startMenuHidePowerButton")
    public Boolean Z3;
    @a
    @c(alternate = {"DefenderScanType"}, value = "defenderScanType")

    /* renamed from: a0  reason: collision with root package name */
    public DefenderScanType f38701a0;
    @a
    @c(alternate = {"PasswordMinimumLength"}, value = "passwordMinimumLength")

    /* renamed from: a3  reason: collision with root package name */
    public Integer f38702a3;
    @a
    @c(alternate = {"StartMenuHideRecentJumpLists"}, value = "startMenuHideRecentJumpLists")

    /* renamed from: a4  reason: collision with root package name */
    public Boolean f38703a4;
    @a
    @c(alternate = {"DefenderScheduledQuickScanTime"}, value = "defenderScheduledQuickScanTime")

    /* renamed from: b0  reason: collision with root package name */
    public d f38704b0;
    @a
    @c(alternate = {"PasswordMinutesOfInactivityBeforeScreenTimeout"}, value = "passwordMinutesOfInactivityBeforeScreenTimeout")

    /* renamed from: b3  reason: collision with root package name */
    public Integer f38705b3;
    @a
    @c(alternate = {"StartMenuHideRecentlyAddedApps"}, value = "startMenuHideRecentlyAddedApps")

    /* renamed from: b4  reason: collision with root package name */
    public Boolean f38706b4;
    @a
    @c(alternate = {"DefenderScheduledScanTime"}, value = "defenderScheduledScanTime")

    /* renamed from: c0  reason: collision with root package name */
    public d f38707c0;
    @a
    @c(alternate = {"PasswordPreviousPasswordBlockCount"}, value = "passwordPreviousPasswordBlockCount")

    /* renamed from: c3  reason: collision with root package name */
    public Integer f38708c3;
    @a
    @c(alternate = {"StartMenuHideRestartOptions"}, value = "startMenuHideRestartOptions")

    /* renamed from: c4  reason: collision with root package name */
    public Boolean f38709c4;
    @a
    @c(alternate = {"DefenderSignatureUpdateIntervalInHours"}, value = "defenderSignatureUpdateIntervalInHours")

    /* renamed from: d0  reason: collision with root package name */
    public Integer f38710d0;
    @a
    @c(alternate = {"PasswordRequired"}, value = "passwordRequired")

    /* renamed from: d3  reason: collision with root package name */
    public Boolean f38711d3;
    @a
    @c(alternate = {"StartMenuHideShutDown"}, value = "startMenuHideShutDown")

    /* renamed from: d4  reason: collision with root package name */
    public Boolean f38712d4;
    @a
    @c(alternate = {"DefenderSystemScanSchedule"}, value = "defenderSystemScanSchedule")

    /* renamed from: e0  reason: collision with root package name */
    public WeeklySchedule f38713e0;
    @a
    @c(alternate = {"PasswordRequiredType"}, value = "passwordRequiredType")

    /* renamed from: e3  reason: collision with root package name */
    public RequiredPasswordType f38714e3;
    @a
    @c(alternate = {"StartMenuHideSignOut"}, value = "startMenuHideSignOut")

    /* renamed from: e4  reason: collision with root package name */
    public Boolean f38715e4;
    @a
    @c(alternate = {"DeveloperUnlockSetting"}, value = "developerUnlockSetting")

    /* renamed from: f0  reason: collision with root package name */
    public StateManagementSetting f38716f0;
    @a
    @c(alternate = {"PasswordRequireWhenResumeFromIdleState"}, value = "passwordRequireWhenResumeFromIdleState")

    /* renamed from: f3  reason: collision with root package name */
    public Boolean f38717f3;
    @a
    @c(alternate = {"StartMenuHideSleep"}, value = "startMenuHideSleep")

    /* renamed from: f4  reason: collision with root package name */
    public Boolean f38718f4;
    @a
    @c(alternate = {"DeviceManagementBlockFactoryResetOnMobile"}, value = "deviceManagementBlockFactoryResetOnMobile")

    /* renamed from: g0  reason: collision with root package name */
    public Boolean f38719g0;
    @a
    @c(alternate = {"PasswordSignInFailureCountBeforeFactoryReset"}, value = "passwordSignInFailureCountBeforeFactoryReset")

    /* renamed from: g3  reason: collision with root package name */
    public Integer f38720g3;
    @a
    @c(alternate = {"StartMenuHideSwitchAccount"}, value = "startMenuHideSwitchAccount")

    /* renamed from: g4  reason: collision with root package name */
    public Boolean f38721g4;
    @a
    @c(alternate = {"DeviceManagementBlockManualUnenroll"}, value = "deviceManagementBlockManualUnenroll")

    /* renamed from: h0  reason: collision with root package name */
    public Boolean f38722h0;
    @a
    @c(alternate = {"PersonalizationDesktopImageUrl"}, value = "personalizationDesktopImageUrl")

    /* renamed from: h3  reason: collision with root package name */
    public String f38723h3;
    @a
    @c(alternate = {"StartMenuHideUserTile"}, value = "startMenuHideUserTile")

    /* renamed from: h4  reason: collision with root package name */
    public Boolean f38724h4;
    @a
    @c(alternate = {"DiagnosticsDataSubmissionMode"}, value = "diagnosticsDataSubmissionMode")

    /* renamed from: i0  reason: collision with root package name */
    public DiagnosticDataSubmissionMode f38725i0;
    @a
    @c(alternate = {"PersonalizationLockScreenImageUrl"}, value = "personalizationLockScreenImageUrl")

    /* renamed from: i3  reason: collision with root package name */
    public String f38726i3;
    @a
    @c(alternate = {"StartMenuLayoutEdgeAssetsXml"}, value = "startMenuLayoutEdgeAssetsXml")

    /* renamed from: i4  reason: collision with root package name */
    public byte[] f38727i4;
    @a
    @c(alternate = {"EdgeAllowStartPagesModification"}, value = "edgeAllowStartPagesModification")

    /* renamed from: j0  reason: collision with root package name */
    public Boolean f38728j0;
    @a
    @c(alternate = {"PrivacyAdvertisingId"}, value = "privacyAdvertisingId")

    /* renamed from: j3  reason: collision with root package name */
    public StateManagementSetting f38729j3;
    @a
    @c(alternate = {"StartMenuLayoutXml"}, value = "startMenuLayoutXml")

    /* renamed from: j4  reason: collision with root package name */
    public byte[] f38730j4;
    @a
    @c(alternate = {"EdgeBlockAccessToAboutFlags"}, value = "edgeBlockAccessToAboutFlags")

    /* renamed from: k0  reason: collision with root package name */
    public Boolean f38731k0;
    @a
    @c(alternate = {"PrivacyAutoAcceptPairingAndConsentPrompts"}, value = "privacyAutoAcceptPairingAndConsentPrompts")

    /* renamed from: k3  reason: collision with root package name */
    public Boolean f38732k3;
    @a
    @c(alternate = {"StartMenuMode"}, value = "startMenuMode")

    /* renamed from: k4  reason: collision with root package name */
    public WindowsStartMenuModeType f38733k4;
    @a
    @c(alternate = {"EdgeBlockAddressBarDropdown"}, value = "edgeBlockAddressBarDropdown")

    /* renamed from: l0  reason: collision with root package name */
    public Boolean f38734l0;
    @a
    @c(alternate = {"PrivacyBlockInputPersonalization"}, value = "privacyBlockInputPersonalization")

    /* renamed from: l3  reason: collision with root package name */
    public Boolean f38735l3;
    @a
    @c(alternate = {"StartMenuPinnedFolderDocuments"}, value = "startMenuPinnedFolderDocuments")

    /* renamed from: l4  reason: collision with root package name */
    public VisibilitySetting f38736l4;
    @a
    @c(alternate = {"EdgeBlockAutofill"}, value = "edgeBlockAutofill")

    /* renamed from: m0  reason: collision with root package name */
    public Boolean f38737m0;
    @a
    @c(alternate = {"ResetProtectionModeBlocked"}, value = "resetProtectionModeBlocked")

    /* renamed from: m3  reason: collision with root package name */
    public Boolean f38738m3;
    @a
    @c(alternate = {"StartMenuPinnedFolderDownloads"}, value = "startMenuPinnedFolderDownloads")

    /* renamed from: m4  reason: collision with root package name */
    public VisibilitySetting f38739m4;
    @a
    @c(alternate = {"EdgeBlockCompatibilityList"}, value = "edgeBlockCompatibilityList")

    /* renamed from: n0  reason: collision with root package name */
    public Boolean f38740n0;
    @a
    @c(alternate = {"SafeSearchFilter"}, value = "safeSearchFilter")

    /* renamed from: n3  reason: collision with root package name */
    public SafeSearchFilterType f38741n3;
    @a
    @c(alternate = {"StartMenuPinnedFolderFileExplorer"}, value = "startMenuPinnedFolderFileExplorer")

    /* renamed from: n4  reason: collision with root package name */
    public VisibilitySetting f38742n4;
    @a
    @c(alternate = {"AccountsBlockAddingNonMicrosoftAccountEmail"}, value = "accountsBlockAddingNonMicrosoftAccountEmail")

    /* renamed from: o  reason: collision with root package name */
    public Boolean f38743o;
    @a
    @c(alternate = {"EdgeBlockDeveloperTools"}, value = "edgeBlockDeveloperTools")

    /* renamed from: o0  reason: collision with root package name */
    public Boolean f38744o0;
    @a
    @c(alternate = {"ScreenCaptureBlocked"}, value = "screenCaptureBlocked")

    /* renamed from: o3  reason: collision with root package name */
    public Boolean f38745o3;
    @a
    @c(alternate = {"StartMenuPinnedFolderHomeGroup"}, value = "startMenuPinnedFolderHomeGroup")

    /* renamed from: o4  reason: collision with root package name */
    public VisibilitySetting f38746o4;
    @a
    @c(alternate = {"AntiTheftModeBlocked"}, value = "antiTheftModeBlocked")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f38747p;
    @a
    @c(alternate = {"EdgeBlocked"}, value = "edgeBlocked")

    /* renamed from: p0  reason: collision with root package name */
    public Boolean f38748p0;
    @a
    @c(alternate = {"SearchBlockDiacritics"}, value = "searchBlockDiacritics")

    /* renamed from: p3  reason: collision with root package name */
    public Boolean f38749p3;
    @a
    @c(alternate = {"StartMenuPinnedFolderMusic"}, value = "startMenuPinnedFolderMusic")

    /* renamed from: p4  reason: collision with root package name */
    public VisibilitySetting f38750p4;
    @a
    @c(alternate = {"AppsAllowTrustedAppsSideloading"}, value = "appsAllowTrustedAppsSideloading")

    /* renamed from: q  reason: collision with root package name */
    public StateManagementSetting f38751q;
    @a
    @c(alternate = {"EdgeBlockExtensions"}, value = "edgeBlockExtensions")

    /* renamed from: q0  reason: collision with root package name */
    public Boolean f38752q0;
    @a
    @c(alternate = {"SearchDisableAutoLanguageDetection"}, value = "searchDisableAutoLanguageDetection")

    /* renamed from: q3  reason: collision with root package name */
    public Boolean f38753q3;
    @a
    @c(alternate = {"StartMenuPinnedFolderNetwork"}, value = "startMenuPinnedFolderNetwork")

    /* renamed from: q4  reason: collision with root package name */
    public VisibilitySetting f38754q4;
    @a
    @c(alternate = {"AppsBlockWindowsStoreOriginatedApps"}, value = "appsBlockWindowsStoreOriginatedApps")

    /* renamed from: r  reason: collision with root package name */
    public Boolean f38755r;
    @a
    @c(alternate = {"EdgeBlockInPrivateBrowsing"}, value = "edgeBlockInPrivateBrowsing")

    /* renamed from: r0  reason: collision with root package name */
    public Boolean f38756r0;
    @a
    @c(alternate = {"SearchDisableIndexerBackoff"}, value = "searchDisableIndexerBackoff")

    /* renamed from: r3  reason: collision with root package name */
    public Boolean f38757r3;
    @a
    @c(alternate = {"StartMenuPinnedFolderPersonalFolder"}, value = "startMenuPinnedFolderPersonalFolder")

    /* renamed from: r4  reason: collision with root package name */
    public VisibilitySetting f38758r4;
    @a
    @c(alternate = {"BluetoothAllowedServices"}, value = "bluetoothAllowedServices")

    /* renamed from: s  reason: collision with root package name */
    public java.util.List<String> f38759s;
    @a
    @c(alternate = {"EdgeBlockJavaScript"}, value = "edgeBlockJavaScript")

    /* renamed from: s0  reason: collision with root package name */
    public Boolean f38760s0;
    @a
    @c(alternate = {"SearchDisableIndexingEncryptedItems"}, value = "searchDisableIndexingEncryptedItems")

    /* renamed from: s3  reason: collision with root package name */
    public Boolean f38761s3;
    @a
    @c(alternate = {"StartMenuPinnedFolderPictures"}, value = "startMenuPinnedFolderPictures")

    /* renamed from: s4  reason: collision with root package name */
    public VisibilitySetting f38762s4;
    @a
    @c(alternate = {"BluetoothBlockAdvertising"}, value = "bluetoothBlockAdvertising")

    /* renamed from: t  reason: collision with root package name */
    public Boolean f38763t;
    @a
    @c(alternate = {"EdgeBlockLiveTileDataCollection"}, value = "edgeBlockLiveTileDataCollection")

    /* renamed from: t0  reason: collision with root package name */
    public Boolean f38764t0;
    @a
    @c(alternate = {"SearchDisableIndexingRemovableDrive"}, value = "searchDisableIndexingRemovableDrive")

    /* renamed from: t3  reason: collision with root package name */
    public Boolean f38765t3;
    @a
    @c(alternate = {"StartMenuPinnedFolderSettings"}, value = "startMenuPinnedFolderSettings")

    /* renamed from: t4  reason: collision with root package name */
    public VisibilitySetting f38766t4;
    @a
    @c(alternate = {"BluetoothBlockDiscoverableMode"}, value = "bluetoothBlockDiscoverableMode")

    /* renamed from: u  reason: collision with root package name */
    public Boolean f38767u;
    @a
    @c(alternate = {"EdgeBlockPasswordManager"}, value = "edgeBlockPasswordManager")

    /* renamed from: u0  reason: collision with root package name */
    public Boolean f38768u0;
    @a
    @c(alternate = {"SearchEnableAutomaticIndexSizeManangement"}, value = "searchEnableAutomaticIndexSizeManangement")

    /* renamed from: u3  reason: collision with root package name */
    public Boolean f38769u3;
    @a
    @c(alternate = {"StartMenuPinnedFolderVideos"}, value = "startMenuPinnedFolderVideos")

    /* renamed from: u4  reason: collision with root package name */
    public VisibilitySetting f38770u4;
    @a
    @c(alternate = {"BluetoothBlocked"}, value = "bluetoothBlocked")

    /* renamed from: v  reason: collision with root package name */
    public Boolean f38771v;
    @a
    @c(alternate = {"EdgeBlockPopups"}, value = "edgeBlockPopups")

    /* renamed from: v0  reason: collision with root package name */
    public Boolean f38772v0;
    @a
    @c(alternate = {"SearchEnableRemoteQueries"}, value = "searchEnableRemoteQueries")

    /* renamed from: v3  reason: collision with root package name */
    public Boolean f38773v3;
    @a
    @c(alternate = {"StorageBlockRemovableStorage"}, value = "storageBlockRemovableStorage")

    /* renamed from: v4  reason: collision with root package name */
    public Boolean f38774v4;
    @a
    @c(alternate = {"BluetoothBlockPrePairing"}, value = "bluetoothBlockPrePairing")

    /* renamed from: w  reason: collision with root package name */
    public Boolean f38775w;
    @a
    @c(alternate = {"EdgeBlockSearchSuggestions"}, value = "edgeBlockSearchSuggestions")

    /* renamed from: w0  reason: collision with root package name */
    public Boolean f38776w0;
    @a
    @c(alternate = {"SettingsBlockAccountsPage"}, value = "settingsBlockAccountsPage")

    /* renamed from: w3  reason: collision with root package name */
    public Boolean f38777w3;
    @a
    @c(alternate = {"StorageRequireMobileDeviceEncryption"}, value = "storageRequireMobileDeviceEncryption")

    /* renamed from: w4  reason: collision with root package name */
    public Boolean f38778w4;
    @a
    @c(alternate = {"CameraBlocked"}, value = "cameraBlocked")

    /* renamed from: x  reason: collision with root package name */
    public Boolean f38779x;
    @a
    @c(alternate = {"EdgeBlockSendingDoNotTrackHeader"}, value = "edgeBlockSendingDoNotTrackHeader")

    /* renamed from: x0  reason: collision with root package name */
    public Boolean f38780x0;
    @a
    @c(alternate = {"SettingsBlockAddProvisioningPackage"}, value = "settingsBlockAddProvisioningPackage")

    /* renamed from: x3  reason: collision with root package name */
    public Boolean f38781x3;
    @a
    @c(alternate = {"StorageRestrictAppDataToSystemVolume"}, value = "storageRestrictAppDataToSystemVolume")

    /* renamed from: x4  reason: collision with root package name */
    public Boolean f38782x4;
    @a
    @c(alternate = {"CellularBlockDataWhenRoaming"}, value = "cellularBlockDataWhenRoaming")

    /* renamed from: y  reason: collision with root package name */
    public Boolean f38783y;
    @a
    @c(alternate = {"EdgeBlockSendingIntranetTrafficToInternetExplorer"}, value = "edgeBlockSendingIntranetTrafficToInternetExplorer")

    /* renamed from: y0  reason: collision with root package name */
    public Boolean f38784y0;
    @a
    @c(alternate = {"SettingsBlockAppsPage"}, value = "settingsBlockAppsPage")

    /* renamed from: y3  reason: collision with root package name */
    public Boolean f38785y3;
    @a
    @c(alternate = {"StorageRestrictAppInstallToSystemVolume"}, value = "storageRestrictAppInstallToSystemVolume")

    /* renamed from: y4  reason: collision with root package name */
    public Boolean f38786y4;
    @a
    @c(alternate = {"CellularBlockVpn"}, value = "cellularBlockVpn")

    /* renamed from: z  reason: collision with root package name */
    public Boolean f38787z;
    @a
    @c(alternate = {"EdgeClearBrowsingDataOnExit"}, value = "edgeClearBrowsingDataOnExit")

    /* renamed from: z0  reason: collision with root package name */
    public Boolean f38788z0;
    @a
    @c(alternate = {"SettingsBlockChangeLanguage"}, value = "settingsBlockChangeLanguage")

    /* renamed from: z3  reason: collision with root package name */
    public Boolean f38789z3;
    @a
    @c(alternate = {"TenantLockdownRequireNetworkDuringOutOfBoxExperience"}, value = "tenantLockdownRequireNetworkDuringOutOfBoxExperience")

    /* renamed from: z4  reason: collision with root package name */
    public Boolean f38790z4;

    @Override // com.microsoft.graph.models.DeviceConfiguration, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
