package sg;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import java.util.List;
import sg.l;
/* compiled from: IAdapterExtension.java */
/* loaded from: classes2.dex */
public interface d<Item extends l> {
    void a(int i10, int i11);

    boolean b(View view, int i10, b<Item> bVar, Item item);

    void c(List<Item> list, boolean z10);

    void d(Bundle bundle, String str);

    void e(CharSequence charSequence);

    d<Item> f(b<Item> bVar);

    void g();

    boolean h(View view, MotionEvent motionEvent, int i10, b<Item> bVar, Item item);

    void i(int i10, int i11, Object obj);

    void j(int i10, int i11);

    void k(Bundle bundle, String str);

    boolean l(View view, int i10, b<Item> bVar, Item item);

    void m(int i10, int i11);
}
