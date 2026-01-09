package com.microsoft.identity.common.components;

import com.microsoft.identity.common.java.commands.ICommand;
import com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters;
import com.microsoft.identity.common.java.crypto.CryptoSuite;
import com.microsoft.identity.common.java.crypto.IDevicePopManager;
import com.microsoft.identity.common.java.crypto.IKeyAccessor;
import com.microsoft.identity.common.java.crypto.SecureHardwareState;
import com.microsoft.identity.common.java.interfaces.IPopManagerSupplier;
import com.microsoft.identity.common.java.interfaces.PlatformComponents;
import com.microsoft.identity.common.java.net.DefaultHttpClientWrapper;
import com.microsoft.identity.common.java.providers.oauth2.IAuthorizationStrategy;
import com.microsoft.identity.common.java.providers.oauth2.IStateGenerator;
import com.microsoft.identity.common.java.strategies.IAuthorizationStrategyFactory;
import com.microsoft.identity.common.java.ui.BrowserDescriptor;
import com.microsoft.identity.common.java.util.IBroadcaster;
import com.microsoft.identity.common.java.util.IClockSkewManager;
import com.microsoft.identity.common.java.util.IPlatformUtil;
import com.microsoft.identity.common.java.util.ported.PropertyBag;
import java.security.cert.Certificate;
import java.util.Date;
import java.util.List;
import javax.net.ssl.KeyManagerFactory;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class MockPlatformComponentsFactory {
    private static final IKeyAccessor NONFUNCTIONAL_ENCRYPTION_MANAGER = new AnonymousClass1();
    private static final IClockSkewManager NONFUNCTIONAL_CLOCK_SKEW_MANAGER = new AnonymousClass2();
    public static final IBroadcaster NONFUNCTIONAL_BROADCASTER = new a();
    public static final IPopManagerSupplier NONFUNCTIONAL_POP_MANAGER_LOADER = new AnonymousClass3();
    public static final IAuthorizationStrategyFactory NON_FUNCTIONAL_AUTH_STRATEGY_FACTORY = new b();
    public static final IStateGenerator NON_FUNCTIONAL_STATE_GENERATOR = new AnonymousClass4();
    public static final IPlatformUtil NON_FUNCTIONAL_PLATFORM_UTIL = new AnonymousClass5();

    /* renamed from: com.microsoft.identity.common.components.MockPlatformComponentsFactory$1 */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements IKeyAccessor {
        AnonymousClass1() {
        }

        @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
        public byte[] decrypt(byte[] bArr) {
            throw new UnsupportedOperationException();
        }

        @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
        public byte[] encrypt(byte[] bArr) {
            throw new UnsupportedOperationException();
        }

        @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
        public IKeyAccessor generateDerivedKey(byte[] bArr, byte[] bArr2, CryptoSuite cryptoSuite) {
            throw new UnsupportedOperationException();
        }

        @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
        public Certificate[] getCertificateChain() {
            throw new UnsupportedOperationException();
        }

        @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
        public SecureHardwareState getSecureHardwareState() {
            throw new UnsupportedOperationException();
        }

        @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
        public byte[] getThumbprint() {
            throw new UnsupportedOperationException();
        }

        @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
        public byte[] sign(byte[] bArr) {
            throw new UnsupportedOperationException();
        }

        @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
        public boolean verify(byte[] bArr, byte[] bArr2) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: com.microsoft.identity.common.components.MockPlatformComponentsFactory$2 */
    /* loaded from: classes4.dex */
    class AnonymousClass2 implements IClockSkewManager {
        AnonymousClass2() {
        }

        @Override // com.microsoft.identity.common.java.util.IClockSkewManager
        public Date getAdjustedReferenceTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.microsoft.identity.common.java.util.IClockSkewManager
        public Date getCurrentClientTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.microsoft.identity.common.java.util.IClockSkewManager
        public long getSkewMillis() {
            throw new UnsupportedOperationException();
        }

        @Override // com.microsoft.identity.common.java.util.IClockSkewManager
        public void onTimestampReceived(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.microsoft.identity.common.java.util.IClockSkewManager
        public Date toClientTime(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.microsoft.identity.common.java.util.IClockSkewManager
        public Date toReferenceTime(long j10) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: com.microsoft.identity.common.components.MockPlatformComponentsFactory$3 */
    /* loaded from: classes4.dex */
    class AnonymousClass3 implements IPopManagerSupplier {
        AnonymousClass3() {
        }

        @Override // com.microsoft.identity.common.java.interfaces.IPopManagerSupplier
        @NonNull
        public IDevicePopManager getDevicePopManager(String str) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: com.microsoft.identity.common.components.MockPlatformComponentsFactory$4 */
    /* loaded from: classes4.dex */
    class AnonymousClass4 implements IStateGenerator {
        AnonymousClass4() {
        }

        @Override // com.microsoft.identity.common.java.providers.oauth2.IStateGenerator
        @NonNull
        public String generate() {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: com.microsoft.identity.common.components.MockPlatformComponentsFactory$5 */
    /* loaded from: classes4.dex */
    class AnonymousClass5 implements IPlatformUtil {
        AnonymousClass5() {
        }

        @Override // com.microsoft.identity.common.java.util.IPlatformUtil
        public List<BrowserDescriptor> getBrowserSafeListForBroker() {
            throw new UnsupportedOperationException();
        }

        @Override // com.microsoft.identity.common.java.util.IPlatformUtil
        public String getEnrollmentId(@NonNull String str, @NonNull String str2) {
            if (str != null) {
                if (str2 == null) {
                    throw new NullPointerException("packageName is marked non-null but is null");
                }
                throw new UnsupportedOperationException();
            }
            throw new NullPointerException("userId is marked non-null but is null");
        }

        @Override // com.microsoft.identity.common.java.util.IPlatformUtil
        public String getInstalledCompanyPortalVersion() {
            throw new UnsupportedOperationException();
        }

        @Override // com.microsoft.identity.common.java.util.IPlatformUtil
        public long getNanosecondTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.microsoft.identity.common.java.util.IPlatformUtil
        public String getPackageNameFromUid(int i10) {
            return null;
        }

        @Override // com.microsoft.identity.common.java.util.IPlatformUtil
        public KeyManagerFactory getSslContextKeyManagerFactory() {
            throw new UnsupportedOperationException();
        }

        @Override // com.microsoft.identity.common.java.util.IPlatformUtil
        public boolean isValidCallingApp(@NonNull String str, @NonNull String str2) {
            if (str != null) {
                if (str2 == null) {
                    throw new NullPointerException("packageName is marked non-null but is null");
                }
                throw new UnsupportedOperationException();
            }
            throw new NullPointerException("redirectUri is marked non-null but is null");
        }

        @Override // com.microsoft.identity.common.java.util.IPlatformUtil
        public void onReturnCommandResult(@NonNull ICommand<?> iCommand) {
            if (iCommand == null) {
                throw new NullPointerException("command is marked non-null but is null");
            }
            throw new UnsupportedOperationException();
        }

        @Override // com.microsoft.identity.common.java.util.IPlatformUtil
        public void postCommandResult(@NonNull Runnable runnable) {
            if (runnable == null) {
                throw new NullPointerException("runnable is marked non-null but is null");
            }
            throw new UnsupportedOperationException();
        }

        @Override // com.microsoft.identity.common.java.util.IPlatformUtil
        public void removeCookiesFromWebView() {
            throw new UnsupportedOperationException();
        }

        @Override // com.microsoft.identity.common.java.util.IPlatformUtil
        public void throwIfNetworkNotAvailable(boolean z10) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.microsoft.identity.common.java.interfaces.PlatformComponents$PlatformComponentsBuilder] */
    public static PlatformComponents.PlatformComponentsBuilder getNonFunctionalBuilder() {
        PlatformComponents.PlatformComponentsBuilder<?, ?> builder = PlatformComponents.builder();
        builder.storageEncryptionManager(NONFUNCTIONAL_ENCRYPTION_MANAGER).clockSkewManager(NONFUNCTIONAL_CLOCK_SKEW_MANAGER).broadcaster(NONFUNCTIONAL_BROADCASTER).popManagerLoader(NONFUNCTIONAL_POP_MANAGER_LOADER).storageLoader(new InMemoryStorageSupplier()).authorizationStrategyFactory(NON_FUNCTIONAL_AUTH_STRATEGY_FACTORY).stateGenerator(NON_FUNCTIONAL_STATE_GENERATOR).platformUtil(NON_FUNCTIONAL_PLATFORM_UTIL).httpClientWrapper(new DefaultHttpClientWrapper());
        return builder;
    }

    public static /* synthetic */ IAuthorizationStrategy lambda$static$1(InteractiveTokenCommandParameters interactiveTokenCommandParameters) {
        throw new UnsupportedOperationException();
    }

    public static /* synthetic */ void lambda$static$0(String str, PropertyBag propertyBag) {
    }
}
