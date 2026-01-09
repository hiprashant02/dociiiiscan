package wb;

import android.content.Context;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.internal.consent_sdk.zzcm;
import com.google.android.gms.internal.consent_sdk.zzcu;
import java.util.ArrayList;
import java.util.List;
/* compiled from: com.google.android.ump:user-messaging-platform@@3.2.0 */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f54181a;

    /* renamed from: b  reason: collision with root package name */
    private final int f54182b;

    /* compiled from: com.google.android.ump:user-messaging-platform@@3.2.0 */
    /* renamed from: wb.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0738a {

        /* renamed from: b  reason: collision with root package name */
        private final Context f54184b;

        /* renamed from: d  reason: collision with root package name */
        private boolean f54186d;

        /* renamed from: a  reason: collision with root package name */
        private final List f54183a = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        private int f54185c = 0;

        public C0738a(@RecentlyNonNull Context context) {
            this.f54184b = context.getApplicationContext();
        }

        @RecentlyNonNull
        public a a() {
            boolean z10 = true;
            if (!zzcu.zza(true) && !this.f54183a.contains(zzcm.zza(this.f54184b)) && !this.f54186d) {
                z10 = false;
            }
            return new a(z10, this, null);
        }
    }

    /* synthetic */ a(boolean z10, C0738a c0738a, f fVar) {
        this.f54181a = z10;
        this.f54182b = c0738a.f54185c;
    }

    public int a() {
        return this.f54182b;
    }

    public boolean b() {
        return this.f54181a;
    }
}
