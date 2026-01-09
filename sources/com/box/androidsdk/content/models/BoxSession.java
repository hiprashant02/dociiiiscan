package com.box.androidsdk.content.models;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import com.box.androidsdk.content.BoxException;
import com.box.androidsdk.content.auth.c;
import com.box.androidsdk.content.d;
import com.box.androidsdk.content.f;
import com.box.androidsdk.content.g;
import com.box.androidsdk.content.requests.BoxRequest;
import com.box.sdk.android.R$string;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.File;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import w2.b;
import w2.g;
import w2.h;
/* loaded from: classes.dex */
public class BoxSession extends BoxObject implements c.e {
    private static final transient ThreadPoolExecutor AUTH_CREATION_EXECUTOR = g.b(1, 20, 3600, TimeUnit.SECONDS);
    private static final long serialVersionUID = 8122900496609434013L;
    protected String mAccountEmail;
    private transient Context mApplicationContext;
    protected c.h mAuthInfo;
    protected String mClientId;
    protected String mClientRedirectUrl;
    protected String mClientSecret;
    protected String mDeviceId;
    protected String mDeviceName;
    protected boolean mEnableBoxAppAuthentication;
    protected Long mExpiresAt;
    private String mLastAuthCreationTaskId;
    protected BoxMDMData mMDMData;
    protected c.g mRefreshProvider;
    private transient WeakReference<com.box.androidsdk.content.g<BoxSession>> mRefreshTask;
    private boolean mSuppressAuthErrorUIAfterLogin;
    private String mUserAgent;
    private String mUserId;
    private transient c.e sessionAuthListener;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.box.androidsdk.content.models.BoxSession$3  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$box$androidsdk$content$BoxException$ErrorType;

