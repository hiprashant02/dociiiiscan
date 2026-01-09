package g5;

import android.os.Handler;
import android.os.Looper;
/* compiled from: MultipleClickHandler.java */
/* loaded from: classes2.dex */
public class g7 {

    /* renamed from: a */
    private boolean f43100a = false;

    public /* synthetic */ void c() {
        this.f43100a = false;
    }

    public void b(Runnable runnable, long j10) {
        if (!this.f43100a) {
            this.f43100a = true;
            runnable.run();
            new Handler(Looper.getMainLooper()).postDelayed(new f7(this), j10);
        }
    }
}
