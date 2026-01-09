package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import okhttp3.internal.http2.Settings;
/* compiled from: MenuBuilder.java */
/* loaded from: classes.dex */
public class g implements v0.a {
    private static final int[] A = {1, 4, 5, 3, 2, 0};

    /* renamed from: a  reason: collision with root package name */
    private final Context f1164a;

    /* renamed from: b  reason: collision with root package name */
    private final Resources f1165b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f1166c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f1167d;

    /* renamed from: e  reason: collision with root package name */
    private a f1168e;

    /* renamed from: m  reason: collision with root package name */
    private ContextMenu.ContextMenuInfo f1176m;

    /* renamed from: n  reason: collision with root package name */
    CharSequence f1177n;

    /* renamed from: o  reason: collision with root package name */
    Drawable f1178o;

    /* renamed from: p  reason: collision with root package name */
    View f1179p;

    /* renamed from: x  reason: collision with root package name */
    private i f1187x;

    /* renamed from: z  reason: collision with root package name */
    private boolean f1189z;

    /* renamed from: l  reason: collision with root package name */
    private int f1175l = 0;

    /* renamed from: q  reason: collision with root package name */
    private boolean f1180q = false;

    /* renamed from: r  reason: collision with root package name */
    private boolean f1181r = false;

    /* renamed from: s  reason: collision with root package name */
    private boolean f1182s = false;

    /* renamed from: t  reason: collision with root package name */
    private boolean f1183t = false;

    /* renamed from: u  reason: collision with root package name */
    private boolean f1184u = false;

    /* renamed from: v  reason: collision with root package name */
    private ArrayList<i> f1185v = new ArrayList<>();

    /* renamed from: w  reason: collision with root package name */
    private CopyOnWriteArrayList<WeakReference<m>> f1186w = new CopyOnWriteArrayList<>();

    /* renamed from: y  reason: collision with root package name */
    private boolean f1188y = false;

    /* renamed from: f  reason: collision with root package name */
    private ArrayList<i> f1169f = new ArrayList<>();

    /* renamed from: g  reason: collision with root package name */
    private ArrayList<i> f1170g = new ArrayList<>();

    /* renamed from: h  reason: collision with root package name */
    private boolean f1171h = true;

    /* renamed from: i  reason: collision with root package name */
    private ArrayList<i> f1172i = new ArrayList<>();

    /* renamed from: j  reason: collision with root package name */
    private ArrayList<i> f1173j = new ArrayList<>();

    /* renamed from: k  reason: collision with root package name */
    private boolean f1174k = true;

    /* compiled from: MenuBuilder.java */
    /* loaded from: classes.dex */
    public interface a {
        boolean a(g gVar, MenuItem menuItem);

        void b(g gVar);
    }

    /* compiled from: MenuBuilder.java */
    /* loaded from: classes.dex */
    public interface b {
        boolean b(i iVar);
    }

    public g(Context context) {
        this.f1164a = context;
        this.f1165b = context.getResources();
        f0(true);
    }

