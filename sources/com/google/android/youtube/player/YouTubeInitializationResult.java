package com.google.android.youtube.player;

import android.app.Activity;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import xb.d;
/* loaded from: classes3.dex */
public enum YouTubeInitializationResult {
    SUCCESS,
    INTERNAL_ERROR,
    UNKNOWN_ERROR,
    SERVICE_MISSING,
    SERVICE_VERSION_UPDATE_REQUIRED,
    SERVICE_DISABLED,
    SERVICE_INVALID,
    ERROR_CONNECTING_TO_SERVICE,
    CLIENT_LIBRARY_UPDATE_REQUIRED,
    NETWORK_ERROR,
    DEVELOPER_KEY_INVALID,
    INVALID_APPLICATION_SIGNATURE;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f18119a;

        static {
            int[] iArr = new int[YouTubeInitializationResult.values().length];
            f18119a = iArr;
            try {
                iArr[YouTubeInitializationResult.SERVICE_MISSING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18119a[YouTubeInitializationResult.SERVICE_DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18119a[YouTubeInitializationResult.SERVICE_VERSION_UPDATE_REQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static final class b implements DialogInterface.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        private final Activity f18120a;

        /* renamed from: b  reason: collision with root package name */
        private final Intent f18121b;

        /* renamed from: c  reason: collision with root package name */
        private final int f18122c;

        public b(Activity activity, Intent intent, int i10) {
            this.f18120a = (Activity) xb.a.a(activity);
            this.f18121b = (Intent) xb.a.a(intent);
            this.f18122c = ((Integer) xb.a.a(Integer.valueOf(i10))).intValue();
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            try {
                this.f18120a.startActivityForResult(this.f18121b, this.f18122c);
                dialogInterface.dismiss();
            } catch (ActivityNotFoundException e10) {
                d.a("Can't perform resolution for YouTubeInitalizationError", e10);
            }
        }
    }

    public final Dialog getErrorDialog(Activity activity, int i10) {
        return getErrorDialog(activity, i10, null);
    }

    public final boolean isUserRecoverableError() {
        int i10 = a.f18119a[ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.app.Dialog getErrorDialog(android.app.Activity r7, int r8, android.content.DialogInterface.OnCancelListener r9) {
        /*
            r6 = this;
            android.app.AlertDialog$Builder r0 = new android.app.AlertDialog$Builder
            r0.<init>(r7)
            if (r9 == 0) goto La
            r0.setOnCancelListener(r9)
        La:
            int[] r9 = com.google.android.youtube.player.YouTubeInitializationResult.a.f18119a
            int r1 = r6.ordinal()
            r1 = r9[r1]
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == r4) goto L26
            if (r1 == r3) goto L1d
            if (r1 == r2) goto L26
            r1 = 0
            goto L2e
        L1d:
            java.lang.String r1 = xb.e.b(r7)
            android.content.Intent r1 = xb.e.a(r1)
            goto L2e
        L26:
            java.lang.String r1 = xb.e.b(r7)
            android.content.Intent r1 = xb.e.c(r1)
        L2e:
            com.google.android.youtube.player.YouTubeInitializationResult$b r5 = new com.google.android.youtube.player.YouTubeInitializationResult$b
            r5.<init>(r7, r1, r8)
            xb.b r8 = new xb.b
            r8.<init>(r7)
            int r7 = r6.ordinal()
            r7 = r9[r7]
            if (r7 == r4) goto L8a
            if (r7 == r3) goto L7b
            if (r7 == r2) goto L64
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = r6.name()
            java.lang.String r8 = java.lang.String.valueOf(r8)
            int r9 = r8.length()
            java.lang.String r0 = "Unexpected errorReason: "
            if (r9 == 0) goto L5b
            java.lang.String r8 = r0.concat(r8)
            goto L60
        L5b:
            java.lang.String r8 = new java.lang.String
            r8.<init>(r0)
        L60:
            r7.<init>(r8)
            throw r7
        L64:
            java.lang.String r7 = r8.f54704h
            android.app.AlertDialog$Builder r7 = r0.setTitle(r7)
            java.lang.String r9 = r8.f54705i
            android.app.AlertDialog$Builder r7 = r7.setMessage(r9)
            java.lang.String r8 = r8.f54706j
        L72:
            android.app.AlertDialog$Builder r7 = r7.setPositiveButton(r8, r5)
            android.app.AlertDialog r7 = r7.create()
            return r7
        L7b:
            java.lang.String r7 = r8.f54701e
            android.app.AlertDialog$Builder r7 = r0.setTitle(r7)
            java.lang.String r9 = r8.f54702f
            android.app.AlertDialog$Builder r7 = r7.setMessage(r9)
            java.lang.String r8 = r8.f54703g
            goto L72
        L8a:
            java.lang.String r7 = r8.f54698b
            android.app.AlertDialog$Builder r7 = r0.setTitle(r7)
            java.lang.String r9 = r8.f54699c
            android.app.AlertDialog$Builder r7 = r7.setMessage(r9)
            java.lang.String r8 = r8.f54700d
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.youtube.player.YouTubeInitializationResult.getErrorDialog(android.app.Activity, int, android.content.DialogInterface$OnCancelListener):android.app.Dialog");
    }
}
