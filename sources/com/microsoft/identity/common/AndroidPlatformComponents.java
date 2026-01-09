package com.microsoft.identity.common;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.Fragment;
import com.microsoft.identity.common.crypto.AndroidAuthSdkStorageEncryptionManager;
import com.microsoft.identity.common.crypto.AndroidBrokerStorageEncryptionManager;
import com.microsoft.identity.common.internal.cache.SharedPreferencesFileManager;
import com.microsoft.identity.common.internal.net.cache.HttpCache;
import com.microsoft.identity.common.internal.platform.AndroidBroadcaster;
import com.microsoft.identity.common.internal.platform.AndroidDeviceMetadata;
import com.microsoft.identity.common.internal.platform.AndroidDevicePopManager;
import com.microsoft.identity.common.internal.platform.AndroidPlatformUtil;
import com.microsoft.identity.common.internal.providers.oauth2.AndroidTaskStateGenerator;
import com.microsoft.identity.common.internal.ui.AndroidAuthorizationStrategyFactory;
import com.microsoft.identity.common.internal.util.ProcessUtil;
import com.microsoft.identity.common.internal.util.SharedPrefStringNameValueStorage;
import com.microsoft.identity.common.internal.util.SharedPreferenceLongStorage;
import com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage;
import com.microsoft.identity.common.java.crypto.IDevicePopManager;
import com.microsoft.identity.common.java.crypto.IKeyAccessor;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.interfaces.IHttpClientWrapper;
import com.microsoft.identity.common.java.interfaces.INameValueStorage;
import com.microsoft.identity.common.java.interfaces.IPlatformComponents;
import com.microsoft.identity.common.java.net.DefaultHttpClientWrapper;
import com.microsoft.identity.common.java.platform.Device;
import com.microsoft.identity.common.java.providers.oauth2.IStateGenerator;
import com.microsoft.identity.common.java.strategies.IAuthorizationStrategyFactory;
import com.microsoft.identity.common.java.util.ClockSkewManager;
import com.microsoft.identity.common.java.util.IBroadcaster;
import com.microsoft.identity.common.java.util.IClockSkewManager;
import com.microsoft.identity.common.java.util.IPlatformUtil;
import com.microsoft.identity.common.java.util.ported.Predicate;
import com.microsoft.identity.common.logging.Logger;
import java.io.File;
import java.io.IOException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.Iterator;
import java.util.Map;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class AndroidPlatformComponents implements IPlatformComponents {
    private static final String SKEW_PREFERENCES_FILENAME = "com.microsoft.identity.client.clock_correction";
    private static final String TAG = "AndroidPlatformComponents";
    private static boolean sInitialized = false;
    protected final Activity mActivity;
    private IBroadcaster mBroadcaster;
    private IClockSkewManager mClockSkewManager;
    @NonNull
    protected final Context mContext;
    private IDevicePopManager mDefaultDevicePoPManager;
    protected final Fragment mFragment;

    /* renamed from: com.microsoft.identity.common.AndroidPlatformComponents$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements IMultiTypeNameValueStorage {
        final /* synthetic */ SharedPreferences val$sharedPreferences;

        AnonymousClass1(SharedPreferences sharedPreferences) {
            this.val$sharedPreferences = sharedPreferences;
        }

        @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
        public void clear() {
            this.val$sharedPreferences.edit().clear().commit();
        }

        @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
        public boolean contains(String str) {
            return this.val$sharedPreferences.contains(str);
        }

        @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
        public Map<String, String> getAll() {
            return this.val$sharedPreferences.getAll();
        }

        @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
        public Iterator<Map.Entry<String, String>> getAllFilteredByKey(Predicate<String> predicate) {
            return null;
        }

        @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
        public long getLong(String str) {
            try {
                if (!this.val$sharedPreferences.contains(str)) {
                    return 0L;
                }
                return Long.parseLong(this.val$sharedPreferences.getString(str, "0"));
            } catch (NumberFormatException unused) {
                return 0L;
            }
        }

        @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
        public String getString(String str) {
            return this.val$sharedPreferences.getString(str, null);
        }

        @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
        public void putLong(String str, long j10) {
            this.val$sharedPreferences.edit().putString(str, Long.toString(j10)).apply();
        }

        @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
        public void putString(String str, String str2) {
            this.val$sharedPreferences.edit().putString(str, str2).apply();
        }

        @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
        public void remove(String str) {
            this.val$sharedPreferences.edit().remove(str).commit();
        }
    }

    protected AndroidPlatformComponents(@NonNull Context context, Activity activity, Fragment fragment) {
        if (context != null) {
            this.mContext = context;
            this.mActivity = activity;
            this.mFragment = fragment;
            initializeStaticClasses(context);
            return;
        }
        throw new NullPointerException("applicationContext is marked non-null but is null");
    }

    public static AndroidPlatformComponents createFromActivity(@NonNull Activity activity, Fragment fragment) {
        if (activity != null) {
            return new AndroidPlatformComponents(activity.getApplicationContext(), activity, fragment);
        }
        throw new NullPointerException("activity is marked non-null but is null");
    }

    public static AndroidPlatformComponents createFromContext(@NonNull Context context) {
        if (context != null) {
            return new AndroidPlatformComponents(context, null, null);
        }
        throw new NullPointerException("context is marked non-null but is null");
    }

    private static synchronized void initializeStaticClasses(@NonNull Context context) {
        synchronized (AndroidPlatformComponents.class) {
            if (context != null) {
                String str = TAG + ":initializeStaticClasses";
                if (!sInitialized) {
                    Device.setDeviceMetadata(new AndroidDeviceMetadata());
                    Logger.setAndroidLogger();
                    File cacheDir = context.getCacheDir();
                    if (cacheDir != null) {
                        HttpCache.initialize(cacheDir);
                    } else {
                        Logger.warn(str, "Http caching is not enabled because the cache dir is null");
                    }
                    sInitialized = true;
                }
            } else {
                throw new NullPointerException("context is marked non-null but is null");
            }
        }
    }

    @Override // com.microsoft.identity.common.java.interfaces.IPlatformComponents
    @NonNull
    public IAuthorizationStrategyFactory getAuthorizationStrategyFactory() {
        return AndroidAuthorizationStrategyFactory.builder().context(this.mContext).activity(this.mActivity).fragment(this.mFragment).build();
    }

    @Override // com.microsoft.identity.common.java.interfaces.IPlatformComponents
    public synchronized IBroadcaster getBroadcaster() {
        if (this.mBroadcaster == null) {
            this.mBroadcaster = new AndroidBroadcaster(this.mContext);
        }
        return this.mBroadcaster;
    }

    @Override // com.microsoft.identity.common.java.interfaces.IPlatformComponents
    @NonNull
    public synchronized IClockSkewManager getClockSkewManager() {
        if (this.mClockSkewManager == null) {
            this.mClockSkewManager = new ClockSkewManager(new SharedPreferenceLongStorage(SharedPreferencesFileManager.getSharedPreferences(this.mContext, SKEW_PREFERENCES_FILENAME, null)));
        }
        return this.mClockSkewManager;
    }

    @Override // com.microsoft.identity.common.java.interfaces.IPopManagerSupplier
    @NonNull
    public synchronized IDevicePopManager getDefaultDevicePopManager() {
        if (this.mDefaultDevicePoPManager == null) {
            this.mDefaultDevicePoPManager = getDevicePopManager(null);
        }
        return this.mDefaultDevicePoPManager;
    }

    @Override // com.microsoft.identity.common.java.interfaces.IPopManagerSupplier
    @NonNull
    public IDevicePopManager getDevicePopManager(String str) {
        String str2;
        try {
            if (str == null) {
                return new AndroidDevicePopManager(this.mContext);
            }
            return new AndroidDevicePopManager(this.mContext, str);
        } catch (IOException e10) {
            e = e10;
            str2 = "io_error";
            throw new ClientException(str2, "Failed to initialize DevicePoPManager = " + e.getMessage(), e);
        } catch (KeyStoreException e11) {
            e = e11;
            str2 = ClientException.KEYSTORE_NOT_INITIALIZED;
            throw new ClientException(str2, "Failed to initialize DevicePoPManager = " + e.getMessage(), e);
        } catch (NoSuchAlgorithmException e12) {
            e = e12;
            str2 = "no_such_algorithm";
            throw new ClientException(str2, "Failed to initialize DevicePoPManager = " + e.getMessage(), e);
        } catch (CertificateException e13) {
            e = e13;
            str2 = ClientException.CERTIFICATE_LOAD_FAILURE;
            throw new ClientException(str2, "Failed to initialize DevicePoPManager = " + e.getMessage(), e);
        }
    }

    @Override // com.microsoft.identity.common.java.interfaces.IStorageSupplier
    public IMultiTypeNameValueStorage getEncryptedFileStore(@NonNull String str, @NonNull IKeyAccessor iKeyAccessor) {
        if (str != null) {
            if (iKeyAccessor != null) {
                return SharedPreferencesFileManager.getSharedPreferences(this.mContext, str, iKeyAccessor);
            }
            throw new NullPointerException("helper is marked non-null but is null");
        }
        throw new NullPointerException("storeName is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.IStorageSupplier
    public <T> INameValueStorage<T> getEncryptedNameValueStore(@NonNull String str, IKeyAccessor iKeyAccessor, @NonNull Class<T> cls) {
        if (str != null) {
            if (cls != null) {
                SharedPreferencesFileManager sharedPreferences = SharedPreferencesFileManager.getSharedPreferences(this.mContext, str, iKeyAccessor);
                if (Long.class.isAssignableFrom(cls)) {
                    return new SharedPreferenceLongStorage(sharedPreferences);
                }
                if (String.class.isAssignableFrom(cls)) {
                    return new SharedPrefStringNameValueStorage(sharedPreferences);
                }
                throw new UnsupportedOperationException("Only Long and String are natively supported as types");
            }
            throw new NullPointerException("clazz is marked non-null but is null");
        }
        throw new NullPointerException("storeName is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.IStorageSupplier
    public IMultiTypeNameValueStorage getFileStore(@NonNull String str) {
        if (str != null) {
            return SharedPreferencesFileManager.getSharedPreferences(this.mContext, str, null);
        }
        throw new NullPointerException("storeName is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.IPlatformComponents
    @NonNull
    public IHttpClientWrapper getHttpClientWrapper() {
        return new DefaultHttpClientWrapper();
    }

    @Override // com.microsoft.identity.common.java.interfaces.IStorageSupplier
    public INameValueStorage<String> getMultiProcessStringStore(@NonNull String str) {
        if (str != null) {
            return new SharedPrefStringNameValueStorage(new AnonymousClass1(this.mContext.getSharedPreferences(str, 4)));
        }
        throw new NullPointerException("storeName is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.IStorageSupplier
    public <T> INameValueStorage<T> getNameValueStore(@NonNull String str, @NonNull Class<T> cls) {
        if (str != null) {
            if (cls != null) {
                return getEncryptedNameValueStore(str, null, cls);
            }
            throw new NullPointerException("clazz is marked non-null but is null");
        }
        throw new NullPointerException("storeName is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.IPlatformComponents
    @NonNull
    public IPlatformUtil getPlatformUtil() {
        return new AndroidPlatformUtil(this.mContext, this.mActivity);
    }

    @Override // com.microsoft.identity.common.java.interfaces.IPlatformComponents
    @NonNull
    public IStateGenerator getStateGenerator() {
        Activity activity = this.mActivity;
        if (activity != null) {
            return new AndroidTaskStateGenerator(activity.getTaskId());
        }
        throw new IllegalStateException("StateGenerator requires an activity");
    }

    @Override // com.microsoft.identity.common.java.interfaces.IPlatformComponents
    @NonNull
    public IKeyAccessor getStorageEncryptionManager() {
        String str = TAG + ":getStorageEncryptionManager";
        if (ProcessUtil.isBrokerProcess(this.mContext)) {
            Logger.info(str, "Returning AndroidBrokerStorageEncryptionManager");
            return new AndroidBrokerStorageEncryptionManager(this.mContext, null);
        }
        Logger.info(str, "Returning AndroidAuthSdkStorageEncryptionManager");
        return new AndroidAuthSdkStorageEncryptionManager(this.mContext, null);
    }
}
