package com.tbuonomo.viewpagerdotsindicator;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import kotlin.jvm.internal.r;
/* compiled from: Extensions.kt */
/* loaded from: classes3.dex */
public final class f {
    public static final <T> boolean a(ArrayList<T> arrayList, int i10) {
        r.g(arrayList, "<this>");
        if (i10 < 0 || i10 >= arrayList.size()) {
            return false;
        }
        return true;
    }

    public static final boolean b(ViewPager viewPager) {
        int i10;
        r.g(viewPager, "<this>");
        androidx.viewpager.widget.a adapter = viewPager.getAdapter();
        if (adapter != null) {
            i10 = adapter.getCount();
        } else {
            i10 = 0;
        }
        if (i10 <= 0) {
            return false;
        }
        return true;
    }

    public static final boolean c(ViewPager2 viewPager2) {
        int i10;
        r.g(viewPager2, "<this>");
        RecyclerView.Adapter adapter = viewPager2.getAdapter();
        if (adapter != null) {
            i10 = adapter.getItemCount();
        } else {
            i10 = 0;
        }
        if (i10 <= 0) {
            return false;
        }
        return true;
    }

    public static final void d(View view, Drawable drawable) {
        r.g(view, "<this>");
        view.setBackground(drawable);
    }

    public static final void e(View view, int i10) {
        r.g(view, "<this>");
        view.setPadding(i10, view.getPaddingTop(), i10, view.getPaddingBottom());
    }

    public static final void f(View view, int i10) {
        r.g(view, "<this>");
        view.setPadding(view.getPaddingLeft(), i10, view.getPaddingRight(), i10);
    }

    public static final void g(View view, int i10) {
        r.g(view, "<this>");
        view.getLayoutParams().width = i10;
        view.requestLayout();
    }
}
