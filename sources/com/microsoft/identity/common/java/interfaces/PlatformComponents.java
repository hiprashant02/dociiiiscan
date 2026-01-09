package com.microsoft.identity.common.java.interfaces;

import com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage;
import com.microsoft.identity.common.java.crypto.IDevicePopManager;
import com.microsoft.identity.common.java.crypto.IKeyAccessor;
import com.microsoft.identity.common.java.providers.oauth2.IStateGenerator;
import com.microsoft.identity.common.java.strategies.IAuthorizationStrategyFactory;
import com.microsoft.identity.common.java.util.IBroadcaster;
import com.microsoft.identity.common.java.util.IClockSkewManager;
import com.microsoft.identity.common.java.util.IPlatformUtil;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class PlatformComponents implements IPlatformComponents {
    private final IAuthorizationStrategyFactory mAuthorizationStrategyFactory;
    @NonNull
    private final IBroadcaster mBroadcaster;
    @NonNull
    private final IClockSkewManager mClockSkewManager;
    @NonNull
    private final IHttpClientWrapper mHttpClientWrapper;
    @NonNull
    private final IPlatformUtil mPlatformUtil;
    @NonNull
    private final IPopManagerSupplier mPopManagerLoader;
    private final IStateGenerator mStateGenerator;
    @NonNull
    private final IKeyAccessor mStorageEncryptionManager;
    @NonNull
    private final IStorageSupplier mStorageLoader;

    /* loaded from: classes4.dex */
    public static abstract class PlatformComponentsBuilder<C extends PlatformComponents, B extends PlatformComponentsBuilder<C, B>> {
        private IAuthorizationStrategyFactory authorizationStrategyFactory;
        private IBroadcaster broadcaster;
        private IClockSkewManager clockSkewManager;
        private IHttpClientWrapper httpClientWrapper;
        private IPlatformUtil platformUtil;
        private IPopManagerSupplier popManagerLoader;
        private IStateGenerator stateGenerator;
        private IKeyAccessor storageEncryptionManager;
        private IStorageSupplier storageLoader;

        public B authorizationStrategyFactory(IAuthorizationStrategyFactory iAuthorizationStrategyFactory) {
            this.authorizationStrategyFactory = iAuthorizationStrategyFactory;
            return self();
        }

        public B broadcaster(@NonNull IBroadcaster iBroadcaster) {
            if (iBroadcaster != null) {
                this.broadcaster = iBroadcaster;
                return self();
            }
            throw new NullPointerException("broadcaster is marked non-null but is null");
        }

        public abstract C build();

        public B clockSkewManager(@NonNull IClockSkewManager iClockSkewManager) {
            if (iClockSkewManager != null) {
                this.clockSkewManager = iClockSkewManager;
                return self();
            }
            throw new NullPointerException("clockSkewManager is marked non-null but is null");
        }

        public B httpClientWrapper(@NonNull IHttpClientWrapper iHttpClientWrapper) {
            if (iHttpClientWrapper != null) {
                this.httpClientWrapper = iHttpClientWrapper;
                return self();
            }
            throw new NullPointerException("httpClientWrapper is marked non-null but is null");
        }

        public B platformUtil(@NonNull IPlatformUtil iPlatformUtil) {
            if (iPlatformUtil != null) {
                this.platformUtil = iPlatformUtil;
                return self();
            }
            throw new NullPointerException("platformUtil is marked non-null but is null");
        }

        public B popManagerLoader(@NonNull IPopManagerSupplier iPopManagerSupplier) {
            if (iPopManagerSupplier != null) {
                this.popManagerLoader = iPopManagerSupplier;
                return self();
            }
            throw new NullPointerException("popManagerLoader is marked non-null but is null");
        }

        protected abstract B self();

        public B stateGenerator(IStateGenerator iStateGenerator) {
            this.stateGenerator = iStateGenerator;
            return self();
        }

        public B storageEncryptionManager(@NonNull IKeyAccessor iKeyAccessor) {
            if (iKeyAccessor != null) {
                this.storageEncryptionManager = iKeyAccessor;
                return self();
            }
            throw new NullPointerException("storageEncryptionManager is marked non-null but is null");
        }

        public B storageLoader(@NonNull IStorageSupplier iStorageSupplier) {
            if (iStorageSupplier != null) {
                this.storageLoader = iStorageSupplier;
                return self();
            }
            throw new NullPointerException("storageLoader is marked non-null but is null");
        }

        public String toString() {
            return "PlatformComponents.PlatformComponentsBuilder(storageEncryptionManager=" + this.storageEncryptionManager + ", clockSkewManager=" + this.clockSkewManager + ", broadcaster=" + this.broadcaster + ", popManagerLoader=" + this.popManagerLoader + ", storageLoader=" + this.storageLoader + ", authorizationStrategyFactory=" + this.authorizationStrategyFactory + ", stateGenerator=" + this.stateGenerator + ", platformUtil=" + this.platformUtil + ", httpClientWrapper=" + this.httpClientWrapper + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static final class PlatformComponentsBuilderImpl extends PlatformComponentsBuilder<PlatformComponents, PlatformComponentsBuilderImpl> {
        private PlatformComponentsBuilderImpl() {
        }

        @Override // com.microsoft.identity.common.java.interfaces.PlatformComponents.PlatformComponentsBuilder
        public PlatformComponents build() {
            return new PlatformComponents(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.microsoft.identity.common.java.interfaces.PlatformComponents.PlatformComponentsBuilder
        public PlatformComponentsBuilderImpl self() {
            return this;
        }
    }

    protected PlatformComponents(PlatformComponentsBuilder<?, ?> platformComponentsBuilder) {
        IKeyAccessor iKeyAccessor = ((PlatformComponentsBuilder) platformComponentsBuilder).storageEncryptionManager;
        this.mStorageEncryptionManager = iKeyAccessor;
        if (iKeyAccessor != null) {
            IClockSkewManager iClockSkewManager = ((PlatformComponentsBuilder) platformComponentsBuilder).clockSkewManager;
            this.mClockSkewManager = iClockSkewManager;
            if (iClockSkewManager != null) {
                IBroadcaster iBroadcaster = ((PlatformComponentsBuilder) platformComponentsBuilder).broadcaster;
                this.mBroadcaster = iBroadcaster;
                if (iBroadcaster != null) {
                    IPopManagerSupplier iPopManagerSupplier = ((PlatformComponentsBuilder) platformComponentsBuilder).popManagerLoader;
                    this.mPopManagerLoader = iPopManagerSupplier;
                    if (iPopManagerSupplier != null) {
                        IStorageSupplier iStorageSupplier = ((PlatformComponentsBuilder) platformComponentsBuilder).storageLoader;
                        this.mStorageLoader = iStorageSupplier;
                        if (iStorageSupplier != null) {
                            this.mAuthorizationStrategyFactory = ((PlatformComponentsBuilder) platformComponentsBuilder).authorizationStrategyFactory;
                            this.mStateGenerator = ((PlatformComponentsBuilder) platformComponentsBuilder).stateGenerator;
                            IPlatformUtil iPlatformUtil = ((PlatformComponentsBuilder) platformComponentsBuilder).platformUtil;
                            this.mPlatformUtil = iPlatformUtil;
                            if (iPlatformUtil != null) {
                                IHttpClientWrapper iHttpClientWrapper = ((PlatformComponentsBuilder) platformComponentsBuilder).httpClientWrapper;
                                this.mHttpClientWrapper = iHttpClientWrapper;
                                if (iHttpClientWrapper != null) {
                                    return;
                                }
                                throw new NullPointerException("mHttpClientWrapper is marked non-null but is null");
                            }
                            throw new NullPointerException("mPlatformUtil is marked non-null but is null");
                        }
                        throw new NullPointerException("mStorageLoader is marked non-null but is null");
                    }
                    throw new NullPointerException("mPopManagerLoader is marked non-null but is null");
                }
                throw new NullPointerException("mBroadcaster is marked non-null but is null");
            }
            throw new NullPointerException("mClockSkewManager is marked non-null but is null");
        }
        throw new NullPointerException("mStorageEncryptionManager is marked non-null but is null");
    }

    public static PlatformComponentsBuilder<?, ?> builder() {
        return new PlatformComponentsBuilderImpl();
    }

    @Override // com.microsoft.identity.common.java.interfaces.IPlatformComponents
    public IAuthorizationStrategyFactory getAuthorizationStrategyFactory() {
        return this.mAuthorizationStrategyFactory;
    }

    @Override // com.microsoft.identity.common.java.interfaces.IPlatformComponents
    @NonNull
    public IBroadcaster getBroadcaster() {
        return this.mBroadcaster;
    }

    @Override // com.microsoft.identity.common.java.interfaces.IPlatformComponents
    @NonNull
    public IClockSkewManager getClockSkewManager() {
        return this.mClockSkewManager;
    }

    @Override // com.microsoft.identity.common.java.interfaces.IPopManagerSupplier
    @NonNull
    public IDevicePopManager getDefaultDevicePopManager() {
        return this.mPopManagerLoader.getDefaultDevicePopManager();
    }

    @Override // com.microsoft.identity.common.java.interfaces.IPopManagerSupplier
    @NonNull
    public IDevicePopManager getDevicePopManager(String str) {
        return this.mPopManagerLoader.getDevicePopManager(str);
    }

    @Override // com.microsoft.identity.common.java.interfaces.IStorageSupplier
    @NonNull
    public IMultiTypeNameValueStorage getEncryptedFileStore(@NonNull String str, @NonNull IKeyAccessor iKeyAccessor) {
        if (str != null) {
            if (iKeyAccessor != null) {
                return this.mStorageLoader.getEncryptedFileStore(str, iKeyAccessor);
            }
            throw new NullPointerException("helper is marked non-null but is null");
        }
        throw new NullPointerException("storeName is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.IStorageSupplier
    @NonNull
    public <T> INameValueStorage<T> getEncryptedNameValueStore(@NonNull String str, IKeyAccessor iKeyAccessor, @NonNull Class<T> cls) {
        if (str != null) {
            if (cls != null) {
                return this.mStorageLoader.getEncryptedNameValueStore(str, iKeyAccessor, cls);
            }
            throw new NullPointerException("clazz is marked non-null but is null");
        }
        throw new NullPointerException("storeName is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.IStorageSupplier
    @NonNull
    public IMultiTypeNameValueStorage getFileStore(@NonNull String str) {
        if (str != null) {
            return this.mStorageLoader.getFileStore(str);
        }
        throw new NullPointerException("storeName is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.IPlatformComponents
    @NonNull
    public IHttpClientWrapper getHttpClientWrapper() {
        return this.mHttpClientWrapper;
    }

    @Override // com.microsoft.identity.common.java.interfaces.IStorageSupplier
    @NonNull
    public INameValueStorage<String> getMultiProcessStringStore(@NonNull String str) {
        if (str != null) {
            return this.mStorageLoader.getMultiProcessStringStore(str);
        }
        throw new NullPointerException("storeName is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.IStorageSupplier
    @NonNull
    public <T> INameValueStorage<T> getNameValueStore(@NonNull String str, @NonNull Class<T> cls) {
        if (str != null) {
            if (cls != null) {
                return this.mStorageLoader.getNameValueStore(str, cls);
            }
            throw new NullPointerException("clazz is marked non-null but is null");
        }
        throw new NullPointerException("storeName is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.IPlatformComponents
    @NonNull
    public IPlatformUtil getPlatformUtil() {
        return this.mPlatformUtil;
    }

    @NonNull
    public IPopManagerSupplier getPopManagerLoader() {
        return this.mPopManagerLoader;
    }

    @Override // com.microsoft.identity.common.java.interfaces.IPlatformComponents
    public IStateGenerator getStateGenerator() {
        return this.mStateGenerator;
    }

    @Override // com.microsoft.identity.common.java.interfaces.IPlatformComponents
    @NonNull
    public IKeyAccessor getStorageEncryptionManager() {
        return this.mStorageEncryptionManager;
    }

    @NonNull
    public IStorageSupplier getStorageLoader() {
        return this.mStorageLoader;
    }
}
