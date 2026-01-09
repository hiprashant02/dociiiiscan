package ua;

import android.content.Context;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.internal.l;
import ua.b;
/* compiled from: BadgeUtils.java */
/* loaded from: classes3.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f53580a = false;

    public static void a(a aVar, View view, FrameLayout frameLayout) {
        e(aVar, view, frameLayout);
        if (aVar.h() != null) {
            aVar.h().setForeground(aVar);
        } else if (!f53580a) {
            view.getOverlay().add(aVar);
        } else {
            throw new IllegalArgumentException("Trying to reference null customBadgeParent");
        }
    }

    public static SparseArray<a> b(Context context, l lVar) {
        SparseArray<a> sparseArray = new SparseArray<>(lVar.size());
        for (int i10 = 0; i10 < lVar.size(); i10++) {
            int keyAt = lVar.keyAt(i10);
            b.a aVar = (b.a) lVar.valueAt(i10);
            if (aVar != null) {
                sparseArray.put(keyAt, a.d(context, aVar));
            } else {
                throw new IllegalArgumentException("BadgeDrawable's savedState cannot be null");
            }
        }
        return sparseArray;
    }

    public static l c(SparseArray<a> sparseArray) {
        l lVar = new l();
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            int keyAt = sparseArray.keyAt(i10);
            a valueAt = sparseArray.valueAt(i10);
            if (valueAt != null) {
                lVar.put(keyAt, valueAt.l());
            } else {
                throw new IllegalArgumentException("badgeDrawable cannot be null");
            }
        }
        return lVar;
    }

    public static void d(a aVar, View view) {
        if (aVar == null) {
            return;
        }
        if (!f53580a && aVar.h() == null) {
            view.getOverlay().remove(aVar);
        } else {
            aVar.h().setForeground(null);
        }
    }

    public static void e(a aVar, View view, FrameLayout frameLayout) {
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        aVar.setBounds(rect);
        aVar.B(view, frameLayout);
    }

    public static void f(Rect rect, float f10, float f11, float f12, float f13) {
        rect.set((int) (f10 - f12), (int) (f11 - f13), (int) (f10 + f12), (int) (f11 + f13));
    }
}
