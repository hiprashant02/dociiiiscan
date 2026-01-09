package androidx.core.view.accessibility;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;
/* compiled from: AccessibilityNodeProviderCompat.java */
/* loaded from: classes.dex */
public class z {

    /* renamed from: a  reason: collision with root package name */
    private final Object f4843a;

    /* compiled from: AccessibilityNodeProviderCompat.java */
    /* loaded from: classes.dex */
    static class a extends AccessibilityNodeProvider {

        /* renamed from: a  reason: collision with root package name */
        final z f4844a;

        a(z zVar) {
            this.f4844a = zVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i10) {
            y b10 = this.f4844a.b(i10);
            if (b10 == null) {
                return null;
            }
            return b10.E0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i10) {
            List<y> c10 = this.f4844a.c(str, i10);
            if (c10 == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = c10.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.add(c10.get(i11).E0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i10, int i11, Bundle bundle) {
            return this.f4844a.f(i10, i11, bundle);
        }
    }

    /* compiled from: AccessibilityNodeProviderCompat.java */
    /* loaded from: classes.dex */
    static class b extends a {
        b(z zVar) {
            super(zVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i10) {
            y d10 = this.f4844a.d(i10);
            if (d10 == null) {
                return null;
            }
            return d10.E0();
        }
    }

    /* compiled from: AccessibilityNodeProviderCompat.java */
    /* loaded from: classes.dex */
    static class c extends b {
        c(z zVar) {
            super(zVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i10, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f4844a.a(i10, y.F0(accessibilityNodeInfo), str, bundle);
        }
    }

    public z() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4843a = new c(this);
        } else {
            this.f4843a = new b(this);
        }
    }

    public y b(int i10) {
        return null;
    }

    public List<y> c(String str, int i10) {
        return null;
    }

    public y d(int i10) {
        return null;
    }

    public Object e() {
        return this.f4843a;
    }

    public boolean f(int i10, int i11, Bundle bundle) {
        return false;
    }

    public z(Object obj) {
        this.f4843a = obj;
    }

    public void a(int i10, y yVar, String str, Bundle bundle) {
    }
}
