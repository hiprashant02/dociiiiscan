package wb;

import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
/* compiled from: com.google.android.ump:user-messaging-platform@@3.2.0 */
/* loaded from: classes3.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f54187a;

    /* renamed from: b  reason: collision with root package name */
    private final String f54188b;

    /* renamed from: c  reason: collision with root package name */
    private final wb.a f54189c;

    /* compiled from: com.google.android.ump:user-messaging-platform@@3.2.0 */
    /* loaded from: classes3.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f54190a;

        /* renamed from: b  reason: collision with root package name */
        private String f54191b;

        /* renamed from: c  reason: collision with root package name */
        private wb.a f54192c;

        @RecentlyNonNull
        public c a() {
            return new c(this, null);
        }

        @RecentlyNonNull
        public a b(wb.a aVar) {
            this.f54192c = aVar;
            return this;
        }
    }

    /* synthetic */ c(a aVar, g gVar) {
        this.f54187a = aVar.f54190a;
        this.f54188b = aVar.f54191b;
        this.f54189c = aVar.f54192c;
    }

    @RecentlyNullable
    public wb.a a() {
        return this.f54189c;
    }

    public boolean b() {
        return this.f54187a;
    }

    @RecentlyNullable
    public final String c() {
        return this.f54188b;
    }
}
