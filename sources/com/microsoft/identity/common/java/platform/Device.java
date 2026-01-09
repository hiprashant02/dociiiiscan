package com.microsoft.identity.common.java.platform;

import com.microsoft.identity.common.java.logging.DiagnosticContext;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.util.StringUtil;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class Device {
    protected static final String NOT_SET = "NOT_SET";
    private static final String TAG = "Device";
    private static IDeviceMetadata sDeviceMetadata;
    private static final ReentrantReadWriteLock sLock = new ReentrantReadWriteLock();

    /* loaded from: classes4.dex */
    public static final class PlatformIdParameters {
        public static final String BROKER_VERSION = "x-client-brkrver";
        public static final String CPU_PLATFORM = "x-client-CPU";
        public static final String DEVICE_MODEL = "x-client-DM";
        public static final String OS = "x-client-OS";
    }

    public static void clearDeviceMetadata() {
        ReentrantReadWriteLock reentrantReadWriteLock = sLock;
        reentrantReadWriteLock.writeLock().lock();
        try {
            sDeviceMetadata = null;
            reentrantReadWriteLock.writeLock().unlock();
        } catch (Throwable th2) {
            sLock.writeLock().unlock();
            throw th2;
        }
    }

    @NonNull
    public static String getCpu() {
        String str;
        ReentrantReadWriteLock reentrantReadWriteLock = sLock;
        reentrantReadWriteLock.readLock().lock();
        try {
            IDeviceMetadata iDeviceMetadata = sDeviceMetadata;
            if (iDeviceMetadata != null) {
                str = iDeviceMetadata.getCpu();
            } else {
                str = NOT_SET;
            }
            reentrantReadWriteLock.readLock().unlock();
            return str;
        } catch (Throwable th2) {
            sLock.readLock().unlock();
            throw th2;
        }
    }

    @NonNull
    public static String getDeviceDisplayName() {
        return getManufacturer() + getModel();
    }

    @NonNull
    public static String getDeviceType() {
        String str;
        ReentrantReadWriteLock reentrantReadWriteLock = sLock;
        reentrantReadWriteLock.readLock().lock();
        try {
            IDeviceMetadata iDeviceMetadata = sDeviceMetadata;
            if (iDeviceMetadata != null) {
                str = iDeviceMetadata.getDeviceType();
            } else {
                str = NOT_SET;
            }
            reentrantReadWriteLock.readLock().unlock();
            return str;
        } catch (Throwable th2) {
            sLock.readLock().unlock();
            throw th2;
        }
    }

    @NonNull
    public static String getManufacturer() {
        String str;
        ReentrantReadWriteLock reentrantReadWriteLock = sLock;
        reentrantReadWriteLock.readLock().lock();
        try {
            IDeviceMetadata iDeviceMetadata = sDeviceMetadata;
            if (iDeviceMetadata != null) {
                str = iDeviceMetadata.getManufacturer();
            } else {
                str = NOT_SET;
            }
            reentrantReadWriteLock.readLock().unlock();
            return str;
        } catch (Throwable th2) {
            sLock.readLock().unlock();
            throw th2;
        }
    }

    @NonNull
    public static String getModel() {
        String str;
        ReentrantReadWriteLock reentrantReadWriteLock = sLock;
        reentrantReadWriteLock.readLock().lock();
        try {
            IDeviceMetadata iDeviceMetadata = sDeviceMetadata;
            if (iDeviceMetadata != null) {
                str = iDeviceMetadata.getDeviceModel();
            } else {
                str = NOT_SET;
            }
            reentrantReadWriteLock.readLock().unlock();
            return str;
        } catch (Throwable th2) {
            sLock.readLock().unlock();
            throw th2;
        }
    }

    @NonNull
    public static String getOsForDrs() {
        String str;
        ReentrantReadWriteLock reentrantReadWriteLock = sLock;
        reentrantReadWriteLock.readLock().lock();
        try {
            IDeviceMetadata iDeviceMetadata = sDeviceMetadata;
            if (iDeviceMetadata != null) {
                str = iDeviceMetadata.getOsForDrs();
            } else {
                str = NOT_SET;
            }
            reentrantReadWriteLock.readLock().unlock();
            return str;
        } catch (Throwable th2) {
            sLock.readLock().unlock();
            throw th2;
        }
    }

    @NonNull
    public static String getOsForEsts() {
        String str;
        ReentrantReadWriteLock reentrantReadWriteLock = sLock;
        reentrantReadWriteLock.readLock().lock();
        try {
            IDeviceMetadata iDeviceMetadata = sDeviceMetadata;
            if (iDeviceMetadata != null) {
                str = iDeviceMetadata.getOsForEsts();
            } else {
                str = NOT_SET;
            }
            reentrantReadWriteLock.readLock().unlock();
            return str;
        } catch (Throwable th2) {
            sLock.readLock().unlock();
            throw th2;
        }
    }

    @NonNull
    public static Map<String, String> getPlatformIdParameters() {
        ReentrantReadWriteLock reentrantReadWriteLock = sLock;
        reentrantReadWriteLock.readLock().lock();
        try {
            HashMap hashMap = new HashMap();
            IDeviceMetadata iDeviceMetadata = sDeviceMetadata;
            if (iDeviceMetadata != null) {
                hashMap.put("x-client-CPU", iDeviceMetadata.getCpu());
                hashMap.put("x-client-OS", sDeviceMetadata.getOsForEsts());
                hashMap.put("x-client-DM", sDeviceMetadata.getDeviceModel());
            } else {
                hashMap.put("x-client-CPU", NOT_SET);
                hashMap.put("x-client-OS", NOT_SET);
                hashMap.put("x-client-DM", NOT_SET);
            }
            Map<String, String> unmodifiableMap = Collections.unmodifiableMap(hashMap);
            reentrantReadWriteLock.readLock().unlock();
            return unmodifiableMap;
        } catch (Throwable th2) {
            sLock.readLock().unlock();
            throw th2;
        }
    }

    @NonNull
    public static String getProductVersion() {
        String str = DiagnosticContext.INSTANCE.getRequestContext().get("x-client-Ver");
        if (StringUtil.isNullOrEmpty(str)) {
            Logger.warn(TAG + ":getProductVersion", "Product version is not set.", null);
            if (StringUtil.isNullOrEmpty("")) {
                return "1.5.9-default";
            }
            return "-default";
        }
        return str;
    }

    public static void setDeviceMetadata(@NonNull IDeviceMetadata iDeviceMetadata) {
        if (iDeviceMetadata != null) {
            ReentrantReadWriteLock reentrantReadWriteLock = sLock;
            reentrantReadWriteLock.writeLock().lock();
            try {
                sDeviceMetadata = iDeviceMetadata;
                reentrantReadWriteLock.writeLock().unlock();
                return;
            } catch (Throwable th2) {
                sLock.writeLock().unlock();
                throw th2;
            }
        }
        throw new NullPointerException("deviceMetadata is marked non-null but is null");
    }
}
