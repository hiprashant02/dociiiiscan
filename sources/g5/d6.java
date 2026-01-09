package g5;

import android.app.Activity;
import android.content.Context;
import com.google.android.ump.ConsentInformation;
import wb.a;
import wb.b;
import wb.c;
/* compiled from: GoogleMobileAdsConsentManager.java */
/* loaded from: classes2.dex */
public class d6 {

    /* renamed from: b */
    private static d6 f42972b;

    /* renamed from: a */
    private final ConsentInformation f42973a;

    /* compiled from: GoogleMobileAdsConsentManager.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a(wb.d dVar);
    }

    private d6(Context context) {
        this.f42973a = wb.e.a(context);
    }

    public static d6 f(Context context) {
        if (f42972b == null) {
            f42972b = new d6(context);
        }
        return f42972b;
    }

    /* renamed from: k */
    public void h(Activity activity, a aVar) {
        try {
            wb.e.b(activity, new c6(aVar));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public boolean d() {
        return this.f42973a.canRequestAds();
    }

    public void e(Activity activity, a aVar) {
        try {
            this.f42973a.requestConsentInfoUpdate(activity, new c.a().b(new a.C0738a(activity).a()).a(), new a6(this, activity, aVar), new b6(aVar));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public boolean g() {
        try {
            if (this.f42973a.getPrivacyOptionsRequirementStatus() != ConsentInformation.PrivacyOptionsRequirementStatus.REQUIRED) {
                return false;
            }
            return true;
        } catch (Exception e10) {
            o6.a.h(e10);
            return false;
        }
    }

    public void l(Activity activity, b.a aVar) {
        wb.e.c(activity, aVar);
    }
}
