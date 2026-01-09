package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AndroidGeneralDeviceConfiguration extends DeviceConfiguration {
    @a
    @c(alternate = {"CompliantAppListType"}, value = "compliantAppListType")
    public AppListType A;
    @a
    @c(alternate = {"CompliantAppsList"}, value = "compliantAppsList")
    public java.util.List<AppListItem> B;
    @a
    @c(alternate = {"DeviceSharingAllowed"}, value = "deviceSharingAllowed")
    public Boolean C;
    @a
    @c(alternate = {"DiagnosticDataBlockSubmission"}, value = "diagnosticDataBlockSubmission")
    public Boolean D;
    @a
    @c(alternate = {"FactoryResetBlocked"}, value = "factoryResetBlocked")
    public Boolean E;
    @a
    @c(alternate = {"GoogleAccountBlockAutoSync"}, value = "googleAccountBlockAutoSync")
    public Boolean F;
    @a
    @c(alternate = {"GooglePlayStoreBlocked"}, value = "googlePlayStoreBlocked")
    public Boolean G;
    @a
    @c(alternate = {"KioskModeApps"}, value = "kioskModeApps")
    public java.util.List<AppListItem> H;
    @a
    @c(alternate = {"KioskModeBlockSleepButton"}, value = "kioskModeBlockSleepButton")
    public Boolean I;
    @a
    @c(alternate = {"KioskModeBlockVolumeButtons"}, value = "kioskModeBlockVolumeButtons")
    public Boolean J;
    @a
    @c(alternate = {"LocationServicesBlocked"}, value = "locationServicesBlocked")
    public Boolean K;
    @a
    @c(alternate = {"NfcBlocked"}, value = "nfcBlocked")
    public Boolean L;
    @a
    @c(alternate = {"PasswordBlockFingerprintUnlock"}, value = "passwordBlockFingerprintUnlock")
    public Boolean M;
    @a
    @c(alternate = {"PasswordBlockTrustAgents"}, value = "passwordBlockTrustAgents")
    public Boolean N;
    @a
    @c(alternate = {"PasswordExpirationDays"}, value = "passwordExpirationDays")
    public Integer O;
    @a
    @c(alternate = {"PasswordMinimumLength"}, value = "passwordMinimumLength")
    public Integer P;
    @a
    @c(alternate = {"PasswordMinutesOfInactivityBeforeScreenTimeout"}, value = "passwordMinutesOfInactivityBeforeScreenTimeout")
    public Integer Q;
    @a
    @c(alternate = {"PasswordPreviousPasswordBlockCount"}, value = "passwordPreviousPasswordBlockCount")
    public Integer R;
    @a
    @c(alternate = {"PasswordRequired"}, value = "passwordRequired")
    public Boolean S;
    @a
    @c(alternate = {"PasswordRequiredType"}, value = "passwordRequiredType")
    public AndroidRequiredPasswordType T;
    @a
    @c(alternate = {"PasswordSignInFailureCountBeforeFactoryReset"}, value = "passwordSignInFailureCountBeforeFactoryReset")
    public Integer U;
    @a
    @c(alternate = {"PowerOffBlocked"}, value = "powerOffBlocked")
    public Boolean V;
    @a
    @c(alternate = {"ScreenCaptureBlocked"}, value = "screenCaptureBlocked")
    public Boolean W;
    @a
    @c(alternate = {"SecurityRequireVerifyApps"}, value = "securityRequireVerifyApps")
    public Boolean X;
    @a
    @c(alternate = {"StorageBlockGoogleBackup"}, value = "storageBlockGoogleBackup")
    public Boolean Y;
    @a
    @c(alternate = {"StorageBlockRemovableStorage"}, value = "storageBlockRemovableStorage")
    public Boolean Z;
    @a
    @c(alternate = {"StorageRequireDeviceEncryption"}, value = "storageRequireDeviceEncryption")

    /* renamed from: a0  reason: collision with root package name */
    public Boolean f31201a0;
    @a
    @c(alternate = {"StorageRequireRemovableStorageEncryption"}, value = "storageRequireRemovableStorageEncryption")

    /* renamed from: b0  reason: collision with root package name */
    public Boolean f31202b0;
    @a
    @c(alternate = {"VoiceAssistantBlocked"}, value = "voiceAssistantBlocked")

    /* renamed from: c0  reason: collision with root package name */
    public Boolean f31203c0;
    @a
    @c(alternate = {"VoiceDialingBlocked"}, value = "voiceDialingBlocked")

    /* renamed from: d0  reason: collision with root package name */
    public Boolean f31204d0;
    @a
    @c(alternate = {"WebBrowserBlockAutofill"}, value = "webBrowserBlockAutofill")

    /* renamed from: e0  reason: collision with root package name */
    public Boolean f31205e0;
    @a
    @c(alternate = {"WebBrowserBlocked"}, value = "webBrowserBlocked")

    /* renamed from: f0  reason: collision with root package name */
    public Boolean f31206f0;
    @a
    @c(alternate = {"WebBrowserBlockJavaScript"}, value = "webBrowserBlockJavaScript")

    /* renamed from: g0  reason: collision with root package name */
    public Boolean f31207g0;
    @a
    @c(alternate = {"WebBrowserBlockPopups"}, value = "webBrowserBlockPopups")

    /* renamed from: h0  reason: collision with root package name */
    public Boolean f31208h0;
    @a
    @c(alternate = {"WebBrowserCookieSettings"}, value = "webBrowserCookieSettings")

    /* renamed from: i0  reason: collision with root package name */
    public WebBrowserCookieSettings f31209i0;
    @a
    @c(alternate = {"WiFiBlocked"}, value = "wiFiBlocked")

    /* renamed from: j0  reason: collision with root package name */
    public Boolean f31210j0;
    @a
    @c(alternate = {"AppsBlockClipboardSharing"}, value = "appsBlockClipboardSharing")

    /* renamed from: o  reason: collision with root package name */
    public Boolean f31211o;
    @a
    @c(alternate = {"AppsBlockCopyPaste"}, value = "appsBlockCopyPaste")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f31212p;
    @a
    @c(alternate = {"AppsBlockYouTube"}, value = "appsBlockYouTube")

    /* renamed from: q  reason: collision with root package name */
    public Boolean f31213q;
    @a
    @c(alternate = {"AppsHideList"}, value = "appsHideList")

    /* renamed from: r  reason: collision with root package name */
    public java.util.List<AppListItem> f31214r;
    @a
    @c(alternate = {"AppsInstallAllowList"}, value = "appsInstallAllowList")

    /* renamed from: s  reason: collision with root package name */
    public java.util.List<AppListItem> f31215s;
    @a
    @c(alternate = {"AppsLaunchBlockList"}, value = "appsLaunchBlockList")

    /* renamed from: t  reason: collision with root package name */
    public java.util.List<AppListItem> f31216t;
    @a
    @c(alternate = {"BluetoothBlocked"}, value = "bluetoothBlocked")

    /* renamed from: u  reason: collision with root package name */
    public Boolean f31217u;
    @a
    @c(alternate = {"CameraBlocked"}, value = "cameraBlocked")

    /* renamed from: v  reason: collision with root package name */
    public Boolean f31218v;
    @a
    @c(alternate = {"CellularBlockDataRoaming"}, value = "cellularBlockDataRoaming")

    /* renamed from: w  reason: collision with root package name */
    public Boolean f31219w;
    @a
    @c(alternate = {"CellularBlockMessaging"}, value = "cellularBlockMessaging")

    /* renamed from: x  reason: collision with root package name */
    public Boolean f31220x;
    @a
    @c(alternate = {"CellularBlockVoiceRoaming"}, value = "cellularBlockVoiceRoaming")

    /* renamed from: y  reason: collision with root package name */
    public Boolean f31221y;
    @a
    @c(alternate = {"CellularBlockWiFiTethering"}, value = "cellularBlockWiFiTethering")

    /* renamed from: z  reason: collision with root package name */
    public Boolean f31222z;

    @Override // com.microsoft.graph.models.DeviceConfiguration, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
