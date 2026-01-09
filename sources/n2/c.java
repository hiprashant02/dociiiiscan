package n2;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.r;
/* compiled from: Extensions.kt */
/* loaded from: classes.dex */
public final class c {
    public static final int a(Context receiver$0, int i10) {
        r.h(receiver$0, "receiver$0");
        return receiver$0.getResources().getDimensionPixelSize(i10);
    }

    public static final int b(RecyclerView receiver$0, MotionEvent e10) {
        r.h(receiver$0, "receiver$0");
        r.h(e10, "e");
        View V = receiver$0.V(e10.getX(), e10.getY());
        if (V != null) {
            r.c(V, "findChildViewUnder(e.x, … RecyclerView.NO_POSITION");
            return receiver$0.i0(V);
        }
        return -1;
    }

    public static final boolean c(RecyclerView.Adapter<?> receiver$0) {
        r.h(receiver$0, "receiver$0");
        if (receiver$0.getItemCount() == 0) {
            return true;
        }
        return false;
    }
}
