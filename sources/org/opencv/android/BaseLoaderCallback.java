package org.opencv.android;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.util.Log;
/* loaded from: classes5.dex */
public abstract class BaseLoaderCallback implements LoaderCallbackInterface {
    private static final String TAG = "OpenCVLoader/BaseLoaderCallback";
    protected Context mAppContext;

    /* renamed from: org.opencv.android.BaseLoaderCallback$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 implements DialogInterface.OnClickListener {
        AnonymousClass1() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            BaseLoaderCallback.this.finish();
        }
    }

    /* renamed from: org.opencv.android.BaseLoaderCallback$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass2 implements DialogInterface.OnClickListener {
        AnonymousClass2() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            BaseLoaderCallback.this.finish();
        }
    }

    /* renamed from: org.opencv.android.BaseLoaderCallback$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass3 implements DialogInterface.OnClickListener {
        AnonymousClass3() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            BaseLoaderCallback.this.finish();
        }
    }

    /* renamed from: org.opencv.android.BaseLoaderCallback$4  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass4 implements DialogInterface.OnClickListener {
        final /* synthetic */ InstallCallbackInterface val$callback;

        AnonymousClass4(InstallCallbackInterface installCallbackInterface) {
            this.val$callback = installCallbackInterface;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            this.val$callback.install();
        }
    }

    /* renamed from: org.opencv.android.BaseLoaderCallback$5  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass5 implements DialogInterface.OnClickListener {
        final /* synthetic */ InstallCallbackInterface val$callback;

        AnonymousClass5(InstallCallbackInterface installCallbackInterface) {
            this.val$callback = installCallbackInterface;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            this.val$callback.cancel();
        }
    }

    /* renamed from: org.opencv.android.BaseLoaderCallback$6  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass6 implements DialogInterface.OnClickListener {
        final /* synthetic */ InstallCallbackInterface val$callback;

        AnonymousClass6(InstallCallbackInterface installCallbackInterface) {
            this.val$callback = installCallbackInterface;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            this.val$callback.wait_install();
        }
    }

    /* renamed from: org.opencv.android.BaseLoaderCallback$7  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass7 implements DialogInterface.OnClickListener {
        final /* synthetic */ InstallCallbackInterface val$callback;

        AnonymousClass7(InstallCallbackInterface installCallbackInterface) {
            this.val$callback = installCallbackInterface;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            this.val$callback.cancel();
        }
    }

    public BaseLoaderCallback(Context context) {
        this.mAppContext = context;
    }

    void finish() {
        ((Activity) this.mAppContext).finish();
    }

    @Override // org.opencv.android.LoaderCallbackInterface
    public void onManagerConnected(int i10) {
        if (i10 != 0) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        Log.e(TAG, "OpenCV loading failed!");
                        AlertDialog create = new AlertDialog.Builder(this.mAppContext).create();
                        create.setTitle("OpenCV error");
                        create.setMessage("OpenCV was not initialised correctly. Application will be shut down");
                        create.setCancelable(false);
                        create.setButton(-1, "OK", new AnonymousClass3());
                        create.show();
                        return;
                    }
                    Log.d(TAG, "OpenCV Manager Service is uncompatible with this app!");
                    AlertDialog create2 = new AlertDialog.Builder(this.mAppContext).create();
                    create2.setTitle("OpenCV Manager");
                    create2.setMessage("OpenCV Manager service is incompatible with this app. Try to update it via Google Play.");
                    create2.setCancelable(false);
                    create2.setButton(-1, "OK", new AnonymousClass2());
                    create2.show();
                    return;
                }
                Log.d(TAG, "OpenCV library instalation was canceled by user");
                finish();
                return;
            }
            Log.e(TAG, "Package installation failed!");
            AlertDialog create3 = new AlertDialog.Builder(this.mAppContext).create();
            create3.setTitle("OpenCV Manager");
            create3.setMessage("Package installation failed!");
            create3.setCancelable(false);
            create3.setButton(-1, "OK", new AnonymousClass1());
            create3.show();
        }
    }

    @Override // org.opencv.android.LoaderCallbackInterface
    public void onPackageInstall(int i10, InstallCallbackInterface installCallbackInterface) {
        if (i10 != 0) {
            if (i10 == 1) {
                AlertDialog create = new AlertDialog.Builder(this.mAppContext).create();
                create.setTitle("OpenCV is not ready");
                create.setMessage("Installation is in progress. Wait or exit?");
                create.setCancelable(false);
                create.setButton(-1, "Wait", new AnonymousClass6(installCallbackInterface));
                create.setButton(-2, "Exit", new AnonymousClass7(installCallbackInterface));
                create.show();
                return;
            }
            return;
        }
        AlertDialog create2 = new AlertDialog.Builder(this.mAppContext).create();
        create2.setTitle("Package not found");
        create2.setMessage(installCallbackInterface.getPackageName() + " package was not found! Try to install it?");
        create2.setCancelable(false);
        create2.setButton(-1, "Yes", new AnonymousClass4(installCallbackInterface));
        create2.setButton(-2, "No", new AnonymousClass5(installCallbackInterface));
        create2.show();
    }
}
