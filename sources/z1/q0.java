package z1;

import android.view.View;
/* compiled from: VisibilityPropagation.java */
/* loaded from: classes.dex */
public abstract class q0 extends p {

    /* renamed from: a  reason: collision with root package name */
    private static final String[] f55623a = {"android:visibilityPropagation:visibility", "android:visibilityPropagation:center"};

    private static int d(t tVar, int i10) {
        int[] iArr;
        if (tVar == null || (iArr = (int[]) tVar.f55628a.get("android:visibilityPropagation:center")) == null) {
            return -1;
        }
        return iArr[i10];
    }

    @Override // z1.p
    public void a(t tVar) {
        View view = tVar.f55629b;
        Integer num = (Integer) tVar.f55628a.get("android:visibility:visibility");
        if (num == null) {
            num = Integer.valueOf(view.getVisibility());
        }
        tVar.f55628a.put("android:visibilityPropagation:visibility", num);
        view.getLocationOnScreen(r2);
        int round = r2[0] + Math.round(view.getTranslationX());
        int[] iArr = {round};
        iArr[0] = round + (view.getWidth() / 2);
        int round2 = iArr[1] + Math.round(view.getTranslationY());
        iArr[1] = round2;
        iArr[1] = round2 + (view.getHeight() / 2);
        tVar.f55628a.put("android:visibilityPropagation:center", iArr);
    }

    @Override // z1.p
    public String[] b() {
        return f55623a;
    }

    public int e(t tVar) {
        Integer num;
        if (tVar == null || (num = (Integer) tVar.f55628a.get("android:visibilityPropagation:visibility")) == null) {
            return 8;
        }
        return num.intValue();
    }

    public int f(t tVar) {
        return d(tVar, 0);
    }

    public int g(t tVar) {
        return d(tVar, 1);
    }
}
