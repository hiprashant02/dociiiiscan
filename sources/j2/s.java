package j2;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;
/* compiled from: PreferenceUtils.java */
/* loaded from: classes.dex */
public class s {

    /* renamed from: a  reason: collision with root package name */
    private final WorkDatabase f46907a;

    public s(WorkDatabase workDatabase) {
        this.f46907a = workDatabase;
    }

    public static void c(Context context, u1.i iVar) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
        if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
            long j10 = 0;
            long j11 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
            if (sharedPreferences.getBoolean("reschedule_needed", false)) {
                j10 = 1;
            }
            iVar.B();
            try {
                iVar.O("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(j11)});
                iVar.O("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(j10)});
                sharedPreferences.edit().clear().apply();
                iVar.N();
            } finally {
                iVar.R();
            }
        }
    }

    public long a() {
        Long b10 = this.f46907a.F().b("last_force_stop_ms");
        if (b10 != null) {
            return b10.longValue();
        }
        return 0L;
    }

    public boolean b() {
        Long b10 = this.f46907a.F().b("reschedule_needed");
        if (b10 != null && b10.longValue() == 1) {
            return true;
        }
        return false;
    }

    public void d(long j10) {
        this.f46907a.F().a(new i2.d("last_force_stop_ms", Long.valueOf(j10)));
    }

    public void e(boolean z10) {
        this.f46907a.F().a(new i2.d("reschedule_needed", z10));
    }
}