    private static int D(int i10) {
        int i11 = ((-65536) & i10) >> 16;
        if (i11 >= 0) {
            int[] iArr = A;
            if (i11 < iArr.length) {
                return (i10 & Settings.DEFAULT_INITIAL_WINDOW_SIZE) | (iArr[i11] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    private void P(int i10, boolean z10) {
        if (i10 >= 0 && i10 < this.f1169f.size()) {
            this.f1169f.remove(i10);
            if (z10) {
                M(true);
            }
        }
    }

    private void a0(int i10, CharSequence charSequence, int i11, Drawable drawable, View view) {
        Resources E = E();
        if (view != null) {
            this.f1179p = view;
            this.f1177n = null;
            this.f1178o = null;
        } else {
            if (i10 > 0) {
                this.f1177n = E.getText(i10);
            } else if (charSequence != null) {
                this.f1177n = charSequence;
            }
            if (i11 > 0) {
                this.f1178o = androidx.core.content.b.getDrawable(w(), i11);
            } else if (drawable != null) {
                this.f1178o = drawable;
            }
            this.f1179p = null;
        }
        M(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0019, code lost:
        if (androidx.core.view.r2.e(android.view.ViewConfiguration.get(r2.f1164a), r2.f1164a) != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void f0(boolean r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L1c
            android.content.res.Resources r3 = r2.f1165b
            android.content.res.Configuration r3 = r3.getConfiguration()
            int r3 = r3.keyboard
            r0 = 1
            if (r3 == r0) goto L1c
            android.content.Context r3 = r2.f1164a
            android.view.ViewConfiguration r3 = android.view.ViewConfiguration.get(r3)
            android.content.Context r1 = r2.f1164a
            boolean r3 = androidx.core.view.r2.e(r3, r1)
            if (r3 == 0) goto L1c
            goto L1d
        L1c:
            r0 = 0
        L1d:
            r2.f1167d = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.g.f0(boolean):void");
    }

    private i g(int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        return new i(this, i10, i11, i12, i13, charSequence, i14);
    }

    private void i(boolean z10) {
        if (this.f1186w.isEmpty()) {
            return;
        }
        h0();
        Iterator<WeakReference<m>> it2 = this.f1186w.iterator();
        while (it2.hasNext()) {
            WeakReference<m> next = it2.next();
            m mVar = next.get();
            if (mVar == null) {
                this.f1186w.remove(next);
            } else {
                mVar.i(z10);
            }
        }
        g0();
    }

    private void j(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray != null && !this.f1186w.isEmpty()) {
            Iterator<WeakReference<m>> it2 = this.f1186w.iterator();
            while (it2.hasNext()) {
                WeakReference<m> next = it2.next();
                m mVar = next.get();
                if (mVar == null) {
                    this.f1186w.remove(next);
                } else {
                    int id2 = mVar.getId();
                    if (id2 > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id2)) != null) {
                        mVar.f(parcelable);
                    }
                }
            }
        }
    }

    private void k(Bundle bundle) {
        Parcelable h10;
        if (this.f1186w.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        Iterator<WeakReference<m>> it2 = this.f1186w.iterator();
        while (it2.hasNext()) {
            WeakReference<m> next = it2.next();
            m mVar = next.get();
            if (mVar == null) {
                this.f1186w.remove(next);
            } else {
                int id2 = mVar.getId();
                if (id2 > 0 && (h10 = mVar.h()) != null) {
                    sparseArray.put(id2, h10);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
    }

    private boolean l(r rVar, m mVar) {
        boolean z10 = false;
        if (this.f1186w.isEmpty()) {
            return false;
        }
        if (mVar != null) {
            z10 = mVar.g(rVar);
        }
        Iterator<WeakReference<m>> it2 = this.f1186w.iterator();
        while (it2.hasNext()) {
            WeakReference<m> next = it2.next();
            m mVar2 = next.get();
            if (mVar2 == null) {
                this.f1186w.remove(next);
            } else if (!z10) {
                z10 = mVar2.g(rVar);
            }
        }
        return z10;
    }

    private static int p(ArrayList<i> arrayList, int i10) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).f() <= i10) {
                return size + 1;
            }
        }
        return 0;
    }

    public View A() {
        return this.f1179p;
    }

    public ArrayList<i> B() {
        t();
        return this.f1173j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean C() {
        return this.f1183t;
    }

    Resources E() {
        return this.f1165b;
    }

    public ArrayList<i> G() {
        if (!this.f1171h) {
            return this.f1170g;
        }
        this.f1170g.clear();
        int size = this.f1169f.size();
        for (int i10 = 0; i10 < size; i10++) {
            i iVar = this.f1169f.get(i10);
            if (iVar.isVisible()) {
                this.f1170g.add(iVar);
            }
        }
        this.f1171h = false;
        this.f1174k = true;
        return this.f1170g;
    }

    public boolean H() {
        return this.f1188y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean I() {
        return this.f1166c;
    }

    public boolean J() {
        return this.f1167d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void K(i iVar) {
        this.f1174k = true;
        M(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void L(i iVar) {
        this.f1171h = true;
        M(true);
    }

    public void M(boolean z10) {
        if (!this.f1180q) {
            if (z10) {
                this.f1171h = true;
                this.f1174k = true;
            }
            i(z10);
            return;
        }
        this.f1181r = true;
        if (z10) {
            this.f1182s = true;
        }
    }

    public boolean N(MenuItem menuItem, int i10) {
        return O(menuItem, null, i10);
    }

    public boolean O(MenuItem menuItem, m mVar, int i10) {
        boolean z10;
        i iVar = (i) menuItem;
        if (iVar == null || !iVar.isEnabled()) {
            return false;
        }
        boolean k10 = iVar.k();
        androidx.core.view.b a10 = iVar.a();
        if (a10 != null && a10.a()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (iVar.j()) {
            k10 |= iVar.expandActionView();
            if (k10) {
                e(true);
            }
        } else if (!iVar.hasSubMenu() && !z10) {
            if ((i10 & 1) == 0) {
                e(true);
            }
        } else {
            if ((i10 & 4) == 0) {
                e(false);
            }
            if (!iVar.hasSubMenu()) {
                iVar.x(new r(w(), this, iVar));
            }
            r rVar = (r) iVar.getSubMenu();
            if (z10) {
                a10.f(rVar);
            }
            k10 |= l(rVar, mVar);
            if (!k10) {
                e(true);
            }
        }
        return k10;
    }

    public void Q(m mVar) {
        Iterator<WeakReference<m>> it2 = this.f1186w.iterator();
        while (it2.hasNext()) {
            WeakReference<m> next = it2.next();
            m mVar2 = next.get();
            if (mVar2 == null || mVar2 == mVar) {
                this.f1186w.remove(next);
            }
        }
    }

    public void R(Bundle bundle) {
        MenuItem findItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(v());
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((r) item.getSubMenu()).R(bundle);
            }
        }
        int i11 = bundle.getInt("android:menu:expandedactionview");
        if (i11 > 0 && (findItem = findItem(i11)) != null) {
            findItem.expandActionView();
        }
    }

    public void S(Bundle bundle) {
        j(bundle);
    }

    public void T(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((r) item.getSubMenu()).T(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(v(), sparseArray);
        }
    }

    public void U(Bundle bundle) {
        k(bundle);
    }

    public void V(a aVar) {
        this.f1168e = aVar;
    }

    public g W(int i10) {
        this.f1175l = i10;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void X(MenuItem menuItem) {
        boolean z10;
        int groupId = menuItem.getGroupId();
        int size = this.f1169f.size();
        h0();
        for (int i10 = 0; i10 < size; i10++) {
            i iVar = this.f1169f.get(i10);
            if (iVar.getGroupId() == groupId && iVar.m() && iVar.isCheckable()) {
                if (iVar == menuItem) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                iVar.s(z10);
            }
        }
        g0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public g Y(int i10) {
        a0(0, null, i10, null, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public g Z(Drawable drawable) {
        a0(0, null, 0, drawable, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MenuItem a(int i10, int i11, int i12, CharSequence charSequence) {
        int D = D(i12);
        i g10 = g(i10, i11, i12, D, charSequence, this.f1175l);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f1176m;
        if (contextMenuInfo != null) {
            g10.v(contextMenuInfo);
        }
        ArrayList<i> arrayList = this.f1169f;
        arrayList.add(p(arrayList, D), g10);
        M(true);
        return g10;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        int i14;
        Intent intent2;
        int i15;
        PackageManager packageManager = this.f1164a.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        if (queryIntentActivityOptions != null) {
            i14 = queryIntentActivityOptions.size();
        } else {
            i14 = 0;
        }
        if ((i13 & 1) == 0) {
            removeGroup(i10);
        }
        for (int i16 = 0; i16 < i14; i16++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i16);
            int i17 = resolveInfo.specificIndex;
            if (i17 < 0) {
                intent2 = intent;
            } else {
                intent2 = intentArr[i17];
            }
            Intent intent3 = new Intent(intent2);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent3.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent4 = add(i10, i11, i12, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent3);
            if (menuItemArr != null && (i15 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i15] = intent4;
            }
        }
        return i14;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public void b(m mVar) {
        c(mVar, this.f1164a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public g b0(int i10) {
        a0(i10, null, 0, null, null);
        return this;
    }

    public void c(m mVar, Context context) {
        this.f1186w.add(new WeakReference<>(mVar));
        mVar.l(context, this);
        this.f1174k = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public g c0(CharSequence charSequence) {
        a0(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.Menu
    public void clear() {
        i iVar = this.f1187x;
        if (iVar != null) {
            f(iVar);
        }
        this.f1169f.clear();
        M(true);
    }

    public void clearHeader() {
        this.f1178o = null;
        this.f1177n = null;
        this.f1179p = null;
        M(false);
    }

    @Override // android.view.Menu
    public void close() {
        e(true);
    }

    public void d() {
        a aVar = this.f1168e;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public g d0(View view) {
        a0(0, null, 0, null, view);
        return this;
    }

    public final void e(boolean z10) {
        if (this.f1184u) {
            return;
        }
        this.f1184u = true;
        Iterator<WeakReference<m>> it2 = this.f1186w.iterator();
        while (it2.hasNext()) {
            WeakReference<m> next = it2.next();
            m mVar = next.get();
            if (mVar == null) {
                this.f1186w.remove(next);
            } else {
                mVar.c(this, z10);
            }
        }
        this.f1184u = false;
    }

    public void e0(boolean z10) {
        this.f1189z = z10;
    }

    public boolean f(i iVar) {
        boolean z10 = false;
        if (!this.f1186w.isEmpty() && this.f1187x == iVar) {
            h0();
            Iterator<WeakReference<m>> it2 = this.f1186w.iterator();
            while (it2.hasNext()) {
                WeakReference<m> next = it2.next();
                m mVar = next.get();
                if (mVar == null) {
                    this.f1186w.remove(next);
                } else {
                    z10 = mVar.k(this, iVar);
                    if (z10) {
                        break;
                    }
                }
            }
            g0();
            if (z10) {
                this.f1187x = null;
            }
        }
        return z10;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i10) {
        MenuItem findItem;
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = this.f1169f.get(i11);
            if (iVar.getItemId() == i10) {
                return iVar;
            }
            if (iVar.hasSubMenu() && (findItem = iVar.getSubMenu().findItem(i10)) != null) {
                return findItem;
            }
        }
        return null;
    }

    public void g0() {
        this.f1180q = false;
        if (this.f1181r) {
            this.f1181r = false;
            M(this.f1182s);
        }
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i10) {
        return this.f1169f.get(i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean h(g gVar, MenuItem menuItem) {
        a aVar = this.f1168e;
        if (aVar != null && aVar.a(gVar, menuItem)) {
            return true;
        }
        return false;
    }

    public void h0() {
        if (!this.f1180q) {
            this.f1180q = true;
            this.f1181r = false;
            this.f1182s = false;
        }
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f1189z) {
            return true;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f1169f.get(i10).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        if (r(i10, keyEvent) != null) {
            return true;
        }
        return false;
    }

    public boolean m(i iVar) {
        boolean z10 = false;
        if (this.f1186w.isEmpty()) {
            return false;
        }
        h0();
        Iterator<WeakReference<m>> it2 = this.f1186w.iterator();
        while (it2.hasNext()) {
            WeakReference<m> next = it2.next();
            m mVar = next.get();
            if (mVar == null) {
                this.f1186w.remove(next);
            } else {
                z10 = mVar.d(this, iVar);
                if (z10) {
                    break;
                }
            }
        }
        g0();
        if (z10) {
            this.f1187x = iVar;
        }
        return z10;
    }

    public int n(int i10) {
        return o(i10, 0);
    }

    public int o(int i10, int i11) {
        int size = size();
        if (i11 < 0) {
            i11 = 0;
        }
        while (i11 < size) {
            if (this.f1169f.get(i11).getGroupId() == i10) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i10, int i11) {
        return N(findItem(i10), i11);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        boolean z10;
        i r10 = r(i10, keyEvent);
        if (r10 != null) {
            z10 = N(r10, i11);
        } else {
            z10 = false;
        }
        if ((i11 & 2) != 0) {
            e(true);
        }
        return z10;
    }

    public int q(int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.f1169f.get(i11).getItemId() == i10) {
                return i11;
            }
        }
        return -1;
    }

    i r(int i10, KeyEvent keyEvent) {
        char numericShortcut;
        ArrayList<i> arrayList = this.f1185v;
        arrayList.clear();
        s(arrayList, i10, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean I = I();
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = arrayList.get(i11);
            if (I) {
                numericShortcut = iVar.getAlphabeticShortcut();
            } else {
                numericShortcut = iVar.getNumericShortcut();
            }
            char[] cArr = keyData.meta;
            if ((numericShortcut == cArr[0] && (metaState & 2) == 0) || ((numericShortcut == cArr[2] && (metaState & 2) != 0) || (I && numericShortcut == '\b' && i10 == 67))) {
                return iVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public void removeGroup(int i10) {
        int n10 = n(i10);
        if (n10 >= 0) {
            int size = this.f1169f.size() - n10;
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                if (i11 >= size || this.f1169f.get(n10).getGroupId() != i10) {
                    break;
                }
                P(n10, false);
                i11 = i12;
            }
            M(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i10) {
        P(q(i10), true);
    }

    void s(List<i> list, int i10, KeyEvent keyEvent) {
        char numericShortcut;
        int numericModifiers;
        boolean z10;
        boolean I = I();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (!keyEvent.getKeyData(keyData) && i10 != 67) {
            return;
        }
        int size = this.f1169f.size();
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = this.f1169f.get(i11);
            if (iVar.hasSubMenu()) {
                ((g) iVar.getSubMenu()).s(list, i10, keyEvent);
            }
            if (I) {
                numericShortcut = iVar.getAlphabeticShortcut();
            } else {
                numericShortcut = iVar.getNumericShortcut();
            }
            if (I) {
                numericModifiers = iVar.getAlphabeticModifiers();
            } else {
                numericModifiers = iVar.getNumericModifiers();
            }
            if ((modifiers & 69647) == (numericModifiers & 69647)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 && numericShortcut != 0) {
                char[] cArr = keyData.meta;
                if ((numericShortcut == cArr[0] || numericShortcut == cArr[2] || (I && numericShortcut == '\b' && i10 == 67)) && iVar.isEnabled()) {
                    list.add(iVar);
                }
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i10, boolean z10, boolean z11) {
        int size = this.f1169f.size();
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = this.f1169f.get(i11);
            if (iVar.getGroupId() == i10) {
                iVar.t(z11);
                iVar.setCheckable(z10);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z10) {
        this.f1188y = z10;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i10, boolean z10) {
        int size = this.f1169f.size();
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = this.f1169f.get(i11);
            if (iVar.getGroupId() == i10) {
                iVar.setEnabled(z10);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i10, boolean z10) {
        int size = this.f1169f.size();
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = this.f1169f.get(i11);
            if (iVar.getGroupId() == i10 && iVar.y(z10)) {
                z11 = true;
            }
        }
        if (z11) {
            M(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.f1166c = z10;
        M(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f1169f.size();
    }

    public void t() {
        ArrayList<i> G = G();
        if (!this.f1174k) {
            return;
        }
        Iterator<WeakReference<m>> it2 = this.f1186w.iterator();
        boolean z10 = false;
        while (it2.hasNext()) {
            WeakReference<m> next = it2.next();
            m mVar = next.get();
            if (mVar == null) {
                this.f1186w.remove(next);
            } else {
                z10 |= mVar.j();
            }
        }
        if (z10) {
            this.f1172i.clear();
            this.f1173j.clear();
            int size = G.size();
            for (int i10 = 0; i10 < size; i10++) {
                i iVar = G.get(i10);
                if (iVar.l()) {
                    this.f1172i.add(iVar);
                } else {
                    this.f1173j.add(iVar);
                }
            }
        } else {
            this.f1172i.clear();
            this.f1173j.clear();
            this.f1173j.addAll(G());
        }
        this.f1174k = false;
    }

    public ArrayList<i> u() {
        t();
        return this.f1172i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String v() {
        return "android:menu:actionviewstates";
    }

    public Context w() {
        return this.f1164a;
    }

    public i x() {
        return this.f1187x;
    }

    public Drawable y() {
        return this.f1178o;
    }

    public CharSequence z() {
        return this.f1177n;
    }

    @Override // android.view.Menu
    public MenuItem add(int i10) {
        return a(0, 0, 0, this.f1165b.getString(i10));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10) {
        return addSubMenu(0, 0, 0, this.f1165b.getString(i10));
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return a(i10, i11, i12, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        i iVar = (i) a(i10, i11, i12, charSequence);
        r rVar = new r(this.f1164a, this, iVar);
        iVar.x(rVar);
        return rVar;
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, int i13) {
        return a(i10, i11, i12, this.f1165b.getString(i13));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return addSubMenu(i10, i11, i12, this.f1165b.getString(i13));
    }

    public g F() {
        return this;
    }
}
