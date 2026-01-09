package com.google.firebase.crashlytics.internal.model;

import com.box.androidsdk.content.models.BoxUser;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.ironsource.b9;
import com.ironsource.da;
import com.ironsource.ge;
import lc.b;
import lc.c;
import lc.d;
import mc.a;
/* loaded from: classes2.dex */
public final class AutoCrashlyticsReportEncoder implements a {
    public static final int CODEGEN_VERSION = 2;
    public static final a CONFIG = new AutoCrashlyticsReportEncoder();

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportApplicationExitInfoEncoder implements c<CrashlyticsReport.ApplicationExitInfo> {
        static final CrashlyticsReportApplicationExitInfoEncoder INSTANCE = new CrashlyticsReportApplicationExitInfoEncoder();
        private static final b PID_DESCRIPTOR = b.d("pid");
        private static final b PROCESSNAME_DESCRIPTOR = b.d("processName");
        private static final b REASONCODE_DESCRIPTOR = b.d("reasonCode");
        private static final b IMPORTANCE_DESCRIPTOR = b.d("importance");
        private static final b PSS_DESCRIPTOR = b.d("pss");
        private static final b RSS_DESCRIPTOR = b.d("rss");
        private static final b TIMESTAMP_DESCRIPTOR = b.d(da.a.f23979d);
        private static final b TRACEFILE_DESCRIPTOR = b.d("traceFile");

        private CrashlyticsReportApplicationExitInfoEncoder() {
        }

        @Override // lc.c
        public void encode(CrashlyticsReport.ApplicationExitInfo applicationExitInfo, d dVar) {
            dVar.add(PID_DESCRIPTOR, applicationExitInfo.getPid());
            dVar.add(PROCESSNAME_DESCRIPTOR, applicationExitInfo.getProcessName());
            dVar.add(REASONCODE_DESCRIPTOR, applicationExitInfo.getReasonCode());
            dVar.add(IMPORTANCE_DESCRIPTOR, applicationExitInfo.getImportance());
            dVar.add(PSS_DESCRIPTOR, applicationExitInfo.getPss());
            dVar.add(RSS_DESCRIPTOR, applicationExitInfo.getRss());
            dVar.add(TIMESTAMP_DESCRIPTOR, applicationExitInfo.getTimestamp());
            dVar.add(TRACEFILE_DESCRIPTOR, applicationExitInfo.getTraceFile());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportCustomAttributeEncoder implements c<CrashlyticsReport.CustomAttribute> {
        static final CrashlyticsReportCustomAttributeEncoder INSTANCE = new CrashlyticsReportCustomAttributeEncoder();
        private static final b KEY_DESCRIPTOR = b.d(b9.h.W);
        private static final b VALUE_DESCRIPTOR = b.d("value");

        private CrashlyticsReportCustomAttributeEncoder() {
        }

        @Override // lc.c
        public void encode(CrashlyticsReport.CustomAttribute customAttribute, d dVar) {
            dVar.add(KEY_DESCRIPTOR, customAttribute.getKey());
            dVar.add(VALUE_DESCRIPTOR, customAttribute.getValue());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportEncoder implements c<CrashlyticsReport> {
        static final CrashlyticsReportEncoder INSTANCE = new CrashlyticsReportEncoder();
        private static final b SDKVERSION_DESCRIPTOR = b.d("sdkVersion");
        private static final b GMPAPPID_DESCRIPTOR = b.d("gmpAppId");
        private static final b PLATFORM_DESCRIPTOR = b.d(ge.G);
        private static final b INSTALLATIONUUID_DESCRIPTOR = b.d("installationUuid");
        private static final b BUILDVERSION_DESCRIPTOR = b.d("buildVersion");
        private static final b DISPLAYVERSION_DESCRIPTOR = b.d("displayVersion");
        private static final b SESSION_DESCRIPTOR = b.d("session");
        private static final b NDKPAYLOAD_DESCRIPTOR = b.d("ndkPayload");

        private CrashlyticsReportEncoder() {
        }

        @Override // lc.c
        public void encode(CrashlyticsReport crashlyticsReport, d dVar) {
            dVar.add(SDKVERSION_DESCRIPTOR, crashlyticsReport.getSdkVersion());
            dVar.add(GMPAPPID_DESCRIPTOR, crashlyticsReport.getGmpAppId());
            dVar.add(PLATFORM_DESCRIPTOR, crashlyticsReport.getPlatform());
            dVar.add(INSTALLATIONUUID_DESCRIPTOR, crashlyticsReport.getInstallationUuid());
            dVar.add(BUILDVERSION_DESCRIPTOR, crashlyticsReport.getBuildVersion());
            dVar.add(DISPLAYVERSION_DESCRIPTOR, crashlyticsReport.getDisplayVersion());
            dVar.add(SESSION_DESCRIPTOR, crashlyticsReport.getSession());
            dVar.add(NDKPAYLOAD_DESCRIPTOR, crashlyticsReport.getNdkPayload());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportFilesPayloadEncoder implements c<CrashlyticsReport.FilesPayload> {
        static final CrashlyticsReportFilesPayloadEncoder INSTANCE = new CrashlyticsReportFilesPayloadEncoder();
        private static final b FILES_DESCRIPTOR = b.d("files");
        private static final b ORGID_DESCRIPTOR = b.d("orgId");

        private CrashlyticsReportFilesPayloadEncoder() {
        }

        @Override // lc.c
        public void encode(CrashlyticsReport.FilesPayload filesPayload, d dVar) {
            dVar.add(FILES_DESCRIPTOR, filesPayload.getFiles());
            dVar.add(ORGID_DESCRIPTOR, filesPayload.getOrgId());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportFilesPayloadFileEncoder implements c<CrashlyticsReport.FilesPayload.File> {
        static final CrashlyticsReportFilesPayloadFileEncoder INSTANCE = new CrashlyticsReportFilesPayloadFileEncoder();
        private static final b FILENAME_DESCRIPTOR = b.d("filename");
        private static final b CONTENTS_DESCRIPTOR = b.d("contents");

        private CrashlyticsReportFilesPayloadFileEncoder() {
        }

        @Override // lc.c
        public void encode(CrashlyticsReport.FilesPayload.File file, d dVar) {
            dVar.add(FILENAME_DESCRIPTOR, file.getFilename());
            dVar.add(CONTENTS_DESCRIPTOR, file.getContents());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionApplicationEncoder implements c<CrashlyticsReport.Session.Application> {
        static final CrashlyticsReportSessionApplicationEncoder INSTANCE = new CrashlyticsReportSessionApplicationEncoder();
        private static final b IDENTIFIER_DESCRIPTOR = b.d("identifier");
        private static final b VERSION_DESCRIPTOR = b.d("version");
        private static final b DISPLAYVERSION_DESCRIPTOR = b.d("displayVersion");
        private static final b ORGANIZATION_DESCRIPTOR = b.d("organization");
        private static final b INSTALLATIONUUID_DESCRIPTOR = b.d("installationUuid");
        private static final b DEVELOPMENTPLATFORM_DESCRIPTOR = b.d("developmentPlatform");
        private static final b DEVELOPMENTPLATFORMVERSION_DESCRIPTOR = b.d("developmentPlatformVersion");

        private CrashlyticsReportSessionApplicationEncoder() {
        }

        @Override // lc.c
        public void encode(CrashlyticsReport.Session.Application application, d dVar) {
            dVar.add(IDENTIFIER_DESCRIPTOR, application.getIdentifier());
            dVar.add(VERSION_DESCRIPTOR, application.getVersion());
            dVar.add(DISPLAYVERSION_DESCRIPTOR, application.getDisplayVersion());
            dVar.add(ORGANIZATION_DESCRIPTOR, application.getOrganization());
            dVar.add(INSTALLATIONUUID_DESCRIPTOR, application.getInstallationUuid());
            dVar.add(DEVELOPMENTPLATFORM_DESCRIPTOR, application.getDevelopmentPlatform());
            dVar.add(DEVELOPMENTPLATFORMVERSION_DESCRIPTOR, application.getDevelopmentPlatformVersion());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionApplicationOrganizationEncoder implements c<CrashlyticsReport.Session.Application.Organization> {
        static final CrashlyticsReportSessionApplicationOrganizationEncoder INSTANCE = new CrashlyticsReportSessionApplicationOrganizationEncoder();
        private static final b CLSID_DESCRIPTOR = b.d("clsId");

        private CrashlyticsReportSessionApplicationOrganizationEncoder() {
        }

        @Override // lc.c
        public void encode(CrashlyticsReport.Session.Application.Organization organization, d dVar) {
            dVar.add(CLSID_DESCRIPTOR, organization.getClsId());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionDeviceEncoder implements c<CrashlyticsReport.Session.Device> {
        static final CrashlyticsReportSessionDeviceEncoder INSTANCE = new CrashlyticsReportSessionDeviceEncoder();
        private static final b ARCH_DESCRIPTOR = b.d("arch");
        private static final b MODEL_DESCRIPTOR = b.d(ge.B);
        private static final b CORES_DESCRIPTOR = b.d("cores");
        private static final b RAM_DESCRIPTOR = b.d("ram");
        private static final b DISKSPACE_DESCRIPTOR = b.d("diskSpace");
        private static final b SIMULATOR_DESCRIPTOR = b.d("simulator");
        private static final b STATE_DESCRIPTOR = b.d("state");
        private static final b MANUFACTURER_DESCRIPTOR = b.d("manufacturer");
        private static final b MODELCLASS_DESCRIPTOR = b.d("modelClass");

        private CrashlyticsReportSessionDeviceEncoder() {
        }

        @Override // lc.c
        public void encode(CrashlyticsReport.Session.Device device, d dVar) {
            dVar.add(ARCH_DESCRIPTOR, device.getArch());
            dVar.add(MODEL_DESCRIPTOR, device.getModel());
            dVar.add(CORES_DESCRIPTOR, device.getCores());
            dVar.add(RAM_DESCRIPTOR, device.getRam());
            dVar.add(DISKSPACE_DESCRIPTOR, device.getDiskSpace());
            dVar.add(SIMULATOR_DESCRIPTOR, device.isSimulator());
            dVar.add(STATE_DESCRIPTOR, device.getState());
            dVar.add(MANUFACTURER_DESCRIPTOR, device.getManufacturer());
            dVar.add(MODELCLASS_DESCRIPTOR, device.getModelClass());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionEncoder implements c<CrashlyticsReport.Session> {
        static final CrashlyticsReportSessionEncoder INSTANCE = new CrashlyticsReportSessionEncoder();
        private static final b GENERATOR_DESCRIPTOR = b.d("generator");
        private static final b IDENTIFIER_DESCRIPTOR = b.d("identifier");
        private static final b STARTEDAT_DESCRIPTOR = b.d("startedAt");
        private static final b ENDEDAT_DESCRIPTOR = b.d("endedAt");
        private static final b CRASHED_DESCRIPTOR = b.d("crashed");
        private static final b APP_DESCRIPTOR = b.d("app");
        private static final b USER_DESCRIPTOR = b.d(BoxUser.TYPE);
        private static final b OS_DESCRIPTOR = b.d(ge.E);
        private static final b DEVICE_DESCRIPTOR = b.d(b9.h.G);
        private static final b EVENTS_DESCRIPTOR = b.d("events");
        private static final b GENERATORTYPE_DESCRIPTOR = b.d("generatorType");

        private CrashlyticsReportSessionEncoder() {
        }

        @Override // lc.c
        public void encode(CrashlyticsReport.Session session, d dVar) {
            dVar.add(GENERATOR_DESCRIPTOR, session.getGenerator());
            dVar.add(IDENTIFIER_DESCRIPTOR, session.getIdentifierUtf8Bytes());
            dVar.add(STARTEDAT_DESCRIPTOR, session.getStartedAt());
            dVar.add(ENDEDAT_DESCRIPTOR, session.getEndedAt());
            dVar.add(CRASHED_DESCRIPTOR, session.isCrashed());
            dVar.add(APP_DESCRIPTOR, session.getApp());
            dVar.add(USER_DESCRIPTOR, session.getUser());
            dVar.add(OS_DESCRIPTOR, session.getOs());
            dVar.add(DEVICE_DESCRIPTOR, session.getDevice());
            dVar.add(EVENTS_DESCRIPTOR, session.getEvents());
            dVar.add(GENERATORTYPE_DESCRIPTOR, session.getGeneratorType());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionEventApplicationEncoder implements c<CrashlyticsReport.Session.Event.Application> {
        static final CrashlyticsReportSessionEventApplicationEncoder INSTANCE = new CrashlyticsReportSessionEventApplicationEncoder();
        private static final b EXECUTION_DESCRIPTOR = b.d("execution");
        private static final b CUSTOMATTRIBUTES_DESCRIPTOR = b.d("customAttributes");
        private static final b INTERNALKEYS_DESCRIPTOR = b.d("internalKeys");
        private static final b BACKGROUND_DESCRIPTOR = b.d("background");
        private static final b UIORIENTATION_DESCRIPTOR = b.d("uiOrientation");

        private CrashlyticsReportSessionEventApplicationEncoder() {
        }

        @Override // lc.c
        public void encode(CrashlyticsReport.Session.Event.Application application, d dVar) {
            dVar.add(EXECUTION_DESCRIPTOR, application.getExecution());
            dVar.add(CUSTOMATTRIBUTES_DESCRIPTOR, application.getCustomAttributes());
            dVar.add(INTERNALKEYS_DESCRIPTOR, application.getInternalKeys());
            dVar.add(BACKGROUND_DESCRIPTOR, application.getBackground());
            dVar.add(UIORIENTATION_DESCRIPTOR, application.getUiOrientation());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder implements c<CrashlyticsReport.Session.Event.Application.Execution.BinaryImage> {
        static final CrashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder INSTANCE = new CrashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder();
        private static final b BASEADDRESS_DESCRIPTOR = b.d("baseAddress");
        private static final b SIZE_DESCRIPTOR = b.d("size");
        private static final b NAME_DESCRIPTOR = b.d("name");
        private static final b UUID_DESCRIPTOR = b.d("uuid");

        private CrashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder() {
        }

        @Override // lc.c
        public void encode(CrashlyticsReport.Session.Event.Application.Execution.BinaryImage binaryImage, d dVar) {
            dVar.add(BASEADDRESS_DESCRIPTOR, binaryImage.getBaseAddress());
            dVar.add(SIZE_DESCRIPTOR, binaryImage.getSize());
            dVar.add(NAME_DESCRIPTOR, binaryImage.getName());
            dVar.add(UUID_DESCRIPTOR, binaryImage.getUuidUtf8Bytes());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionEventApplicationExecutionEncoder implements c<CrashlyticsReport.Session.Event.Application.Execution> {
        static final CrashlyticsReportSessionEventApplicationExecutionEncoder INSTANCE = new CrashlyticsReportSessionEventApplicationExecutionEncoder();
        private static final b THREADS_DESCRIPTOR = b.d("threads");
        private static final b EXCEPTION_DESCRIPTOR = b.d("exception");
        private static final b APPEXITINFO_DESCRIPTOR = b.d("appExitInfo");
        private static final b SIGNAL_DESCRIPTOR = b.d("signal");
        private static final b BINARIES_DESCRIPTOR = b.d("binaries");

        private CrashlyticsReportSessionEventApplicationExecutionEncoder() {
        }

        @Override // lc.c
        public void encode(CrashlyticsReport.Session.Event.Application.Execution execution, d dVar) {
            dVar.add(THREADS_DESCRIPTOR, execution.getThreads());
            dVar.add(EXCEPTION_DESCRIPTOR, execution.getException());
            dVar.add(APPEXITINFO_DESCRIPTOR, execution.getAppExitInfo());
            dVar.add(SIGNAL_DESCRIPTOR, execution.getSignal());
            dVar.add(BINARIES_DESCRIPTOR, execution.getBinaries());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionEventApplicationExecutionExceptionEncoder implements c<CrashlyticsReport.Session.Event.Application.Execution.Exception> {
        static final CrashlyticsReportSessionEventApplicationExecutionExceptionEncoder INSTANCE = new CrashlyticsReportSessionEventApplicationExecutionExceptionEncoder();
        private static final b TYPE_DESCRIPTOR = b.d("type");
        private static final b REASON_DESCRIPTOR = b.d("reason");
        private static final b FRAMES_DESCRIPTOR = b.d("frames");
        private static final b CAUSEDBY_DESCRIPTOR = b.d("causedBy");
        private static final b OVERFLOWCOUNT_DESCRIPTOR = b.d("overflowCount");

        private CrashlyticsReportSessionEventApplicationExecutionExceptionEncoder() {
        }

        @Override // lc.c
        public void encode(CrashlyticsReport.Session.Event.Application.Execution.Exception exception, d dVar) {
            dVar.add(TYPE_DESCRIPTOR, exception.getType());
            dVar.add(REASON_DESCRIPTOR, exception.getReason());
            dVar.add(FRAMES_DESCRIPTOR, exception.getFrames());
            dVar.add(CAUSEDBY_DESCRIPTOR, exception.getCausedBy());
            dVar.add(OVERFLOWCOUNT_DESCRIPTOR, exception.getOverflowCount());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionEventApplicationExecutionSignalEncoder implements c<CrashlyticsReport.Session.Event.Application.Execution.Signal> {
        static final CrashlyticsReportSessionEventApplicationExecutionSignalEncoder INSTANCE = new CrashlyticsReportSessionEventApplicationExecutionSignalEncoder();
        private static final b NAME_DESCRIPTOR = b.d("name");
        private static final b CODE_DESCRIPTOR = b.d("code");
        private static final b ADDRESS_DESCRIPTOR = b.d("address");

        private CrashlyticsReportSessionEventApplicationExecutionSignalEncoder() {
        }

        @Override // lc.c
        public void encode(CrashlyticsReport.Session.Event.Application.Execution.Signal signal, d dVar) {
            dVar.add(NAME_DESCRIPTOR, signal.getName());
            dVar.add(CODE_DESCRIPTOR, signal.getCode());
            dVar.add(ADDRESS_DESCRIPTOR, signal.getAddress());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionEventApplicationExecutionThreadEncoder implements c<CrashlyticsReport.Session.Event.Application.Execution.Thread> {
        static final CrashlyticsReportSessionEventApplicationExecutionThreadEncoder INSTANCE = new CrashlyticsReportSessionEventApplicationExecutionThreadEncoder();
        private static final b NAME_DESCRIPTOR = b.d("name");
        private static final b IMPORTANCE_DESCRIPTOR = b.d("importance");
        private static final b FRAMES_DESCRIPTOR = b.d("frames");

        private CrashlyticsReportSessionEventApplicationExecutionThreadEncoder() {
        }

        @Override // lc.c
        public void encode(CrashlyticsReport.Session.Event.Application.Execution.Thread thread, d dVar) {
            dVar.add(NAME_DESCRIPTOR, thread.getName());
            dVar.add(IMPORTANCE_DESCRIPTOR, thread.getImportance());
            dVar.add(FRAMES_DESCRIPTOR, thread.getFrames());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder implements c<CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame> {
        static final CrashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder INSTANCE = new CrashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder();
        private static final b PC_DESCRIPTOR = b.d("pc");
        private static final b SYMBOL_DESCRIPTOR = b.d("symbol");
        private static final b FILE_DESCRIPTOR = b.d("file");
        private static final b OFFSET_DESCRIPTOR = b.d("offset");
        private static final b IMPORTANCE_DESCRIPTOR = b.d("importance");

        private CrashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder() {
        }

        @Override // lc.c
        public void encode(CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame frame, d dVar) {
            dVar.add(PC_DESCRIPTOR, frame.getPc());
            dVar.add(SYMBOL_DESCRIPTOR, frame.getSymbol());
            dVar.add(FILE_DESCRIPTOR, frame.getFile());
            dVar.add(OFFSET_DESCRIPTOR, frame.getOffset());
            dVar.add(IMPORTANCE_DESCRIPTOR, frame.getImportance());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionEventDeviceEncoder implements c<CrashlyticsReport.Session.Event.Device> {
        static final CrashlyticsReportSessionEventDeviceEncoder INSTANCE = new CrashlyticsReportSessionEventDeviceEncoder();
        private static final b BATTERYLEVEL_DESCRIPTOR = b.d(b9.i.Y);
        private static final b BATTERYVELOCITY_DESCRIPTOR = b.d("batteryVelocity");
        private static final b PROXIMITYON_DESCRIPTOR = b.d("proximityOn");
        private static final b ORIENTATION_DESCRIPTOR = b.d(b9.h.f23634n);
        private static final b RAMUSED_DESCRIPTOR = b.d("ramUsed");
        private static final b DISKUSED_DESCRIPTOR = b.d("diskUsed");

        private CrashlyticsReportSessionEventDeviceEncoder() {
        }

        @Override // lc.c
        public void encode(CrashlyticsReport.Session.Event.Device device, d dVar) {
            dVar.add(BATTERYLEVEL_DESCRIPTOR, device.getBatteryLevel());
            dVar.add(BATTERYVELOCITY_DESCRIPTOR, device.getBatteryVelocity());
            dVar.add(PROXIMITYON_DESCRIPTOR, device.isProximityOn());
            dVar.add(ORIENTATION_DESCRIPTOR, device.getOrientation());
            dVar.add(RAMUSED_DESCRIPTOR, device.getRamUsed());
            dVar.add(DISKUSED_DESCRIPTOR, device.getDiskUsed());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionEventEncoder implements c<CrashlyticsReport.Session.Event> {
        static final CrashlyticsReportSessionEventEncoder INSTANCE = new CrashlyticsReportSessionEventEncoder();
        private static final b TIMESTAMP_DESCRIPTOR = b.d(da.a.f23979d);
        private static final b TYPE_DESCRIPTOR = b.d("type");
        private static final b APP_DESCRIPTOR = b.d("app");
        private static final b DEVICE_DESCRIPTOR = b.d(b9.h.G);
        private static final b LOG_DESCRIPTOR = b.d("log");

        private CrashlyticsReportSessionEventEncoder() {
        }

        @Override // lc.c
        public void encode(CrashlyticsReport.Session.Event event, d dVar) {
            dVar.add(TIMESTAMP_DESCRIPTOR, event.getTimestamp());
            dVar.add(TYPE_DESCRIPTOR, event.getType());
            dVar.add(APP_DESCRIPTOR, event.getApp());
            dVar.add(DEVICE_DESCRIPTOR, event.getDevice());
            dVar.add(LOG_DESCRIPTOR, event.getLog());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionEventLogEncoder implements c<CrashlyticsReport.Session.Event.Log> {
        static final CrashlyticsReportSessionEventLogEncoder INSTANCE = new CrashlyticsReportSessionEventLogEncoder();
        private static final b CONTENT_DESCRIPTOR = b.d("content");

        private CrashlyticsReportSessionEventLogEncoder() {
        }

        @Override // lc.c
        public void encode(CrashlyticsReport.Session.Event.Log log, d dVar) {
            dVar.add(CONTENT_DESCRIPTOR, log.getContent());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionOperatingSystemEncoder implements c<CrashlyticsReport.Session.OperatingSystem> {
        static final CrashlyticsReportSessionOperatingSystemEncoder INSTANCE = new CrashlyticsReportSessionOperatingSystemEncoder();
        private static final b PLATFORM_DESCRIPTOR = b.d(ge.G);
        private static final b VERSION_DESCRIPTOR = b.d("version");
        private static final b BUILDVERSION_DESCRIPTOR = b.d("buildVersion");
        private static final b JAILBROKEN_DESCRIPTOR = b.d("jailbroken");

        private CrashlyticsReportSessionOperatingSystemEncoder() {
        }

        @Override // lc.c
        public void encode(CrashlyticsReport.Session.OperatingSystem operatingSystem, d dVar) {
            dVar.add(PLATFORM_DESCRIPTOR, operatingSystem.getPlatform());
            dVar.add(VERSION_DESCRIPTOR, operatingSystem.getVersion());
            dVar.add(BUILDVERSION_DESCRIPTOR, operatingSystem.getBuildVersion());
            dVar.add(JAILBROKEN_DESCRIPTOR, operatingSystem.isJailbroken());
        }
    }

    /* loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionUserEncoder implements c<CrashlyticsReport.Session.User> {
        static final CrashlyticsReportSessionUserEncoder INSTANCE = new CrashlyticsReportSessionUserEncoder();
        private static final b IDENTIFIER_DESCRIPTOR = b.d("identifier");

        private CrashlyticsReportSessionUserEncoder() {
        }

        @Override // lc.c
        public void encode(CrashlyticsReport.Session.User user, d dVar) {
            dVar.add(IDENTIFIER_DESCRIPTOR, user.getIdentifier());
        }
    }

    private AutoCrashlyticsReportEncoder() {
    }

    @Override // mc.a
    public void configure(mc.b<?> bVar) {
        CrashlyticsReportEncoder crashlyticsReportEncoder = CrashlyticsReportEncoder.INSTANCE;
        bVar.registerEncoder(CrashlyticsReport.class, crashlyticsReportEncoder);
        bVar.registerEncoder(AutoValue_CrashlyticsReport.class, crashlyticsReportEncoder);
        CrashlyticsReportSessionEncoder crashlyticsReportSessionEncoder = CrashlyticsReportSessionEncoder.INSTANCE;
        bVar.registerEncoder(CrashlyticsReport.Session.class, crashlyticsReportSessionEncoder);
        bVar.registerEncoder(AutoValue_CrashlyticsReport_Session.class, crashlyticsReportSessionEncoder);
        CrashlyticsReportSessionApplicationEncoder crashlyticsReportSessionApplicationEncoder = CrashlyticsReportSessionApplicationEncoder.INSTANCE;
        bVar.registerEncoder(CrashlyticsReport.Session.Application.class, crashlyticsReportSessionApplicationEncoder);
        bVar.registerEncoder(AutoValue_CrashlyticsReport_Session_Application.class, crashlyticsReportSessionApplicationEncoder);
        CrashlyticsReportSessionApplicationOrganizationEncoder crashlyticsReportSessionApplicationOrganizationEncoder = CrashlyticsReportSessionApplicationOrganizationEncoder.INSTANCE;
        bVar.registerEncoder(CrashlyticsReport.Session.Application.Organization.class, crashlyticsReportSessionApplicationOrganizationEncoder);
        bVar.registerEncoder(AutoValue_CrashlyticsReport_Session_Application_Organization.class, crashlyticsReportSessionApplicationOrganizationEncoder);
        CrashlyticsReportSessionUserEncoder crashlyticsReportSessionUserEncoder = CrashlyticsReportSessionUserEncoder.INSTANCE;
        bVar.registerEncoder(CrashlyticsReport.Session.User.class, crashlyticsReportSessionUserEncoder);
        bVar.registerEncoder(AutoValue_CrashlyticsReport_Session_User.class, crashlyticsReportSessionUserEncoder);
        CrashlyticsReportSessionOperatingSystemEncoder crashlyticsReportSessionOperatingSystemEncoder = CrashlyticsReportSessionOperatingSystemEncoder.INSTANCE;
        bVar.registerEncoder(CrashlyticsReport.Session.OperatingSystem.class, crashlyticsReportSessionOperatingSystemEncoder);
        bVar.registerEncoder(AutoValue_CrashlyticsReport_Session_OperatingSystem.class, crashlyticsReportSessionOperatingSystemEncoder);
        CrashlyticsReportSessionDeviceEncoder crashlyticsReportSessionDeviceEncoder = CrashlyticsReportSessionDeviceEncoder.INSTANCE;
        bVar.registerEncoder(CrashlyticsReport.Session.Device.class, crashlyticsReportSessionDeviceEncoder);
        bVar.registerEncoder(AutoValue_CrashlyticsReport_Session_Device.class, crashlyticsReportSessionDeviceEncoder);
        CrashlyticsReportSessionEventEncoder crashlyticsReportSessionEventEncoder = CrashlyticsReportSessionEventEncoder.INSTANCE;
        bVar.registerEncoder(CrashlyticsReport.Session.Event.class, crashlyticsReportSessionEventEncoder);
        bVar.registerEncoder(AutoValue_CrashlyticsReport_Session_Event.class, crashlyticsReportSessionEventEncoder);
        CrashlyticsReportSessionEventApplicationEncoder crashlyticsReportSessionEventApplicationEncoder = CrashlyticsReportSessionEventApplicationEncoder.INSTANCE;
        bVar.registerEncoder(CrashlyticsReport.Session.Event.Application.class, crashlyticsReportSessionEventApplicationEncoder);
        bVar.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_Application.class, crashlyticsReportSessionEventApplicationEncoder);
        CrashlyticsReportSessionEventApplicationExecutionEncoder crashlyticsReportSessionEventApplicationExecutionEncoder = CrashlyticsReportSessionEventApplicationExecutionEncoder.INSTANCE;
        bVar.registerEncoder(CrashlyticsReport.Session.Event.Application.Execution.class, crashlyticsReportSessionEventApplicationExecutionEncoder);
        bVar.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_Application_Execution.class, crashlyticsReportSessionEventApplicationExecutionEncoder);
        CrashlyticsReportSessionEventApplicationExecutionThreadEncoder crashlyticsReportSessionEventApplicationExecutionThreadEncoder = CrashlyticsReportSessionEventApplicationExecutionThreadEncoder.INSTANCE;
        bVar.registerEncoder(CrashlyticsReport.Session.Event.Application.Execution.Thread.class, crashlyticsReportSessionEventApplicationExecutionThreadEncoder);
        bVar.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread.class, crashlyticsReportSessionEventApplicationExecutionThreadEncoder);
        CrashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder crashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder = CrashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder.INSTANCE;
        bVar.registerEncoder(CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.class, crashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder);
        bVar.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.class, crashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder);
        CrashlyticsReportSessionEventApplicationExecutionExceptionEncoder crashlyticsReportSessionEventApplicationExecutionExceptionEncoder = CrashlyticsReportSessionEventApplicationExecutionExceptionEncoder.INSTANCE;
        bVar.registerEncoder(CrashlyticsReport.Session.Event.Application.Execution.Exception.class, crashlyticsReportSessionEventApplicationExecutionExceptionEncoder);
        bVar.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception.class, crashlyticsReportSessionEventApplicationExecutionExceptionEncoder);
        CrashlyticsReportApplicationExitInfoEncoder crashlyticsReportApplicationExitInfoEncoder = CrashlyticsReportApplicationExitInfoEncoder.INSTANCE;
        bVar.registerEncoder(CrashlyticsReport.ApplicationExitInfo.class, crashlyticsReportApplicationExitInfoEncoder);
        bVar.registerEncoder(AutoValue_CrashlyticsReport_ApplicationExitInfo.class, crashlyticsReportApplicationExitInfoEncoder);
        CrashlyticsReportSessionEventApplicationExecutionSignalEncoder crashlyticsReportSessionEventApplicationExecutionSignalEncoder = CrashlyticsReportSessionEventApplicationExecutionSignalEncoder.INSTANCE;
        bVar.registerEncoder(CrashlyticsReport.Session.Event.Application.Execution.Signal.class, crashlyticsReportSessionEventApplicationExecutionSignalEncoder);
        bVar.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal.class, crashlyticsReportSessionEventApplicationExecutionSignalEncoder);
        CrashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder crashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder = CrashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder.INSTANCE;
        bVar.registerEncoder(CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.class, crashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder);
        bVar.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage.class, crashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder);
        CrashlyticsReportCustomAttributeEncoder crashlyticsReportCustomAttributeEncoder = CrashlyticsReportCustomAttributeEncoder.INSTANCE;
        bVar.registerEncoder(CrashlyticsReport.CustomAttribute.class, crashlyticsReportCustomAttributeEncoder);
        bVar.registerEncoder(AutoValue_CrashlyticsReport_CustomAttribute.class, crashlyticsReportCustomAttributeEncoder);
        CrashlyticsReportSessionEventDeviceEncoder crashlyticsReportSessionEventDeviceEncoder = CrashlyticsReportSessionEventDeviceEncoder.INSTANCE;
        bVar.registerEncoder(CrashlyticsReport.Session.Event.Device.class, crashlyticsReportSessionEventDeviceEncoder);
        bVar.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_Device.class, crashlyticsReportSessionEventDeviceEncoder);
        CrashlyticsReportSessionEventLogEncoder crashlyticsReportSessionEventLogEncoder = CrashlyticsReportSessionEventLogEncoder.INSTANCE;
        bVar.registerEncoder(CrashlyticsReport.Session.Event.Log.class, crashlyticsReportSessionEventLogEncoder);
        bVar.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_Log.class, crashlyticsReportSessionEventLogEncoder);
        CrashlyticsReportFilesPayloadEncoder crashlyticsReportFilesPayloadEncoder = CrashlyticsReportFilesPayloadEncoder.INSTANCE;
        bVar.registerEncoder(CrashlyticsReport.FilesPayload.class, crashlyticsReportFilesPayloadEncoder);
        bVar.registerEncoder(AutoValue_CrashlyticsReport_FilesPayload.class, crashlyticsReportFilesPayloadEncoder);
        CrashlyticsReportFilesPayloadFileEncoder crashlyticsReportFilesPayloadFileEncoder = CrashlyticsReportFilesPayloadFileEncoder.INSTANCE;
        bVar.registerEncoder(CrashlyticsReport.FilesPayload.File.class, crashlyticsReportFilesPayloadFileEncoder);
        bVar.registerEncoder(AutoValue_CrashlyticsReport_FilesPayload_File.class, crashlyticsReportFilesPayloadFileEncoder);
    }
}
