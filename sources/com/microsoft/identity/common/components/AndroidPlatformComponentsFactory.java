package com.microsoft.identity.common.components;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.microsoft.identity.common.crypto.AndroidAuthSdkStorageEncryptionManager;
import com.microsoft.identity.common.internal.net.cache.HttpCache;
import com.microsoft.identity.common.internal.platform.AndroidBroadcaster;
import com.microsoft.identity.common.internal.platform.AndroidDeviceMetadata;
import com.microsoft.identity.common.internal.platform.AndroidPlatformUtil;
import com.microsoft.identity.common.internal.providers.oauth2.AndroidTaskStateGenerator;
import com.microsoft.identity.common.internal.ui.AndroidAuthorizationStrategyFactory;
import com.microsoft.identity.common.java.interfaces.IPlatformComponents;
import com.microsoft.identity.common.java.interfaces.PlatformComponents;
import com.microsoft.identity.common.java.net.DefaultHttpClientWrapper;
import com.microsoft.identity.common.java.platform.Device;
import com.microsoft.identity.common.logging.Logger;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class AndroidPlatformComponentsFactory {
    private static boolean sGlobalStateInitalized = false;

    /* JADX WARN: Type inference failed for: r1v2, types: [com.microsoft.identity.common.java.interfaces.PlatformComponents, com.microsoft.identity.common.java.interfaces.IPlatformComponents] */
    private static IPlatformComponents create(@NonNull Context context, Activity activity, Fragment fragment) {
        if (context != null) {
            initializeGlobalStates(context);
            PlatformComponents.PlatformComponentsBuilder<?, ?> builder = PlatformComponents.builder();
            fillBuilder(builder, context, activity, fragment);
            return builder.build();
        }
        throw new NullPointerException("context is marked non-null but is null");
    }

    public static IPlatformComponents createFromActivity(@NonNull Activity activity, Fragment fragment) {
        if (activity != null) {
            return create(activity.getApplicationContext(), activity, fragment);
        }
        throw new NullPointerException("activity is marked non-null but is null");
    }

    public static IPlatformComponents createFromContext(@NonNull Context context) {
        if (context != null) {
            return create(context, null, null);
        }
        throw new NullPointerException("context is marked non-null but is null");
    }

    private static void fillBuilder(@NonNull PlatformComponents.PlatformComponentsBuilder platformComponentsBuilder, @NonNull Context context, Activity activity, Fragment fragment) {
        if (platformComponentsBuilder != null) {
            if (context != null) {
                platformComponentsBuilder.storageEncryptionManager(new AndroidAuthSdkStorageEncryptionManager(context, null));
                fillBuilderWithBasicImplementations(platformComponentsBuilder, context, activity, fragment);
                return;
            }
            throw new NullPointerException("context is marked non-null but is null");
        }
        throw new NullPointerException("builder is marked non-null but is null");
    }

    public static void fillBuilderWithBasicImplementations(@NonNull PlatformComponents.PlatformComponentsBuilder platformComponentsBuilder, @NonNull Context context, Activity activity, Fragment fragment) {
        if (platformComponentsBuilder != null) {
            if (context != null) {
                platformComponentsBuilder.clockSkewManager(new AndroidClockSkewManager(context)).broadcaster(new AndroidBroadcaster(context)).popManagerLoader(new AndroidPopManagerSupplier(context)).storageLoader(new AndroidStorageSupplier(context)).platformUtil(new AndroidPlatformUtil(context, activity)).httpClientWrapper(new DefaultHttpClientWrapper());
                if (activity != null) {
                    platformComponentsBuilder.authorizationStrategyFactory(AndroidAuthorizationStrategyFactory.builder().context(activity.getApplicationContext()).activity(activity).fragment(fragment).build()).stateGenerator(new AndroidTaskStateGenerator(activity.getTaskId()));
                    return;
                }
                return;
            }
            throw new NullPointerException("context is marked non-null but is null");
        }
        throw new NullPointerException("builder is marked non-null but is null");
    }

    public static synchronized void initializeGlobalStates(@NonNull Context context) {
        synchronized (AndroidPlatformComponentsFactory.class) {
            if (context != null) {
                if (!sGlobalStateInitalized) {
                    HttpCache.initialize(context);
                    Device.setDeviceMetadata(new AndroidDeviceMetadata());
                    Logger.setAndroidLogger();
                    sGlobalStateInitalized = true;
                }
            } else {
                throw new NullPointerException("context is marked non-null but is null");
            }
        }
    }
}
