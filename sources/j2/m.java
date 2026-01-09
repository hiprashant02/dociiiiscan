package j2;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;
/* compiled from: IdGenerator.kt */
/* loaded from: classes.dex */
public final class m {
    public static final /* synthetic */ int a(WorkDatabase workDatabase, String str) {
        return d(workDatabase, str);
    }

    public static final /* synthetic */ void b(WorkDatabase workDatabase, String str, int i10) {
        e(workDatabase, str, i10);
    }

    public static final void c(Context context, u1.i sqLiteDatabase) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(sqLiteDatabase, "sqLiteDatabase");
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.id", 0);
        if (sharedPreferences.contains("next_job_scheduler_id") || sharedPreferences.contains("next_job_scheduler_id")) {
            int i10 = sharedPreferences.getInt("next_job_scheduler_id", 0);
            int i11 = sharedPreferences.getInt("next_alarm_manager_id", 0);
            sqLiteDatabase.B();
            try {
                sqLiteDatabase.O("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_job_scheduler_id", Integer.valueOf(i10)});
                sqLiteDatabase.O("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_alarm_manager_id", Integer.valueOf(i11)});
                sharedPreferences.edit().clear().apply();
                sqLiteDatabase.N();
            } finally {
                sqLiteDatabase.R();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int d(WorkDatabase workDatabase, String str) {
        int i10;
        Long b10 = workDatabase.F().b(str);
        int i11 = 0;
        if (b10 != null) {
            i10 = (int) b10.longValue();
        } else {
            i10 = 0;
        }
        if (i10 != Integer.MAX_VALUE) {
            i11 = i10 + 1;
        }
        e(workDatabase, str, i11);
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(WorkDatabase workDatabase, String str, int i10) {
        workDatabase.F().a(new i2.d(str, Long.valueOf(i10)));
    }
}
