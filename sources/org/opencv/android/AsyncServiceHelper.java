package org.opencv.android;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import java.io.File;
import java.util.StringTokenizer;
import org.opencv.core.Core;
import wo.a;
/* loaded from: classes5.dex */
class AsyncServiceHelper {
    protected static final int MINIMUM_ENGINE_VERSION = 2;
    protected static final String OPEN_CV_SERVICE_URL = "market://details?id=org.opencv.engine";
    protected static final String TAG = "OpenCVManager/Helper";
    protected static boolean mLibraryInstallationProgress = false;
    protected static boolean mServiceInstallationProgress = false;
    protected Context mAppContext;
    protected a mEngineService;
    protected String mOpenCVersion;
    protected ServiceConnection mServiceConnection = new AnonymousClass3();
    protected LoaderCallbackInterface mUserAppCallback;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.opencv.android.AsyncServiceHelper$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 implements InstallCallbackInterface {
        private LoaderCallbackInterface mUserAppCallback;
        final /* synthetic */ Context val$AppContext;
        final /* synthetic */ LoaderCallbackInterface val$Callback;

        AnonymousClass1(LoaderCallbackInterface loaderCallbackInterface, Context context) {
            this.val$Callback = loaderCallbackInterface;
            this.val$AppContext = context;
            this.mUserAppCallback = loaderCallbackInterface;
        }

        @Override // org.opencv.android.InstallCallbackInterface
        public void cancel() {
            Log.d(AsyncServiceHelper.TAG, "OpenCV library installation was canceled");
            Log.d(AsyncServiceHelper.TAG, "Init finished with status 3");
            Log.d(AsyncServiceHelper.TAG, "Calling using callback");
            this.mUserAppCallback.onManagerConnected(3);
        }

        @Override // org.opencv.android.InstallCallbackInterface
        public String getPackageName() {
            return "OpenCV Manager";
        }

        @Override // org.opencv.android.InstallCallbackInterface
        public void install() {
            Log.d(AsyncServiceHelper.TAG, "Trying to install OpenCV Manager via Google Play");
            if (AsyncServiceHelper.InstallServiceQuiet(this.val$AppContext)) {
                AsyncServiceHelper.mServiceInstallationProgress = true;
                Log.d(AsyncServiceHelper.TAG, "Package installation started");
                return;
            }
            Log.d(AsyncServiceHelper.TAG, "OpenCV package was not installed!");
            Log.d(AsyncServiceHelper.TAG, "Init finished with status 2");
            Log.d(AsyncServiceHelper.TAG, "Unbind from service");
            Log.d(AsyncServiceHelper.TAG, "Calling using callback");
            this.mUserAppCallback.onManagerConnected(2);
        }

        @Override // org.opencv.android.InstallCallbackInterface
        public void wait_install() {
            Log.e(AsyncServiceHelper.TAG, "Instalation was not started! Nothing to wait!");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.opencv.android.AsyncServiceHelper$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass2 implements InstallCallbackInterface {
        private LoaderCallbackInterface mUserAppCallback;
        final /* synthetic */ Context val$AppContext;
        final /* synthetic */ LoaderCallbackInterface val$Callback;

        AnonymousClass2(LoaderCallbackInterface loaderCallbackInterface, Context context) {
            this.val$Callback = loaderCallbackInterface;
            this.val$AppContext = context;
            this.mUserAppCallback = loaderCallbackInterface;
        }

        @Override // org.opencv.android.InstallCallbackInterface
        public void cancel() {
            Log.d(AsyncServiceHelper.TAG, "Wating for OpenCV canceled by user");
            AsyncServiceHelper.mServiceInstallationProgress = false;
            Log.d(AsyncServiceHelper.TAG, "Init finished with status 3");
            Log.d(AsyncServiceHelper.TAG, "Calling using callback");
            this.mUserAppCallback.onManagerConnected(3);
        }

        @Override // org.opencv.android.InstallCallbackInterface
        public String getPackageName() {
            return "OpenCV Manager";
        }

        @Override // org.opencv.android.InstallCallbackInterface
        public void install() {
            Log.e(AsyncServiceHelper.TAG, "Nothing to install we just wait current installation");
        }

        @Override // org.opencv.android.InstallCallbackInterface
        public void wait_install() {
            AsyncServiceHelper.InstallServiceQuiet(this.val$AppContext);
        }
    }

    /* renamed from: org.opencv.android.AsyncServiceHelper$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass3 implements ServiceConnection {

        /* renamed from: org.opencv.android.AsyncServiceHelper$3$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        class AnonymousClass1 implements InstallCallbackInterface {
            AnonymousClass1() {
            }

            @Override // org.opencv.android.InstallCallbackInterface
            public void cancel() {
                Log.d(AsyncServiceHelper.TAG, "OpenCV library installation was canceled");
                Log.d(AsyncServiceHelper.TAG, "Init finished with status 3");
                Log.d(AsyncServiceHelper.TAG, "Unbind from service");
                AsyncServiceHelper asyncServiceHelper = AsyncServiceHelper.this;
                asyncServiceHelper.mAppContext.unbindService(asyncServiceHelper.mServiceConnection);
                Log.d(AsyncServiceHelper.TAG, "Calling using callback");
                AsyncServiceHelper.this.mUserAppCallback.onManagerConnected(3);
            }

            @Override // org.opencv.android.InstallCallbackInterface
            public String getPackageName() {
                return "OpenCV library";
            }

            @Override // org.opencv.android.InstallCallbackInterface
            public void install() {
                Log.d(AsyncServiceHelper.TAG, "Trying to install OpenCV lib via Google Play");
                try {
                    AsyncServiceHelper asyncServiceHelper = AsyncServiceHelper.this;
                    if (asyncServiceHelper.mEngineService.n(asyncServiceHelper.mOpenCVersion)) {
                        AsyncServiceHelper.mLibraryInstallationProgress = true;
                        Log.d(AsyncServiceHelper.TAG, "Package installation statred");
                        Log.d(AsyncServiceHelper.TAG, "Unbind from service");
                        AsyncServiceHelper asyncServiceHelper2 = AsyncServiceHelper.this;
                        asyncServiceHelper2.mAppContext.unbindService(asyncServiceHelper2.mServiceConnection);
                    } else {
                        Log.d(AsyncServiceHelper.TAG, "OpenCV package was not installed!");
                        Log.d(AsyncServiceHelper.TAG, "Init finished with status 2");
                        Log.d(AsyncServiceHelper.TAG, "Unbind from service");
                        AsyncServiceHelper asyncServiceHelper3 = AsyncServiceHelper.this;
                        asyncServiceHelper3.mAppContext.unbindService(asyncServiceHelper3.mServiceConnection);
                        Log.d(AsyncServiceHelper.TAG, "Calling using callback");
                        AsyncServiceHelper.this.mUserAppCallback.onManagerConnected(2);
                    }
                } catch (RemoteException e10) {
                    e10.printStackTrace();
                    Log.d(AsyncServiceHelper.TAG, "Init finished with status 255");
                    Log.d(AsyncServiceHelper.TAG, "Unbind from service");
                    AsyncServiceHelper asyncServiceHelper4 = AsyncServiceHelper.this;
                    asyncServiceHelper4.mAppContext.unbindService(asyncServiceHelper4.mServiceConnection);
                    Log.d(AsyncServiceHelper.TAG, "Calling using callback");
                    AsyncServiceHelper.this.mUserAppCallback.onManagerConnected(LoaderCallbackInterface.INIT_FAILED);
                }
            }

            @Override // org.opencv.android.InstallCallbackInterface
            public void wait_install() {
                Log.e(AsyncServiceHelper.TAG, "Instalation was not started! Nothing to wait!");
            }
        }

        /* renamed from: org.opencv.android.AsyncServiceHelper$3$2  reason: invalid class name */
        /* loaded from: classes5.dex */
        class AnonymousClass2 implements InstallCallbackInterface {
            AnonymousClass2() {
            }

            @Override // org.opencv.android.InstallCallbackInterface
            public void cancel() {
                Log.d(AsyncServiceHelper.TAG, "OpenCV library installation was canceled");
                AsyncServiceHelper.mLibraryInstallationProgress = false;
                Log.d(AsyncServiceHelper.TAG, "Init finished with status 3");
                Log.d(AsyncServiceHelper.TAG, "Unbind from service");
                AsyncServiceHelper asyncServiceHelper = AsyncServiceHelper.this;
                asyncServiceHelper.mAppContext.unbindService(asyncServiceHelper.mServiceConnection);
                Log.d(AsyncServiceHelper.TAG, "Calling using callback");
                AsyncServiceHelper.this.mUserAppCallback.onManagerConnected(3);
            }

            @Override // org.opencv.android.InstallCallbackInterface
            public String getPackageName() {
                return "OpenCV library";
            }

            @Override // org.opencv.android.InstallCallbackInterface
            public void install() {
                Log.e(AsyncServiceHelper.TAG, "Nothing to install we just wait current installation");
            }

            @Override // org.opencv.android.InstallCallbackInterface
            public void wait_install() {
                Log.d(AsyncServiceHelper.TAG, "Waiting for current installation");
                try {
                    AsyncServiceHelper asyncServiceHelper = AsyncServiceHelper.this;
                    if (!asyncServiceHelper.mEngineService.n(asyncServiceHelper.mOpenCVersion)) {
                        Log.d(AsyncServiceHelper.TAG, "OpenCV package was not installed!");
                        Log.d(AsyncServiceHelper.TAG, "Init finished with status 2");
                        Log.d(AsyncServiceHelper.TAG, "Calling using callback");
                        AsyncServiceHelper.this.mUserAppCallback.onManagerConnected(2);
                    } else {
                        Log.d(AsyncServiceHelper.TAG, "Wating for package installation");
                    }
                    Log.d(AsyncServiceHelper.TAG, "Unbind from service");
                    AsyncServiceHelper asyncServiceHelper2 = AsyncServiceHelper.this;
                    asyncServiceHelper2.mAppContext.unbindService(asyncServiceHelper2.mServiceConnection);
                } catch (RemoteException e10) {
                    e10.printStackTrace();
                    Log.d(AsyncServiceHelper.TAG, "Init finished with status 255");
                    Log.d(AsyncServiceHelper.TAG, "Unbind from service");
                    AsyncServiceHelper asyncServiceHelper3 = AsyncServiceHelper.this;
                    asyncServiceHelper3.mAppContext.unbindService(asyncServiceHelper3.mServiceConnection);
                    Log.d(AsyncServiceHelper.TAG, "Calling using callback");
                    AsyncServiceHelper.this.mUserAppCallback.onManagerConnected(LoaderCallbackInterface.INIT_FAILED);
                }
            }
        }

        AnonymousClass3() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.d(AsyncServiceHelper.TAG, "Service connection created");
            AsyncServiceHelper.this.mEngineService = a.AbstractBinderC0743a.T(iBinder);
            a aVar = AsyncServiceHelper.this.mEngineService;
            if (aVar == null) {
                Log.d(AsyncServiceHelper.TAG, "OpenCV Manager Service connection fails. May be service was not installed?");
                AsyncServiceHelper asyncServiceHelper = AsyncServiceHelper.this;
                AsyncServiceHelper.InstallService(asyncServiceHelper.mAppContext, asyncServiceHelper.mUserAppCallback);
                return;
            }
            int i10 = 0;
            AsyncServiceHelper.mServiceInstallationProgress = false;
            try {
                if (aVar.k() < 2) {
                    Log.d(AsyncServiceHelper.TAG, "Init finished with status 4");
                    Log.d(AsyncServiceHelper.TAG, "Unbind from service");
                    AsyncServiceHelper asyncServiceHelper2 = AsyncServiceHelper.this;
                    asyncServiceHelper2.mAppContext.unbindService(asyncServiceHelper2.mServiceConnection);
                    Log.d(AsyncServiceHelper.TAG, "Calling using callback");
                    AsyncServiceHelper.this.mUserAppCallback.onManagerConnected(4);
                    return;
                }
                Log.d(AsyncServiceHelper.TAG, "Trying to get library path");
                AsyncServiceHelper asyncServiceHelper3 = AsyncServiceHelper.this;
                String y10 = asyncServiceHelper3.mEngineService.y(asyncServiceHelper3.mOpenCVersion);
                if (y10 != null && y10.length() != 0) {
                    Log.d(AsyncServiceHelper.TAG, "Trying to get library list");
                    AsyncServiceHelper.mLibraryInstallationProgress = false;
                    AsyncServiceHelper asyncServiceHelper4 = AsyncServiceHelper.this;
                    String R = asyncServiceHelper4.mEngineService.R(asyncServiceHelper4.mOpenCVersion);
                    Log.d(AsyncServiceHelper.TAG, "Library list: \"" + R + "\"");
                    Log.d(AsyncServiceHelper.TAG, "First attempt to load libs");
                    if (AsyncServiceHelper.this.initOpenCVLibs(y10, R)) {
                        Log.d(AsyncServiceHelper.TAG, "First attempt to load libs is OK");
                        for (String str : Core.b().split(System.getProperty("line.separator"))) {
                            Log.i(AsyncServiceHelper.TAG, str);
                        }
                    } else {
                        Log.d(AsyncServiceHelper.TAG, "First attempt to load libs fails");
                        i10 = 255;
                    }
                    Log.d(AsyncServiceHelper.TAG, "Init finished with status " + i10);
                    Log.d(AsyncServiceHelper.TAG, "Unbind from service");
                    AsyncServiceHelper asyncServiceHelper5 = AsyncServiceHelper.this;
                    asyncServiceHelper5.mAppContext.unbindService(asyncServiceHelper5.mServiceConnection);
                    Log.d(AsyncServiceHelper.TAG, "Calling using callback");
                    AsyncServiceHelper.this.mUserAppCallback.onManagerConnected(i10);
                    return;
                }
                if (!AsyncServiceHelper.mLibraryInstallationProgress) {
                    AsyncServiceHelper.this.mUserAppCallback.onPackageInstall(0, new AnonymousClass1());
                    return;
                }
                AsyncServiceHelper.this.mUserAppCallback.onPackageInstall(1, new AnonymousClass2());
            } catch (RemoteException e10) {
                e10.printStackTrace();
                Log.d(AsyncServiceHelper.TAG, "Init finished with status 255");
                Log.d(AsyncServiceHelper.TAG, "Unbind from service");
                AsyncServiceHelper asyncServiceHelper6 = AsyncServiceHelper.this;
                asyncServiceHelper6.mAppContext.unbindService(asyncServiceHelper6.mServiceConnection);
                Log.d(AsyncServiceHelper.TAG, "Calling using callback");
                AsyncServiceHelper.this.mUserAppCallback.onManagerConnected(LoaderCallbackInterface.INIT_FAILED);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            AsyncServiceHelper.this.mEngineService = null;
        }
    }

    protected AsyncServiceHelper(String str, Context context, LoaderCallbackInterface loaderCallbackInterface) {
        this.mOpenCVersion = str;
        this.mUserAppCallback = loaderCallbackInterface;
        this.mAppContext = context;
    }

    protected static void InstallService(Context context, LoaderCallbackInterface loaderCallbackInterface) {
        if (!mServiceInstallationProgress) {
            Log.d(TAG, "Request new service installation");
            loaderCallbackInterface.onPackageInstall(0, new AnonymousClass1(loaderCallbackInterface, context));
            return;
        }
        Log.d(TAG, "Waiting current installation process");
        loaderCallbackInterface.onPackageInstall(1, new AnonymousClass2(loaderCallbackInterface, context));
    }

    protected static boolean InstallServiceQuiet(Context context) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(OPEN_CV_SERVICE_URL));
            intent.addFlags(268435456);
            context.startActivity(intent);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean initOpenCV(String str, Context context, LoaderCallbackInterface loaderCallbackInterface) {
        AsyncServiceHelper asyncServiceHelper = new AsyncServiceHelper(str, context, loaderCallbackInterface);
        Intent intent = new Intent("org.opencv.engine.BIND");
        intent.setPackage("org.opencv.engine");
        if (context.bindService(intent, asyncServiceHelper.mServiceConnection, 1)) {
            return true;
        }
        context.unbindService(asyncServiceHelper.mServiceConnection);
        InstallService(context, loaderCallbackInterface);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean initOpenCVLibs(String str, String str2) {
        Log.d(TAG, "Trying to init OpenCV libs");
        if (str != null && str.length() != 0) {
            boolean z10 = true;
            if (str2 != null && str2.length() != 0) {
                Log.d(TAG, "Trying to load libs by dependency list");
                StringTokenizer stringTokenizer = new StringTokenizer(str2, AuthenticationConstants.Broker.CHALLENGE_REQUEST_CERT_AUTH_DELIMETER);
                while (stringTokenizer.hasMoreTokens()) {
                    z10 &= loadLibrary(str + File.separator + stringTokenizer.nextToken());
                }
                return z10;
            }
            return true & loadLibrary(str + File.separator + "libopencv_java3.so");
        }
        Log.d(TAG, "Library path \"" + str + "\" is empty");
        return false;
    }

    private boolean loadLibrary(String str) {
        Log.d(TAG, "Trying to load library " + str);
        try {
            System.load(str);
            Log.d(TAG, "OpenCV libs init was ok!");
            return true;
        } catch (UnsatisfiedLinkError e10) {
            Log.d(TAG, "Cannot load library \"" + str + "\"");
            e10.printStackTrace();
            return false;
        }
    }
}
