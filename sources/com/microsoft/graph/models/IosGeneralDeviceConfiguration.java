package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IosGeneralDeviceConfiguration extends DeviceConfiguration {
    @a
    @c(alternate = {"AppStoreBlockUIAppInstallation"}, value = "appStoreBlockUIAppInstallation")
    public Boolean A;
    @a
    @c(alternate = {"KioskModeAllowAssistiveSpeak"}, value = "kioskModeAllowAssistiveSpeak")
    public Boolean A0;
    @a
    @c(alternate = {"VoiceDialingBlocked"}, value = "voiceDialingBlocked")
    public Boolean A3;
    @a
    @c(alternate = {"AppStoreRequirePassword"}, value = "appStoreRequirePassword")
    public Boolean B;
    @a
    @c(alternate = {"KioskModeAllowAssistiveTouchSettings"}, value = "kioskModeAllowAssistiveTouchSettings")
    public Boolean B0;
    @a
    @c(alternate = {"WallpaperBlockModification"}, value = "wallpaperBlockModification")
    public Boolean B3;
    @a
    @c(alternate = {"AppsVisibilityList"}, value = "appsVisibilityList")
    public java.util.List<AppListItem> C;
    @a
    @c(alternate = {"KioskModeAllowAutoLock"}, value = "kioskModeAllowAutoLock")
    public Boolean C0;
    @a
    @c(alternate = {"WiFiConnectOnlyToConfiguredNetworks"}, value = "wiFiConnectOnlyToConfiguredNetworks")
    public Boolean C3;
    @a
    @c(alternate = {"AppsVisibilityListType"}, value = "appsVisibilityListType")
    public AppListType D;
    @a
    @c(alternate = {"KioskModeAllowColorInversionSettings"}, value = "kioskModeAllowColorInversionSettings")
    public Boolean D0;
    @a
    @c(alternate = {"BluetoothBlockModification"}, value = "bluetoothBlockModification")
    public Boolean E;
    @a
    @c(alternate = {"KioskModeAllowRingerSwitch"}, value = "kioskModeAllowRingerSwitch")
    public Boolean E0;
    @a
    @c(alternate = {"CameraBlocked"}, value = "cameraBlocked")
    public Boolean F;
    @a
    @c(alternate = {"KioskModeAllowScreenRotation"}, value = "kioskModeAllowScreenRotation")
    public Boolean F0;
    @a
    @c(alternate = {"CellularBlockDataRoaming"}, value = "cellularBlockDataRoaming")
    public Boolean G;
    @a
    @c(alternate = {"KioskModeAllowSleepButton"}, value = "kioskModeAllowSleepButton")
    public Boolean G0;
    @a
    @c(alternate = {"CellularBlockGlobalBackgroundFetchWhileRoaming"}, value = "cellularBlockGlobalBackgroundFetchWhileRoaming")
    public Boolean H;
    @a
    @c(alternate = {"KioskModeAllowTouchscreen"}, value = "kioskModeAllowTouchscreen")
    public Boolean H0;
    @a
    @c(alternate = {"KioskModeRequireZoom"}, value = "kioskModeRequireZoom")
    public Boolean H1;
    @a
    @c(alternate = {"LockScreenBlockNotificationView"}, value = "lockScreenBlockNotificationView")
    public Boolean H2;
    @a
    @c(alternate = {"CellularBlockPerAppDataModification"}, value = "cellularBlockPerAppDataModification")
    public Boolean I;
    @a
    @c(alternate = {"KioskModeAllowVoiceOverSettings"}, value = "kioskModeAllowVoiceOverSettings")
    public Boolean I0;
    @a
    @c(alternate = {"CellularBlockPersonalHotspot"}, value = "cellularBlockPersonalHotspot")
    public Boolean J;
    @a
    @c(alternate = {"KioskModeAllowVolumeButtons"}, value = "kioskModeAllowVolumeButtons")
    public Boolean J0;
    @a
    @c(alternate = {"LockScreenBlockPassbook"}, value = "lockScreenBlockPassbook")
    public Boolean J2;
    @a
    @c(alternate = {"CellularBlockVoiceRoaming"}, value = "cellularBlockVoiceRoaming")
    public Boolean K;
    @a
    @c(alternate = {"KioskModeAllowZoomSettings"}, value = "kioskModeAllowZoomSettings")
    public Boolean K0;
    @a
    @c(alternate = {"LockScreenBlockTodayView"}, value = "lockScreenBlockTodayView")
    public Boolean K2;
    @a
    @c(alternate = {"CertificatesBlockUntrustedTlsCertificates"}, value = "certificatesBlockUntrustedTlsCertificates")
    public Boolean L;
    @a
    @c(alternate = {"KioskModeAppStoreUrl"}, value = "kioskModeAppStoreUrl")
    public String L0;
    @a
    @c(alternate = {"MediaContentRatingApps"}, value = "mediaContentRatingApps")
    public RatingAppsType L2;
    @a
    @c(alternate = {"ClassroomAppBlockRemoteScreenObservation"}, value = "classroomAppBlockRemoteScreenObservation")
    public Boolean M;
    @a
    @c(alternate = {"KioskModeBuiltInAppId"}, value = "kioskModeBuiltInAppId")
    public String M0;
    @a
    @c(alternate = {"MediaContentRatingAustralia"}, value = "mediaContentRatingAustralia")
    public MediaContentRatingAustralia M2;
    @a
    @c(alternate = {"ClassroomAppForceUnpromptedScreenObservation"}, value = "classroomAppForceUnpromptedScreenObservation")
    public Boolean N;
    @a
    @c(alternate = {"KioskModeManagedAppId"}, value = "kioskModeManagedAppId")
    public String N0;
    @a
    @c(alternate = {"MediaContentRatingCanada"}, value = "mediaContentRatingCanada")
    public MediaContentRatingCanada N2;
    @a
    @c(alternate = {"CompliantAppListType"}, value = "compliantAppListType")
    public AppListType O;
    @a
    @c(alternate = {"KioskModeRequireAssistiveTouch"}, value = "kioskModeRequireAssistiveTouch")
    public Boolean O0;
    @a
    @c(alternate = {"MediaContentRatingFrance"}, value = "mediaContentRatingFrance")
    public MediaContentRatingFrance O2;
    @a
    @c(alternate = {"CompliantAppsList"}, value = "compliantAppsList")
    public java.util.List<AppListItem> P;
    @a
    @c(alternate = {"KioskModeRequireColorInversion"}, value = "kioskModeRequireColorInversion")
    public Boolean P0;
    @a
    @c(alternate = {"MediaContentRatingGermany"}, value = "mediaContentRatingGermany")
    public MediaContentRatingGermany P2;
    @a
    @c(alternate = {"ConfigurationProfileBlockChanges"}, value = "configurationProfileBlockChanges")
    public Boolean Q;
    @a
    @c(alternate = {"KioskModeRequireMonoAudio"}, value = "kioskModeRequireMonoAudio")
    public Boolean Q0;
    @a
    @c(alternate = {"MediaContentRatingIreland"}, value = "mediaContentRatingIreland")
    public MediaContentRatingIreland Q2;
    @a
    @c(alternate = {"DefinitionLookupBlocked"}, value = "definitionLookupBlocked")
    public Boolean R;
    @a
    @c(alternate = {"KioskModeRequireVoiceOver"}, value = "kioskModeRequireVoiceOver")
    public Boolean R0;
    @a
    @c(alternate = {"MediaContentRatingJapan"}, value = "mediaContentRatingJapan")
    public MediaContentRatingJapan R2;
    @a
    @c(alternate = {"DeviceBlockEnableRestrictions"}, value = "deviceBlockEnableRestrictions")
    public Boolean S;
    @a
    @c(alternate = {"MediaContentRatingNewZealand"}, value = "mediaContentRatingNewZealand")
    public MediaContentRatingNewZealand S2;
    @a
    @c(alternate = {"DeviceBlockEraseContentAndSettings"}, value = "deviceBlockEraseContentAndSettings")
    public Boolean T;
    @a
    @c(alternate = {"MediaContentRatingUnitedKingdom"}, value = "mediaContentRatingUnitedKingdom")
    public MediaContentRatingUnitedKingdom T2;
    @a
    @c(alternate = {"DeviceBlockNameModification"}, value = "deviceBlockNameModification")
    public Boolean U;
    @a
    @c(alternate = {"MediaContentRatingUnitedStates"}, value = "mediaContentRatingUnitedStates")
    public MediaContentRatingUnitedStates U2;
    @a
    @c(alternate = {"DiagnosticDataBlockSubmission"}, value = "diagnosticDataBlockSubmission")
    public Boolean V;
    @a
    @c(alternate = {"LockScreenBlockControlCenter"}, value = "lockScreenBlockControlCenter")
    public Boolean V1;
    @a
    @c(alternate = {"MessagesBlocked"}, value = "messagesBlocked")
    public Boolean V2;
    @a
    @c(alternate = {"DiagnosticDataBlockSubmissionModification"}, value = "diagnosticDataBlockSubmissionModification")
    public Boolean W;
    @a
    @c(alternate = {"NetworkUsageRules"}, value = "networkUsageRules")
    public java.util.List<IosNetworkUsageRule> W2;
    @a
    @c(alternate = {"DocumentsBlockManagedDocumentsInUnmanagedApps"}, value = "documentsBlockManagedDocumentsInUnmanagedApps")
    public Boolean X;
    @a
    @c(alternate = {"NotificationsBlockSettingsModification"}, value = "notificationsBlockSettingsModification")
    public Boolean X2;
    @a
    @c(alternate = {"DocumentsBlockUnmanagedDocumentsInManagedApps"}, value = "documentsBlockUnmanagedDocumentsInManagedApps")
    public Boolean Y;
    @a
    @c(alternate = {"PasscodeBlockFingerprintModification"}, value = "passcodeBlockFingerprintModification")
    public Boolean Y2;
    @a
    @c(alternate = {"EmailInDomainSuffixes"}, value = "emailInDomainSuffixes")
    public java.util.List<String> Z;
    @a
    @c(alternate = {"PasscodeBlockFingerprintUnlock"}, value = "passcodeBlockFingerprintUnlock")
    public Boolean Z2;
    @a
    @c(alternate = {"EnterpriseAppBlockTrust"}, value = "enterpriseAppBlockTrust")

    /* renamed from: a0  reason: collision with root package name */
    public Boolean f34164a0;
    @a
    @c(alternate = {"PasscodeBlockModification"}, value = "passcodeBlockModification")

    /* renamed from: a3  reason: collision with root package name */
    public Boolean f34165a3;
    @a
    @c(alternate = {"EnterpriseAppBlockTrustModification"}, value = "enterpriseAppBlockTrustModification")

    /* renamed from: b0  reason: collision with root package name */
    public Boolean f34166b0;
    @a
    @c(alternate = {"PasscodeBlockSimple"}, value = "passcodeBlockSimple")

    /* renamed from: b3  reason: collision with root package name */
    public Boolean f34167b3;
    @a
    @c(alternate = {"FaceTimeBlocked"}, value = "faceTimeBlocked")

    /* renamed from: c0  reason: collision with root package name */
    public Boolean f34168c0;
    @a
    @c(alternate = {"PasscodeExpirationDays"}, value = "passcodeExpirationDays")

    /* renamed from: c3  reason: collision with root package name */
    public Integer f34169c3;
    @a
    @c(alternate = {"FindMyFriendsBlocked"}, value = "findMyFriendsBlocked")

    /* renamed from: d0  reason: collision with root package name */
    public Boolean f34170d0;
    @a
    @c(alternate = {"PasscodeMinimumCharacterSetCount"}, value = "passcodeMinimumCharacterSetCount")

    /* renamed from: d3  reason: collision with root package name */
    public Integer f34171d3;
    @a
    @c(alternate = {"GameCenterBlocked"}, value = "gameCenterBlocked")

    /* renamed from: e0  reason: collision with root package name */
    public Boolean f34172e0;
    @a
    @c(alternate = {"PasscodeMinimumLength"}, value = "passcodeMinimumLength")

    /* renamed from: e3  reason: collision with root package name */
    public Integer f34173e3;
    @a
    @c(alternate = {"GamingBlockGameCenterFriends"}, value = "gamingBlockGameCenterFriends")

    /* renamed from: f0  reason: collision with root package name */
    public Boolean f34174f0;
    @a
    @c(alternate = {"PasscodeMinutesOfInactivityBeforeLock"}, value = "passcodeMinutesOfInactivityBeforeLock")

    /* renamed from: f3  reason: collision with root package name */
    public Integer f34175f3;
    @a
    @c(alternate = {"GamingBlockMultiplayer"}, value = "gamingBlockMultiplayer")

    /* renamed from: g0  reason: collision with root package name */
    public Boolean f34176g0;
    @a
    @c(alternate = {"PasscodeMinutesOfInactivityBeforeScreenTimeout"}, value = "passcodeMinutesOfInactivityBeforeScreenTimeout")

    /* renamed from: g3  reason: collision with root package name */
    public Integer f34177g3;
    @a
    @c(alternate = {"HostPairingBlocked"}, value = "hostPairingBlocked")

    /* renamed from: h0  reason: collision with root package name */
    public Boolean f34178h0;
    @a
    @c(alternate = {"PasscodePreviousPasscodeBlockCount"}, value = "passcodePreviousPasscodeBlockCount")

    /* renamed from: h3  reason: collision with root package name */
    public Integer f34179h3;
    @a
    @c(alternate = {"IBooksStoreBlocked"}, value = "iBooksStoreBlocked")

    /* renamed from: i0  reason: collision with root package name */
    public Boolean f34180i0;
    @a
    @c(alternate = {"PasscodeRequired"}, value = "passcodeRequired")

    /* renamed from: i3  reason: collision with root package name */
    public Boolean f34181i3;
    @a
    @c(alternate = {"IBooksStoreBlockErotica"}, value = "iBooksStoreBlockErotica")

    /* renamed from: j0  reason: collision with root package name */
    public Boolean f34182j0;
    @a
    @c(alternate = {"PasscodeRequiredType"}, value = "passcodeRequiredType")

    /* renamed from: j3  reason: collision with root package name */
    public RequiredPasswordType f34183j3;
    @a
    @c(alternate = {"ICloudBlockActivityContinuation"}, value = "iCloudBlockActivityContinuation")

    /* renamed from: k0  reason: collision with root package name */
    public Boolean f34184k0;
    @a
    @c(alternate = {"PasscodeSignInFailureCountBeforeWipe"}, value = "passcodeSignInFailureCountBeforeWipe")

    /* renamed from: k3  reason: collision with root package name */
    public Integer f34185k3;
    @a
    @c(alternate = {"ICloudBlockBackup"}, value = "iCloudBlockBackup")

    /* renamed from: l0  reason: collision with root package name */
    public Boolean f34186l0;
    @a
    @c(alternate = {"PodcastsBlocked"}, value = "podcastsBlocked")

    /* renamed from: l3  reason: collision with root package name */
    public Boolean f34187l3;
    @a
    @c(alternate = {"ICloudBlockDocumentSync"}, value = "iCloudBlockDocumentSync")

    /* renamed from: m0  reason: collision with root package name */
    public Boolean f34188m0;
    @a
    @c(alternate = {"SafariBlockAutofill"}, value = "safariBlockAutofill")

    /* renamed from: m3  reason: collision with root package name */
    public Boolean f34189m3;
    @a
    @c(alternate = {"ICloudBlockManagedAppsSync"}, value = "iCloudBlockManagedAppsSync")

    /* renamed from: n0  reason: collision with root package name */
    public Boolean f34190n0;
    @a
    @c(alternate = {"SafariBlocked"}, value = "safariBlocked")

    /* renamed from: n3  reason: collision with root package name */
    public Boolean f34191n3;
    @a
    @c(alternate = {"AccountBlockModification"}, value = "accountBlockModification")

    /* renamed from: o  reason: collision with root package name */
    public Boolean f34192o;
    @a
    @c(alternate = {"ICloudBlockPhotoLibrary"}, value = "iCloudBlockPhotoLibrary")

    /* renamed from: o0  reason: collision with root package name */
    public Boolean f34193o0;
    @a
    @c(alternate = {"SafariBlockJavaScript"}, value = "safariBlockJavaScript")

    /* renamed from: o3  reason: collision with root package name */
    public Boolean f34194o3;
    @a
    @c(alternate = {"ActivationLockAllowWhenSupervised"}, value = "activationLockAllowWhenSupervised")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f34195p;
    @a
    @c(alternate = {"ICloudBlockPhotoStreamSync"}, value = "iCloudBlockPhotoStreamSync")

    /* renamed from: p0  reason: collision with root package name */
    public Boolean f34196p0;
    @a
    @c(alternate = {"SafariBlockPopups"}, value = "safariBlockPopups")

    /* renamed from: p3  reason: collision with root package name */
    public Boolean f34197p3;
    @a
    @c(alternate = {"AirDropBlocked"}, value = "airDropBlocked")

    /* renamed from: q  reason: collision with root package name */
    public Boolean f34198q;
    @a
    @c(alternate = {"ICloudBlockSharedPhotoStream"}, value = "iCloudBlockSharedPhotoStream")

    /* renamed from: q0  reason: collision with root package name */
    public Boolean f34199q0;
    @a
    @c(alternate = {"SafariCookieSettings"}, value = "safariCookieSettings")

    /* renamed from: q3  reason: collision with root package name */
    public WebBrowserCookieSettings f34200q3;
    @a
    @c(alternate = {"AirDropForceUnmanagedDropTarget"}, value = "airDropForceUnmanagedDropTarget")

    /* renamed from: r  reason: collision with root package name */
    public Boolean f34201r;
    @a
    @c(alternate = {"ICloudRequireEncryptedBackup"}, value = "iCloudRequireEncryptedBackup")

    /* renamed from: r0  reason: collision with root package name */
    public Boolean f34202r0;
    @a
    @c(alternate = {"SafariManagedDomains"}, value = "safariManagedDomains")

    /* renamed from: r3  reason: collision with root package name */
    public java.util.List<String> f34203r3;
    @a
    @c(alternate = {"AirPlayForcePairingPasswordForOutgoingRequests"}, value = "airPlayForcePairingPasswordForOutgoingRequests")

    /* renamed from: s  reason: collision with root package name */
    public Boolean f34204s;
    @a
    @c(alternate = {"ITunesBlockExplicitContent"}, value = "iTunesBlockExplicitContent")

    /* renamed from: s0  reason: collision with root package name */
    public Boolean f34205s0;
    @a
    @c(alternate = {"SafariPasswordAutoFillDomains"}, value = "safariPasswordAutoFillDomains")

    /* renamed from: s3  reason: collision with root package name */
    public java.util.List<String> f34206s3;
    @a
    @c(alternate = {"AppleNewsBlocked"}, value = "appleNewsBlocked")

    /* renamed from: t  reason: collision with root package name */
    public Boolean f34207t;
    @a
    @c(alternate = {"ITunesBlockMusicService"}, value = "iTunesBlockMusicService")

    /* renamed from: t0  reason: collision with root package name */
    public Boolean f34208t0;
    @a
    @c(alternate = {"SafariRequireFraudWarning"}, value = "safariRequireFraudWarning")

    /* renamed from: t3  reason: collision with root package name */
    public Boolean f34209t3;
    @a
    @c(alternate = {"AppleWatchBlockPairing"}, value = "appleWatchBlockPairing")

    /* renamed from: u  reason: collision with root package name */
    public Boolean f34210u;
    @a
    @c(alternate = {"ITunesBlockRadio"}, value = "iTunesBlockRadio")

    /* renamed from: u0  reason: collision with root package name */
    public Boolean f34211u0;
    @a
    @c(alternate = {"ScreenCaptureBlocked"}, value = "screenCaptureBlocked")

    /* renamed from: u3  reason: collision with root package name */
    public Boolean f34212u3;
    @a
    @c(alternate = {"AppleWatchForceWristDetection"}, value = "appleWatchForceWristDetection")

    /* renamed from: v  reason: collision with root package name */
    public Boolean f34213v;
    @a
    @c(alternate = {"KeyboardBlockAutoCorrect"}, value = "keyboardBlockAutoCorrect")

    /* renamed from: v0  reason: collision with root package name */
    public Boolean f34214v0;
    @a
    @c(alternate = {"SiriBlocked"}, value = "siriBlocked")

    /* renamed from: v3  reason: collision with root package name */
    public Boolean f34215v3;
    @a
    @c(alternate = {"AppsSingleAppModeList"}, value = "appsSingleAppModeList")

    /* renamed from: w  reason: collision with root package name */
    public java.util.List<AppListItem> f34216w;
    @a
    @c(alternate = {"KeyboardBlockDictation"}, value = "keyboardBlockDictation")

    /* renamed from: w0  reason: collision with root package name */
    public Boolean f34217w0;
    @a
    @c(alternate = {"SiriBlockedWhenLocked"}, value = "siriBlockedWhenLocked")

    /* renamed from: w3  reason: collision with root package name */
    public Boolean f34218w3;
    @a
    @c(alternate = {"AppStoreBlockAutomaticDownloads"}, value = "appStoreBlockAutomaticDownloads")

    /* renamed from: x  reason: collision with root package name */
    public Boolean f34219x;
    @a
    @c(alternate = {"KeyboardBlockPredictive"}, value = "keyboardBlockPredictive")

    /* renamed from: x0  reason: collision with root package name */
    public Boolean f34220x0;
    @a
    @c(alternate = {"SiriBlockUserGeneratedContent"}, value = "siriBlockUserGeneratedContent")

    /* renamed from: x3  reason: collision with root package name */
    public Boolean f34221x3;
    @a
    @c(alternate = {"AppStoreBlocked"}, value = "appStoreBlocked")

    /* renamed from: y  reason: collision with root package name */
    public Boolean f34222y;
    @a
    @c(alternate = {"KeyboardBlockShortcuts"}, value = "keyboardBlockShortcuts")

    /* renamed from: y0  reason: collision with root package name */
    public Boolean f34223y0;
    @a
    @c(alternate = {"SiriRequireProfanityFilter"}, value = "siriRequireProfanityFilter")

    /* renamed from: y3  reason: collision with root package name */
    public Boolean f34224y3;
    @a
    @c(alternate = {"AppStoreBlockInAppPurchases"}, value = "appStoreBlockInAppPurchases")

    /* renamed from: z  reason: collision with root package name */
    public Boolean f34225z;
    @a
    @c(alternate = {"KeyboardBlockSpellCheck"}, value = "keyboardBlockSpellCheck")

    /* renamed from: z0  reason: collision with root package name */
    public Boolean f34226z0;
    @a
    @c(alternate = {"SpotlightBlockInternetResults"}, value = "spotlightBlockInternetResults")

    /* renamed from: z3  reason: collision with root package name */
    public Boolean f34227z3;

    @Override // com.microsoft.graph.models.DeviceConfiguration, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
