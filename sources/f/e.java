package f;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* compiled from: ActivityResultContracts.kt */
/* loaded from: classes.dex */
public final class e extends f.a<Intent, androidx.activity.result.a> {

    /* renamed from: a  reason: collision with root package name */
    public static final a f42325a = new a(null);

    /* compiled from: ActivityResultContracts.kt */
    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }
    }

    @Override // f.a
    /* renamed from: d */
    public Intent a(Context context, Intent input) {
        r.g(context, "context");
        r.g(input, "input");
        return input;
    }

    @Override // f.a
    /* renamed from: e */
    public androidx.activity.result.a c(int i10, Intent intent) {
        return new androidx.activity.result.a(i10, intent);
    }
}
