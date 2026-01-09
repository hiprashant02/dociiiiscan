package m5;

import android.text.TextUtils;
import com.cv.lufick.common.helper.c;
import com.google.gson.Gson;
import java.util.Map;
import java.util.concurrent.TimeUnit;
/* compiled from: PremiumMissingIssue.java */
/* loaded from: classes2.dex */
public class a {
    public void a(Map<String, String> map) {
        Map<? extends String, ? extends String> map2;
        try {
            Gson gson = new Gson();
            String j10 = c.d().f().j("PURCHASE_INFO_MAP", "");
            if (!TextUtils.isEmpty(j10) && (map2 = (Map) gson.o(j10, Map.class)) != null) {
                map.putAll(map2);
            }
            c.d().f().o("PURCHASE_INFO_MAP", gson.x(map));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public boolean b() {
        return !c.d().f().d("SKIP_PREMIUM_MISSING_CHECK70180", false);
    }

    public boolean c() {
        boolean d10 = c.d().f().d("com.cv.docscanner.quarterly_11_11_20", false);
        boolean d11 = c.d().f().d("com.cv.docscanner.yearly_11_11_20", false);
        if (!d10 && !d11) {
            return false;
        }
        return true;
    }

    public boolean d() {
        if (c() || !c.d().f().d("SHOW_PREMIUM_MISSING_DIALOG70180", false)) {
            return false;
        }
        long h10 = c.d().f().h("SHOW_PREMIUM_MISSING_DIALOG_VISIBILITY_START_TIME70180", 0L);
        if (h10 <= 0) {
            h10 = System.currentTimeMillis();
            c.d().f().n("SHOW_PREMIUM_MISSING_DIALOG_VISIBILITY_START_TIME70180", h10);
        }
        if (TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - h10) < 15) {
            return true;
        }
        c.d().f().k("SHOW_PREMIUM_MISSING_DIALOG70180", false);
        return false;
    }

    public void e() {
        c.d().f().k("SHOW_PREMIUM_MISSING_DIALOG70180", true);
    }

    public void f() {
        c.d().f().k("SKIP_PREMIUM_MISSING_CHECK70180", true);
    }
}
