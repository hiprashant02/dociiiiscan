package aa;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.google.ads.mediation.ironsource.IronSourceMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.MediationUtils;
import com.google.android.gms.ads.MobileAds;
import com.ironsource.mediationsdk.ISBannerSize;
import com.unity3d.ironsourceads.AdSize;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
/* compiled from: IronSourceAdapterUtils.java */
/* loaded from: classes2.dex */
public class a {
    public static AdError a(int i10, String str) {
        return new AdError(i10, str, IronSourceMediationAdapter.ADAPTER_ERROR_DOMAIN);
    }

    public static AdError b(int i10, String str) {
        return new AdError(i10, str, IronSourceMediationAdapter.IRONSOURCE_SDK_ERROR_DOMAIN);
    }

    public static <T> boolean c(String str, ConcurrentHashMap<String, WeakReference<T>> concurrentHashMap) {
        WeakReference<T> weakReference = concurrentHashMap.get(str);
        if (weakReference != null && weakReference.get() != null) {
            return false;
        }
        return true;
    }

    public static AdSize d(Context context, com.google.android.gms.ads.AdSize adSize) {
        com.google.android.gms.ads.AdSize adSize2 = com.google.android.gms.ads.AdSize.BANNER;
        com.google.android.gms.ads.AdSize adSize3 = com.google.android.gms.ads.AdSize.MEDIUM_RECTANGLE;
        com.google.android.gms.ads.AdSize adSize4 = com.google.android.gms.ads.AdSize.LARGE_BANNER;
        com.google.android.gms.ads.AdSize adSize5 = com.google.android.gms.ads.AdSize.LEADERBOARD;
        com.google.android.gms.ads.AdSize findClosestSize = MediationUtils.findClosestSize(context, adSize, new ArrayList(Arrays.asList(adSize2, adSize3, adSize4, adSize5)));
        if (findClosestSize == null) {
            return AdSize.banner();
        }
        if (adSize2.equals(findClosestSize)) {
            return AdSize.banner();
        }
        if (adSize3.equals(findClosestSize)) {
            return AdSize.mediumRectangle();
        }
        if (adSize4.equals(findClosestSize)) {
            return AdSize.large();
        }
        if (adSize5.equals(findClosestSize)) {
            return AdSize.leaderboard();
        }
        return AdSize.banner();
    }

    public static String e() {
        return "8.8.0.0";
    }

    public static ISBannerSize f(Context context, com.google.android.gms.ads.AdSize adSize) {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.ads.AdSize adSize2 = com.google.android.gms.ads.AdSize.BANNER;
        arrayList.add(adSize2);
        com.google.android.gms.ads.AdSize adSize3 = com.google.android.gms.ads.AdSize.MEDIUM_RECTANGLE;
        arrayList.add(adSize3);
        com.google.android.gms.ads.AdSize adSize4 = com.google.android.gms.ads.AdSize.LARGE_BANNER;
        arrayList.add(adSize4);
        com.google.android.gms.ads.AdSize findClosestSize = MediationUtils.findClosestSize(context, adSize, arrayList);
        if (findClosestSize == null) {
            return null;
        }
        if (adSize2.equals(findClosestSize)) {
            return ISBannerSize.BANNER;
        }
        if (adSize3.equals(findClosestSize)) {
            return ISBannerSize.RECTANGLE;
        }
        if (adSize4.equals(findClosestSize)) {
            return ISBannerSize.LARGE;
        }
        return new ISBannerSize(findClosestSize.getWidth(), findClosestSize.getHeight());
    }

    public static String g() {
        return "AdMob" + h(e()) + "SDK" + h(MobileAds.getVersion().toString()) + "iAds510";
    }

    public static String h(String str) {
        return str.replace(".", "");
    }

    public static AdError i(Context context, String str) {
        if (!(context instanceof Activity)) {
            return new AdError(102, "IronSource requires an Activity context to load ads.", IronSourceMediationAdapter.ADAPTER_ERROR_DOMAIN);
        }
        if (TextUtils.isEmpty(str)) {
            return new AdError(101, "Missing or invalid instance ID.", IronSourceMediationAdapter.ADAPTER_ERROR_DOMAIN);
        }
        return null;
    }
}
