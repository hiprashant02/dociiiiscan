package com.onedrive.sdk.core;

import com.onedrive.sdk.authentication.ADALAuthenticator;
import com.onedrive.sdk.authentication.AuthorizationInterceptor;
import com.onedrive.sdk.authentication.DisambiguationAuthenticator;
import com.onedrive.sdk.authentication.IAuthenticator;
import com.onedrive.sdk.authentication.MSAAuthenticator;
import com.onedrive.sdk.concurrency.DefaultExecutors;
import com.onedrive.sdk.concurrency.IExecutors;
import com.onedrive.sdk.http.DefaultHttpProvider;
import com.onedrive.sdk.http.IHttpProvider;
import com.onedrive.sdk.http.IRequestInterceptor;
import com.onedrive.sdk.logger.DefaultLogger;
import com.onedrive.sdk.logger.ILogger;
import com.onedrive.sdk.serializer.DefaultSerializer;
import com.onedrive.sdk.serializer.ISerializer;
/* loaded from: classes3.dex */
public abstract class DefaultClientConfig implements IClientConfig {
    private IAuthenticator mAuthenticator;
    private IExecutors mExecutors;
    private DefaultHttpProvider mHttpProvider;
    private ILogger mLogger;
    private IRequestInterceptor mRequestInterceptor;
    private DefaultSerializer mSerializer;

    /* renamed from: com.onedrive.sdk.core.DefaultClientConfig$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    static class AnonymousClass1 extends DefaultClientConfig {
        AnonymousClass1() {
        }
    }

    /* renamed from: com.onedrive.sdk.core.DefaultClientConfig$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    static class AnonymousClass2 extends DefaultClientConfig {
        AnonymousClass2() {
        }
    }

    public static IClientConfig createWithAuthenticator(IAuthenticator iAuthenticator) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        ((DefaultClientConfig) anonymousClass1).mAuthenticator = iAuthenticator;
        anonymousClass1.getLogger().logDebug("Using provided authenticator");
        return anonymousClass1;
    }

    public static IClientConfig createWithAuthenticators(MSAAuthenticator mSAAuthenticator, ADALAuthenticator aDALAuthenticator) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        ((DefaultClientConfig) anonymousClass2).mAuthenticator = new DisambiguationAuthenticator(mSAAuthenticator, aDALAuthenticator);
        anonymousClass2.getLogger().logDebug("Created DisambiguationAuthenticator");
        return anonymousClass2;
    }

    private IRequestInterceptor getRequestInterceptor() {
        if (this.mRequestInterceptor == null) {
            this.mRequestInterceptor = new AuthorizationInterceptor(getAuthenticator(), getLogger());
        }
        return this.mRequestInterceptor;
    }

    @Override // com.onedrive.sdk.core.IClientConfig
    public IAuthenticator getAuthenticator() {
        return this.mAuthenticator;
    }

    @Override // com.onedrive.sdk.core.IClientConfig
    public IExecutors getExecutors() {
        if (this.mExecutors == null) {
            this.mExecutors = new DefaultExecutors(getLogger());
            this.mLogger.logDebug("Created DefaultExecutors");
        }
        return this.mExecutors;
    }

    @Override // com.onedrive.sdk.core.IClientConfig
    public IHttpProvider getHttpProvider() {
        if (this.mHttpProvider == null) {
            this.mHttpProvider = new DefaultHttpProvider(getSerializer(), getRequestInterceptor(), getExecutors(), getLogger());
            this.mLogger.logDebug("Created DefaultHttpProvider");
        }
        return this.mHttpProvider;
    }

    @Override // com.onedrive.sdk.core.IClientConfig
    public ILogger getLogger() {
        if (this.mLogger == null) {
            DefaultLogger defaultLogger = new DefaultLogger();
            this.mLogger = defaultLogger;
            defaultLogger.logDebug("Created DefaultLogger");
        }
        return this.mLogger;
    }

    @Override // com.onedrive.sdk.core.IClientConfig
    public ISerializer getSerializer() {
        if (this.mSerializer == null) {
            this.mSerializer = new DefaultSerializer(getLogger());
            this.mLogger.logDebug("Created DefaultSerializer");
        }
        return this.mSerializer;
    }
}
