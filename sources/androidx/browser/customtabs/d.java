package androidx.browser.customtabs;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.browser.customtabs.a;
import java.util.ArrayList;
import zendesk.core.Constants;
/* compiled from: CustomTabsIntent.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final Intent f1995a;

    /* renamed from: b  reason: collision with root package name */
    public final Bundle f1996b;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CustomTabsIntent.java */
    /* loaded from: classes.dex */
    public static class a {
        static ActivityOptions a() {
            return ActivityOptions.makeBasic();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CustomTabsIntent.java */
    /* loaded from: classes.dex */
    public static class b {
        static String a() {
            LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
            if (adjustedDefault.size() > 0) {
                return adjustedDefault.get(0).toLanguageTag();
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CustomTabsIntent.java */
    /* loaded from: classes.dex */
    public static class c {
        static void a(ActivityOptions activityOptions, boolean z10) {
            activityOptions.setShareIdentityEnabled(z10);
        }
    }

    d(Intent intent, Bundle bundle) {
        this.f1995a = intent;
        this.f1996b = bundle;
    }

    public void a(Context context, Uri uri) {
        this.f1995a.setData(uri);
        androidx.core.content.b.startActivity(context, this.f1995a, this.f1996b);
    }

    /* compiled from: CustomTabsIntent.java */
    /* renamed from: androidx.browser.customtabs.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0028d {

        /* renamed from: c  reason: collision with root package name */
        private ArrayList<Bundle> f1999c;

        /* renamed from: d  reason: collision with root package name */
        private ActivityOptions f2000d;

        /* renamed from: e  reason: collision with root package name */
        private ArrayList<Bundle> f2001e;

        /* renamed from: f  reason: collision with root package name */
        private SparseArray<Bundle> f2002f;

        /* renamed from: g  reason: collision with root package name */
        private Bundle f2003g;

        /* renamed from: j  reason: collision with root package name */
        private boolean f2006j;

        /* renamed from: a  reason: collision with root package name */
        private final Intent f1997a = new Intent("android.intent.action.VIEW");

        /* renamed from: b  reason: collision with root package name */
        private final a.C0025a f1998b = new a.C0025a();

        /* renamed from: h  reason: collision with root package name */
        private int f2004h = 0;

        /* renamed from: i  reason: collision with root package name */
        private boolean f2005i = true;

        public C0028d() {
        }

        private void f() {
            Bundle bundle;
            String a10 = b.a();
            if (!TextUtils.isEmpty(a10)) {
                if (this.f1997a.hasExtra("com.android.browser.headers")) {
                    bundle = this.f1997a.getBundleExtra("com.android.browser.headers");
                } else {
                    bundle = new Bundle();
                }
                if (!bundle.containsKey(Constants.ACCEPT_LANGUAGE)) {
                    bundle.putString(Constants.ACCEPT_LANGUAGE, a10);
                    this.f1997a.putExtra("com.android.browser.headers", bundle);
                }
            }
        }

        private void l(IBinder iBinder, PendingIntent pendingIntent) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", iBinder);
            if (pendingIntent != null) {
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
            }
            this.f1997a.putExtras(bundle);
        }

        private void m() {
            if (this.f2000d == null) {
                this.f2000d = a.a();
            }
            c.a(this.f2000d, this.f2006j);
        }

        public d a() {
            Bundle bundle = null;
            if (!this.f1997a.hasExtra("android.support.customtabs.extra.SESSION")) {
                l(null, null);
            }
            ArrayList<Bundle> arrayList = this.f1999c;
            if (arrayList != null) {
                this.f1997a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<Bundle> arrayList2 = this.f2001e;
            if (arrayList2 != null) {
                this.f1997a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.f1997a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f2005i);
            this.f1997a.putExtras(this.f1998b.a().a());
            Bundle bundle2 = this.f2003g;
            if (bundle2 != null) {
                this.f1997a.putExtras(bundle2);
            }
            if (this.f2002f != null) {
                Bundle bundle3 = new Bundle();
                bundle3.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.f2002f);
                this.f1997a.putExtras(bundle3);
            }
            this.f1997a.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.f2004h);
            int i10 = Build.VERSION.SDK_INT;
            f();
            if (i10 >= 34) {
                m();
            }
            ActivityOptions activityOptions = this.f2000d;
            if (activityOptions != null) {
                bundle = activityOptions.toBundle();
            }
            return new d(this.f1997a, bundle);
        }

        public C0028d b(int i10) {
            if (i10 > 0) {
                this.f1997a.putExtra("androidx.browser.customtabs.extra.ACTIVITY_SIDE_SHEET_BREAKPOINT_DP", i10);
                return this;
            }
            throw new IllegalArgumentException("Invalid value for the initialWidthPx argument");
        }

        public C0028d c(boolean z10) {
            this.f1997a.putExtra("org.chromium.chrome.browser.customtabs.EXTRA_DISABLE_STAR_BUTTON", !z10);
            return this;
        }

        public C0028d d(Bitmap bitmap) {
            this.f1997a.putExtra("android.support.customtabs.extra.CLOSE_BUTTON_ICON", bitmap);
            return this;
        }

        public C0028d e(int i10) {
            if (i10 >= 0 && i10 <= 2) {
                this.f1997a.putExtra("androidx.browser.customtabs.extra.CLOSE_BUTTON_POSITION", i10);
                return this;
            }
            throw new IllegalArgumentException("Invalid value for the position argument");
        }

        public C0028d g(boolean z10) {
            this.f1997a.putExtra("org.chromium.chrome.browser.customtabs.EXTRA_DISABLE_DOWNLOAD_BUTTON", !z10);
            return this;
        }

        public C0028d h(int i10) {
            return i(i10, 0);
        }

        public C0028d i(int i10, int i11) {
            if (i10 > 0) {
                if (i11 >= 0 && i11 <= 2) {
                    this.f1997a.putExtra("androidx.browser.customtabs.extra.INITIAL_ACTIVITY_HEIGHT_PX", i10);
                    this.f1997a.putExtra("androidx.browser.customtabs.extra.ACTIVITY_HEIGHT_RESIZE_BEHAVIOR", i11);
                    return this;
                }
                throw new IllegalArgumentException("Invalid value for the activityHeightResizeBehavior argument");
            }
            throw new IllegalArgumentException("Invalid value for the initialHeightPx argument");
        }

        public C0028d j(int i10) {
            if (i10 > 0) {
                this.f1997a.putExtra("androidx.browser.customtabs.extra.INITIAL_ACTIVITY_WIDTH_PX", i10);
                return this;
            }
            throw new IllegalArgumentException("Invalid value for the initialWidthPx argument");
        }

        public C0028d k(i iVar) {
            this.f1997a.setPackage(iVar.f().getPackageName());
            l(iVar.e(), iVar.g());
            return this;
        }

        public C0028d n(int i10) {
            if (i10 >= 0 && i10 <= 2) {
                this.f2004h = i10;
                if (i10 == 1) {
                    this.f1997a.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", true);
                } else if (i10 == 2) {
                    this.f1997a.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", false);
                } else {
                    this.f1997a.removeExtra("android.support.customtabs.extra.SHARE_MENU_ITEM");
                }
                return this;
            }
            throw new IllegalArgumentException("Invalid value for the shareState argument");
        }

        public C0028d o(boolean z10) {
            this.f1997a.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", z10 ? 1 : 0);
            return this;
        }

        public C0028d p(boolean z10) {
            this.f1997a.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", z10);
            return this;
        }

        public C0028d(i iVar) {
            if (iVar != null) {
                k(iVar);
            }
        }
    }
}
