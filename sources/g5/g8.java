package g5;

import android.text.TextUtils;
import com.cv.lufick.common.db.CVDatabaseHandler;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
/* compiled from: RecentCountHelper.java */
/* loaded from: classes2.dex */
public class g8 {
    public static Long a(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ENGLISH);
        try {
            if (!TextUtils.isEmpty(str)) {
                return Long.valueOf(simpleDateFormat.parse(str).getTime());
            }
            return 0L;
        } catch (Exception e10) {
            o6.a.h(e10);
            return 0L;
        }
    }

    public static void b(long j10, boolean z10) {
        try {
            com.cv.lufick.common.model.q S1 = CVDatabaseHandler.c2().S1(j10);
            if (S1 == null) {
                return;
            }
            if (z10) {
                g(S1);
            } else {
                c(S1);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static void c(com.cv.lufick.common.model.q qVar) {
        try {
            long longValue = a(qVar.j()).longValue();
            long longValue2 = a(com.cv.lufick.common.helper.c.d().f().i("recent_count_removed_date")).longValue();
            if (qVar.B() != 1 && longValue > longValue2) {
                com.cv.lufick.common.helper.c.d().f().l("recent_tag_count", com.cv.lufick.common.helper.c.d().f().f("recent_tag_count", 0) - 1);
                com.cv.lufick.common.helper.c.d().f().k("recent_count_refresh", true);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static void d() {
        int i10 = 0;
        int f10 = com.cv.lufick.common.helper.c.d().f().f("recent_tag_count", 0);
        if (f10 >= 0) {
            i10 = f10;
        }
        com.cv.lufick.common.helper.c.d().f().l("recent_tag_count", i10 + 1);
        com.cv.lufick.common.helper.c.d().f().k("recent_count_refresh", true);
    }

    public static void e() {
        com.cv.lufick.common.helper.c.d().f().o("recent_count_removed_date", com.cv.lufick.common.helper.w4.T());
        com.cv.lufick.common.helper.c.d().f().l("recent_tag_count", 0);
    }

    public static void f(List list) {
        try {
            for (Object obj : list) {
                if ((obj instanceof t5.a) && (((t5.a) obj).f() instanceof com.cv.lufick.common.model.q)) {
                    b(((com.cv.lufick.common.model.q) ((t5.a) obj).f()).A(), true);
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static void g(com.cv.lufick.common.model.q qVar) {
        long longValue;
        try {
            String j10 = qVar.j();
            String H = qVar.H();
            if (H == null) {
                longValue = 0;
            } else {
                longValue = a(H).longValue();
            }
            long longValue2 = a(j10).longValue();
            long longValue3 = a(com.cv.lufick.common.helper.c.d().f().i("recent_count_removed_date")).longValue();
            if (longValue > longValue3 && longValue2 > longValue3) {
                d();
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }
}
