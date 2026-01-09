package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WindowsPhone81GeneralConfiguration extends DeviceConfiguration {
    @a
    @c(alternate = {"PasswordBlockSimple"}, value = "passwordBlockSimple")
    public Boolean A;
    @a
    @c(alternate = {"PasswordExpirationDays"}, value = "passwordExpirationDays")
    public Integer B;
    @a
    @c(alternate = {"PasswordMinimumCharacterSetCount"}, value = "passwordMinimumCharacterSetCount")
    public Integer C;
    @a
    @c(alternate = {"PasswordMinimumLength"}, value = "passwordMinimumLength")
    public Integer D;
    @a
    @c(alternate = {"PasswordMinutesOfInactivityBeforeScreenTimeout"}, value = "passwordMinutesOfInactivityBeforeScreenTimeout")
    public Integer E;
    @a
    @c(alternate = {"PasswordPreviousPasswordBlockCount"}, value = "passwordPreviousPasswordBlockCount")
    public Integer F;
    @a
    @c(alternate = {"PasswordRequired"}, value = "passwordRequired")
    public Boolean G;
    @a
    @c(alternate = {"PasswordRequiredType"}, value = "passwordRequiredType")
    public RequiredPasswordType H;
    @a
    @c(alternate = {"PasswordSignInFailureCountBeforeFactoryReset"}, value = "passwordSignInFailureCountBeforeFactoryReset")
    public Integer I;
    @a
    @c(alternate = {"ScreenCaptureBlocked"}, value = "screenCaptureBlocked")
    public Boolean J;
    @a
    @c(alternate = {"StorageBlockRemovableStorage"}, value = "storageBlockRemovableStorage")
    public Boolean K;
    @a
    @c(alternate = {"StorageRequireEncryption"}, value = "storageRequireEncryption")
    public Boolean L;
    @a
    @c(alternate = {"WebBrowserBlocked"}, value = "webBrowserBlocked")
    public Boolean M;
    @a
    @c(alternate = {"WifiBlockAutomaticConnectHotspots"}, value = "wifiBlockAutomaticConnectHotspots")
    public Boolean N;
    @a
    @c(alternate = {"WifiBlocked"}, value = "wifiBlocked")
    public Boolean O;
    @a
    @c(alternate = {"WifiBlockHotspotReporting"}, value = "wifiBlockHotspotReporting")
    public Boolean P;
    @a
    @c(alternate = {"WindowsStoreBlocked"}, value = "windowsStoreBlocked")
    public Boolean Q;
    @a
    @c(alternate = {"ApplyOnlyToWindowsPhone81"}, value = "applyOnlyToWindowsPhone81")

    /* renamed from: o  reason: collision with root package name */
    public Boolean f39031o;
    @a
    @c(alternate = {"AppsBlockCopyPaste"}, value = "appsBlockCopyPaste")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f39032p;
    @a
    @c(alternate = {"BluetoothBlocked"}, value = "bluetoothBlocked")

    /* renamed from: q  reason: collision with root package name */
    public Boolean f39033q;
    @a
    @c(alternate = {"CameraBlocked"}, value = "cameraBlocked")

    /* renamed from: r  reason: collision with root package name */
    public Boolean f39034r;
    @a
    @c(alternate = {"CellularBlockWifiTethering"}, value = "cellularBlockWifiTethering")

    /* renamed from: s  reason: collision with root package name */
    public Boolean f39035s;
    @a
    @c(alternate = {"CompliantAppListType"}, value = "compliantAppListType")

    /* renamed from: t  reason: collision with root package name */
    public AppListType f39036t;
    @a
    @c(alternate = {"CompliantAppsList"}, value = "compliantAppsList")

    /* renamed from: u  reason: collision with root package name */
    public java.util.List<AppListItem> f39037u;
    @a
    @c(alternate = {"DiagnosticDataBlockSubmission"}, value = "diagnosticDataBlockSubmission")

    /* renamed from: v  reason: collision with root package name */
    public Boolean f39038v;
    @a
    @c(alternate = {"EmailBlockAddingAccounts"}, value = "emailBlockAddingAccounts")

    /* renamed from: w  reason: collision with root package name */
    public Boolean f39039w;
    @a
    @c(alternate = {"LocationServicesBlocked"}, value = "locationServicesBlocked")

    /* renamed from: x  reason: collision with root package name */
    public Boolean f39040x;
    @a
    @c(alternate = {"MicrosoftAccountBlocked"}, value = "microsoftAccountBlocked")

    /* renamed from: y  reason: collision with root package name */
    public Boolean f39041y;
    @a
    @c(alternate = {"NfcBlocked"}, value = "nfcBlocked")

    /* renamed from: z  reason: collision with root package name */
    public Boolean f39042z;

    @Override // com.microsoft.graph.models.DeviceConfiguration, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
