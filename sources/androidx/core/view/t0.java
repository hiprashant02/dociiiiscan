package androidx.core.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
/* compiled from: MenuProvider.java */
/* loaded from: classes.dex */
public interface t0 {
    boolean c(MenuItem menuItem);

    void d(Menu menu, MenuInflater menuInflater);

    default void a(Menu menu) {
    }

    default void b(Menu menu) {
    }
}