        static {
            int[] iArr = new int[BoxException.ErrorType.values().length];
            $SwitchMap$com$box$androidsdk$content$BoxException$ErrorType = iArr;
            try {
                iArr[BoxException.ErrorType.NETWORK_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$box$androidsdk$content$BoxException$ErrorType[BoxException.ErrorType.IP_BLOCKED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class BoxSessionAuthCreationRequest extends BoxRequest<BoxSession, BoxSessionAuthCreationRequest> implements c.e {
        private static final long serialVersionUID = 8123965031279971545L;
        private boolean mIsWaitingForLoginUi;
        private final BoxSession mSession;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public static class BoxAuthCreationTask extends com.box.androidsdk.content.g<BoxSession> {
            public BoxAuthCreationTask(Class<BoxSession> cls, BoxRequest boxRequest) {
                super(cls, boxRequest);
            }

            public void bringUiToFrontIfNecessary() {
                BoxRequest boxRequest = this.mRequest;
                if ((boxRequest instanceof BoxSessionAuthCreationRequest) && ((BoxSessionAuthCreationRequest) boxRequest).mIsWaitingForLoginUi) {
                    ((BoxSessionAuthCreationRequest) this.mRequest).mSession.startAuthenticationUI();
                }
            }
        }

        public BoxSessionAuthCreationRequest(BoxSession boxSession, boolean z10) {
            super(null, TokenAuthenticationScheme.SCHEME_DELIMITER, null);
            this.mSession = boxSession;
        }

        private void launchAuthUI() {
            synchronized (this.mSession) {
                this.mIsWaitingForLoginUi = true;
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.box.androidsdk.content.models.BoxSession.BoxSessionAuthCreationRequest.1
                    @Override // java.lang.Runnable
                    public void run() {
                        BoxSessionAuthCreationRequest.this.mSession.getRefreshProvider();
                        BoxSessionAuthCreationRequest.this.mSession.startAuthenticationUI();
                    }
                });
                while (this.mIsWaitingForLoginUi) {
                    try {
                        this.mSession.wait();
                    } catch (InterruptedException unused) {
                        b.a(getClass().getSimpleName(), "could not launch auth UI");
                    }
                }
            }
        }

        private void notifyAuthDone() {
            synchronized (this.mSession) {
                this.mIsWaitingForLoginUi = false;
                this.mSession.notify();
            }
        }

        @Override // com.box.androidsdk.content.requests.BoxRequest
        public boolean equals(Object obj) {
            if ((obj instanceof BoxSessionAuthCreationRequest) && ((BoxSessionAuthCreationRequest) obj).mSession.equals(this.mSession)) {
                return super.equals(obj);
            }
            return false;
        }

        @Override // com.box.androidsdk.content.requests.BoxRequest
        public int hashCode() {
            return this.mSession.hashCode() + super.hashCode();
        }

        @Override // com.box.androidsdk.content.auth.c.e
        public void onAuthCreated(c.h hVar) {
            notifyAuthDone();
        }

        @Override // com.box.androidsdk.content.auth.c.e
        public void onAuthFailure(c.h hVar, Exception exc) {
            notifyAuthDone();
        }

        @Override // com.box.androidsdk.content.requests.BoxRequest
        public com.box.androidsdk.content.g<BoxSession> toTask() {
            return new BoxAuthCreationTask(BoxSession.class, this);
        }

        @Override // com.box.androidsdk.content.requests.BoxRequest
        public BoxSession onSend() {
            synchronized (this.mSession) {
                if (this.mSession.getUser() == null) {
                    if (this.mSession.getAuthInfo() != null && !g.f(this.mSession.getAuthInfo().a()) && this.mSession.getUser() == null) {
                        try {
                            BoxUser boxUser = (BoxUser) new d(this.mSession).c().a(c.f9350h).send();
                            this.mSession.setUserId(boxUser.getId());
                            this.mSession.getAuthInfo().n(boxUser);
                            c.o().w(this.mSession.getAuthInfo(), this.mSession.getApplicationContext());
                            return this.mSession;
                        } catch (BoxException e10) {
                            b.b("BoxSession", "Unable to repair user", e10);
                            if ((e10 instanceof BoxException.RefreshFailure) && ((BoxException.RefreshFailure) e10).g()) {
                                BoxSession.toastString(this.mSession.getApplicationContext(), R$string.boxsdk_error_fatal_refresh);
                            } else if (e10.c() == BoxException.ErrorType.TERMS_OF_SERVICE_REQUIRED) {
                                BoxSession.toastString(this.mSession.getApplicationContext(), R$string.boxsdk_error_terms_of_service);
                            } else {
                                this.mSession.onAuthFailure(null, e10);
                                throw e10;
                            }
                        }
                    }
                    c.o().g(this);
                    launchAuthUI();
                    return this.mSession;
                }
                c.h l10 = c.o().l(this.mSession.getUserId(), this.mSession.getApplicationContext());
                if (l10 != null) {
                    c.h.c(this.mSession.mAuthInfo, l10);
                    if (g.f(this.mSession.getAuthInfo().a()) && g.f(this.mSession.getAuthInfo().g())) {
                        c.o().g(this);
                        launchAuthUI();
                    } else {
                        if (l10.getUser() == null || g.f(l10.getUser().getId())) {
                            try {
                                BoxUser boxUser2 = (BoxUser) new d(this.mSession).c().a(c.f9350h).send();
                                this.mSession.setUserId(boxUser2.getId());
                                this.mSession.getAuthInfo().n(boxUser2);
                                BoxSession boxSession = this.mSession;
                                boxSession.onAuthCreated(boxSession.getAuthInfo());
                                return this.mSession;
                            } catch (BoxException e11) {
                                b.b("BoxSession", "Unable to repair user", e11);
                                if ((e11 instanceof BoxException.RefreshFailure) && ((BoxException.RefreshFailure) e11).g()) {
                                    BoxSession.toastString(this.mSession.getApplicationContext(), R$string.boxsdk_error_fatal_refresh);
                                } else if (e11.c() == BoxException.ErrorType.TERMS_OF_SERVICE_REQUIRED) {
                                    BoxSession.toastString(this.mSession.getApplicationContext(), R$string.boxsdk_error_terms_of_service);
                                } else {
                                    this.mSession.onAuthFailure(null, e11);
                                    throw e11;
                                }
                            }
                        }
                        BoxSession boxSession2 = this.mSession;
                        boxSession2.onAuthCreated(boxSession2.getAuthInfo());
                    }
                } else {
                    this.mSession.mAuthInfo.n(null);
                    launchAuthUI();
                }
                return this.mSession;
            }
        }

        @Override // com.box.androidsdk.content.auth.c.e
        public void onRefreshed(c.h hVar) {
        }

        @Override // com.box.androidsdk.content.auth.c.e
        public void onLoggedOut(c.h hVar, Exception exc) {
        }
    }

    /* loaded from: classes.dex */
    private static class BoxSessionLogoutRequest extends BoxRequest<BoxSession, BoxSessionLogoutRequest> {
        private static final long serialVersionUID = 8123965031279971582L;
        private BoxSession mSession;

        public BoxSessionLogoutRequest(BoxSession boxSession) {
            super(null, TokenAuthenticationScheme.SCHEME_DELIMITER, null);
            this.mSession = boxSession;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.box.androidsdk.content.requests.BoxRequest
        public BoxSession onSend() {
            synchronized (this.mSession) {
                if (this.mSession.getUser() != null) {
                    c.o().v(this.mSession);
                    this.mSession.getAuthInfo().p();
                    this.mSession.setUserId(null);
                }
            }
            return this.mSession;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class BoxSessionRefreshRequest extends BoxRequest<BoxSession, BoxSessionRefreshRequest> {
        private static final long serialVersionUID = 8123965031279971587L;
        private BoxSession mSession;

        public BoxSessionRefreshRequest(BoxSession boxSession) {
            super(null, TokenAuthenticationScheme.SCHEME_DELIMITER, null);
            this.mSession = boxSession;
        }

        @Override // com.box.androidsdk.content.requests.BoxRequest
        public BoxSession onSend() {
            try {
                c.o().z(this.mSession).get();
            } catch (Exception e10) {
                b.b("BoxSession", "Unable to repair user", e10);
                Exception exc = e10.getCause() instanceof BoxException ? (Exception) e10.getCause() : e10;
                if (exc instanceof BoxException) {
                    if (this.mSession.mSuppressAuthErrorUIAfterLogin) {
                        this.mSession.onAuthFailure(null, exc);
                    } else if ((exc instanceof BoxException.RefreshFailure) && ((BoxException.RefreshFailure) exc).g()) {
                        BoxSession.toastString(this.mSession.getApplicationContext(), R$string.boxsdk_error_fatal_refresh);
                        this.mSession.startAuthenticationUI();
                        BoxSession boxSession = this.mSession;
                        boxSession.onAuthFailure(boxSession.getAuthInfo(), exc);
                        throw ((BoxException) exc);
                    } else if (((BoxException) e10).c() == BoxException.ErrorType.TERMS_OF_SERVICE_REQUIRED) {
                        BoxSession.toastString(this.mSession.getApplicationContext(), R$string.boxsdk_error_terms_of_service);
                        this.mSession.startAuthenticationUI();
                        BoxSession boxSession2 = this.mSession;
                        boxSession2.onAuthFailure(boxSession2.getAuthInfo(), exc);
                        b.b("BoxSession", "TOS refresh exception ", exc);
                        throw ((BoxException) exc);
                    } else {
                        this.mSession.onAuthFailure(null, exc);
                        throw ((BoxException) exc);
                    }
                } else {
                    throw new BoxException("BoxSessionRefreshRequest failed", exc);
                }
            }
            c.h.c(this.mSession.mAuthInfo, c.o().l(this.mSession.getUserId(), this.mSession.getApplicationContext()));
            return this.mSession;
        }
    }

    public BoxSession(Context context) {
        this(context, getBestStoredUserId(context));
    }

    private static c.h createSimpleBoxAuthenticationInfo(String str) {
        c.h hVar = new c.h();
        hVar.h(str);
        return hVar;
    }

    private void deleteFilesRecursively(File file) {
        File[] listFiles;
        if (file != null) {
            if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
                for (File file2 : listFiles) {
                    deleteFilesRecursively(file2);
                }
            }
            file.delete();
        }
    }

    private static String getBestStoredUserId(Context context) {
        String p10 = c.o().p(context);
        Map<String, c.h> s10 = c.o().s(context);
        if (s10 != null) {
            if (!g.g(p10) && s10.get(p10) != null) {
                return p10;
            }
            if (s10.size() == 1) {
                Iterator<String> it2 = s10.keySet().iterator();
                if (it2.hasNext()) {
                    return it2.next();
                }
                return null;
            }
            return null;
        }
        return null;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        Context context = f.f9382i;
        if (context != null) {
            setApplicationContext(context);
        }
    }

    private boolean sameUser(c.h hVar) {
        if (hVar != null && hVar.getUser() != null && getUserId() != null && getUserId().equals(hVar.getUser().getId())) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void toastString(Context context, int i10) {
        g.o(context, i10, 1);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.defaultWriteObject();
    }

    @Deprecated
    public com.box.androidsdk.content.g<BoxSession> authenticate() {
        return authenticate(getApplicationContext());
    }

    public void clearCache() {
        File[] listFiles;
        File cacheDir = getCacheDir();
        if (cacheDir.exists() && (listFiles = cacheDir.listFiles()) != null) {
            for (File file : listFiles) {
                deleteFilesRecursively(file);
            }
        }
    }

    public Context getApplicationContext() {
        return this.mApplicationContext;
    }

    public c.h getAuthInfo() {
        return this.mAuthInfo;
    }

    public String getBoxAccountEmail() {
        return this.mAccountEmail;
    }

    public File getCacheDir() {
        return new File(getApplicationContext().getFilesDir(), getUserId());
    }

    public String getClientId() {
        return this.mClientId;
    }

    public String getClientSecret() {
        return this.mClientSecret;
    }

    public String getDeviceId() {
        return this.mDeviceId;
    }

    public String getDeviceName() {
        return this.mDeviceName;
    }

    public BoxMDMData getManagementData() {
        return this.mMDMData;
    }

    public String getRedirectUrl() {
        return this.mClientRedirectUrl;
    }

    public c.g getRefreshProvider() {
        c.o().r();
        return null;
    }

    public Long getRefreshTokenExpiresAt() {
        return this.mExpiresAt;
    }

    public BoxUser getUser() {
        return this.mAuthInfo.getUser();
    }

    public String getUserAgent() {
        return this.mUserAgent;
    }

    public String getUserId() {
        return this.mUserId;
    }

    public boolean isEnabledBoxAppAuthentication() {
        return this.mEnableBoxAppAuthentication;
    }

    public com.box.androidsdk.content.g<BoxSession> logout() {
        final com.box.androidsdk.content.g<BoxSession> task = new BoxSessionLogoutRequest(this).toTask();
        new Thread() { // from class: com.box.androidsdk.content.models.BoxSession.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                task.run();
            }
        }.start();
        return task;
    }

    @Override // com.box.androidsdk.content.auth.c.e
    public void onAuthCreated(c.h hVar) {
        if (sameUser(hVar) || getUserId() == null) {
            c.h.c(this.mAuthInfo, hVar);
            if (hVar.getUser() != null) {
                setUserId(hVar.getUser().getId());
            }
            c.e eVar = this.sessionAuthListener;
            if (eVar != null) {
                eVar.onAuthCreated(hVar);
            }
        }
    }

    @Override // com.box.androidsdk.content.auth.c.e
    public void onAuthFailure(c.h hVar, Exception exc) {
        if (sameUser(hVar) || (hVar == null && getUserId() == null)) {
            c.e eVar = this.sessionAuthListener;
            if (eVar != null) {
                eVar.onAuthFailure(hVar, exc);
            }
            if (exc instanceof BoxException) {
                if (AnonymousClass3.$SwitchMap$com$box$androidsdk$content$BoxException$ErrorType[((BoxException) exc).c().ordinal()] == 1) {
                    toastString(this.mApplicationContext, R$string.boxsdk_error_network_connection);
                }
            }
        }
    }

    @Override // com.box.androidsdk.content.auth.c.e
    public void onLoggedOut(c.h hVar, Exception exc) {
        if (sameUser(hVar)) {
            getAuthInfo().p();
            setUserId(null);
            c.e eVar = this.sessionAuthListener;
            if (eVar != null) {
                eVar.onLoggedOut(hVar, exc);
            }
        }
    }

    @Override // com.box.androidsdk.content.auth.c.e
    public void onRefreshed(c.h hVar) {
        if (sameUser(hVar)) {
            c.h.c(this.mAuthInfo, hVar);
            c.e eVar = this.sessionAuthListener;
            if (eVar != null) {
                eVar.onRefreshed(hVar);
            }
        }
    }

    public com.box.androidsdk.content.g<BoxSession> refresh() {
        WeakReference<com.box.androidsdk.content.g<BoxSession>> weakReference = this.mRefreshTask;
        if (weakReference != null && weakReference.get() != null) {
            com.box.androidsdk.content.g<BoxSession> gVar = this.mRefreshTask.get();
            if (!gVar.isCancelled() && !gVar.isDone()) {
                return gVar;
            }
        }
        final com.box.androidsdk.content.g<BoxSession> task = new BoxSessionRefreshRequest(this).toTask();
        new Thread() { // from class: com.box.androidsdk.content.models.BoxSession.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                task.run();
            }
        }.start();
        this.mRefreshTask = new WeakReference<>(task);
        return task;
    }

    public void setApplicationContext(Context context) {
        this.mApplicationContext = context.getApplicationContext();
    }

    protected void setAuthInfo(c.h hVar) {
        if (hVar == null) {
            c.h hVar2 = new c.h();
            this.mAuthInfo = hVar2;
            hVar2.j(this.mClientId);
        } else {
            this.mAuthInfo = hVar;
        }
        if (this.mAuthInfo.getUser() != null && !g.f(this.mAuthInfo.getUser().getId())) {
            setUserId(this.mAuthInfo.getUser().getId());
        } else {
            setUserId(null);
        }
    }

    public void setBoxAccountEmail(String str) {
        this.mAccountEmail = str;
    }

    public void setDeviceId(String str) {
        this.mDeviceId = str;
    }

    public void setDeviceName(String str) {
        this.mDeviceName = str;
    }

    public void setEnableBoxAppAuthentication(boolean z10) {
        this.mEnableBoxAppAuthentication = z10;
    }

    public void setManagementData(BoxMDMData boxMDMData) {
        this.mMDMData = boxMDMData;
    }

    public void setRefreshTokenExpiresAt(long j10) {
        this.mExpiresAt = Long.valueOf(j10);
    }

    public void setSessionAuthListener(c.e eVar) {
        this.sessionAuthListener = eVar;
    }

    protected void setUserId(String str) {
        this.mUserId = str;
    }

    protected void setupSession() {
        boolean z10 = false;
        try {
            Context context = this.mApplicationContext;
            if (context != null && context.getPackageManager() != null) {
                if (f.f9382i == null) {
                    f.f9382i = this.mApplicationContext;
                }
                if ((this.mApplicationContext.getPackageManager().getPackageInfo(this.mApplicationContext.getPackageName(), 0).applicationInfo.flags & 2) != 0) {
                    z10 = true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        f.f9375b = z10;
        c.o().g(this);
    }

    protected void startAuthenticationUI() {
        c.o().B(this);
    }

    public void suppressAuthErrorUIAfterLogin(boolean z10) {
        this.mSuppressAuthErrorUIAfterLogin = z10;
    }

    public boolean suppressesAuthErrorUIAfterLogin() {
        return this.mSuppressAuthErrorUIAfterLogin;
    }

    public BoxSession(Context context, String str) {
        this(context, str, f.f9376c, f.f9377d, f.f9379f);
        if (!g.g(f.f9380g)) {
            setDeviceName(f.f9380g);
        }
        if (g.g(f.f9381h)) {
            return;
        }
        setDeviceName(f.f9381h);
    }

    public com.box.androidsdk.content.g<BoxSession> authenticate(Context context) {
        return authenticate(context, null);
    }

    public com.box.androidsdk.content.g<BoxSession> authenticate(Context context, g.b<BoxSession> bVar) {
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            this.mApplicationContext = applicationContext;
            f.f9382i = applicationContext;
        }
        if (!w2.g.f(this.mLastAuthCreationTaskId)) {
            ThreadPoolExecutor threadPoolExecutor = AUTH_CREATION_EXECUTOR;
            if (threadPoolExecutor instanceof h) {
                Runnable a10 = ((h) threadPoolExecutor).a(this.mLastAuthCreationTaskId);
                if (a10 instanceof BoxSessionAuthCreationRequest.BoxAuthCreationTask) {
                    BoxSessionAuthCreationRequest.BoxAuthCreationTask boxAuthCreationTask = (BoxSessionAuthCreationRequest.BoxAuthCreationTask) a10;
                    if (bVar != null) {
                        boxAuthCreationTask.addOnCompletedListener(bVar);
                    }
                    boxAuthCreationTask.bringUiToFrontIfNecessary();
                    return boxAuthCreationTask;
                }
            }
        }
        com.box.androidsdk.content.g<BoxSession> task = new BoxSessionAuthCreationRequest(this, this.mEnableBoxAppAuthentication).toTask();
        if (bVar != null) {
            task.addOnCompletedListener(bVar);
        }
        this.mLastAuthCreationTaskId = task.toString();
        AUTH_CREATION_EXECUTOR.execute(task);
        return task;
    }

    public BoxSession(Context context, String str, String str2, String str3, String str4) {
        this.mUserAgent = "com.box.sdk.android/" + f.f9383j;
        this.mApplicationContext = f.f9382i;
        this.mSuppressAuthErrorUIAfterLogin = false;
        this.mEnableBoxAppAuthentication = f.f9378e;
        this.mClientId = str2;
        this.mClientSecret = str3;
        this.mClientRedirectUrl = str4;
        getRefreshProvider();
        if (!w2.g.g(this.mClientId) && !w2.g.g(this.mClientSecret)) {
            this.mApplicationContext = context.getApplicationContext();
            if (!w2.g.g(str)) {
                this.mAuthInfo = c.o().l(str, context);
                this.mUserId = str;
            }
            if (this.mAuthInfo == null) {
                this.mUserId = str;
                this.mAuthInfo = new c.h();
            }
            this.mAuthInfo.j(this.mClientId);
            setupSession();
            return;
        }
        throw new RuntimeException("Session must have a valid client id and client secret specified.");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BoxSession(BoxSession boxSession) {
        this.mUserAgent = "com.box.sdk.android/" + f.f9383j;
        this.mApplicationContext = f.f9382i;
        this.mSuppressAuthErrorUIAfterLogin = false;
        this.mEnableBoxAppAuthentication = f.f9378e;
        this.mApplicationContext = boxSession.mApplicationContext;
        if (!w2.g.f(boxSession.getUserId())) {
            setUserId(boxSession.getUserId());
        }
        if (!w2.g.f(boxSession.getDeviceId())) {
            setDeviceId(boxSession.getDeviceId());
        }
        if (!w2.g.f(boxSession.getDeviceName())) {
            setDeviceName(boxSession.getDeviceName());
        }
        if (!w2.g.f(boxSession.getBoxAccountEmail())) {
            setBoxAccountEmail(boxSession.getBoxAccountEmail());
        }
        if (boxSession.getManagementData() != null) {
            setManagementData(boxSession.getManagementData());
        }
        if (!w2.g.f(boxSession.getClientId())) {
            this.mClientId = boxSession.mClientId;
        }
        if (!w2.g.f(boxSession.getClientSecret())) {
            this.mClientSecret = boxSession.getClientSecret();
        }
        if (!w2.g.f(boxSession.getRedirectUrl())) {
            this.mClientRedirectUrl = boxSession.getRedirectUrl();
        }
        setAuthInfo(boxSession.getAuthInfo());
        setupSession();
    }

    public <E extends c.g & Serializable> BoxSession(Context context, c.h hVar, E e10) {
        this.mUserAgent = "com.box.sdk.android/" + f.f9383j;
        this.mApplicationContext = f.f9382i;
        this.mSuppressAuthErrorUIAfterLogin = false;
        this.mEnableBoxAppAuthentication = f.f9378e;
        this.mApplicationContext = context.getApplicationContext();
        setAuthInfo(hVar);
        setupSession();
    }

    public <E extends c.g & Serializable> BoxSession(Context context, String str, E e10) {
        this(context, createSimpleBoxAuthenticationInfo(str), e10);
    }
}
