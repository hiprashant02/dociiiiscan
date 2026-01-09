package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.util.EnumSet;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Win32LobApp extends MobileLobApp {
    @a
    @c(alternate = {"MinimumFreeDiskSpaceInMB"}, value = "minimumFreeDiskSpaceInMB")
    public Integer A;
    @a
    @c(alternate = {"MinimumMemoryInMB"}, value = "minimumMemoryInMB")
    public Integer B;
    @a
    @c(alternate = {"MinimumNumberOfProcessors"}, value = "minimumNumberOfProcessors")
    public Integer C;
    @a
    @c(alternate = {"MinimumSupportedWindowsRelease"}, value = "minimumSupportedWindowsRelease")
    public String D;
    @a
    @c(alternate = {"MsiInformation"}, value = "msiInformation")
    public Win32LobAppMsiInformation E;
    @a
    @c(alternate = {"ReturnCodes"}, value = "returnCodes")
    public java.util.List<Win32LobAppReturnCode> F;
    @a
    @c(alternate = {"Rules"}, value = "rules")
    public java.util.List<Win32LobAppRule> G;
    @a
    @c(alternate = {"SetupFilePath"}, value = "setupFilePath")
    public String H;
    @a
    @c(alternate = {"UninstallCommandLine"}, value = "uninstallCommandLine")
    public String I;
    @a
    @c(alternate = {"ApplicableArchitectures"}, value = "applicableArchitectures")

    /* renamed from: w  reason: collision with root package name */
    public EnumSet<WindowsArchitecture> f38620w;
    @a
    @c(alternate = {"InstallCommandLine"}, value = "installCommandLine")

    /* renamed from: x  reason: collision with root package name */
    public String f38621x;
    @a
    @c(alternate = {"InstallExperience"}, value = "installExperience")

    /* renamed from: y  reason: collision with root package name */
    public Win32LobAppInstallExperience f38622y;
    @a
    @c(alternate = {"MinimumCpuSpeedInMHz"}, value = "minimumCpuSpeedInMHz")

    /* renamed from: z  reason: collision with root package name */
    public Integer f38623z;

    @Override // com.microsoft.graph.models.MobileLobApp, com.microsoft.graph.models.MobileApp, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
