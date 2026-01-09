package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.R$string;
import androidx.appcompat.view.menu.n;
import androidx.core.view.b;
import com.facebook.spectrum.image.ImageSize;
/* compiled from: MenuItemImpl.java */
/* loaded from: classes.dex */
public final class i implements v0.b {
    private View A;
    private androidx.core.view.b B;
    private MenuItem.OnActionExpandListener C;
    private ContextMenu.ContextMenuInfo E;

    /* renamed from: a  reason: collision with root package name */
    private final int f1194a;

    /* renamed from: b  reason: collision with root package name */
    private final int f1195b;

    /* renamed from: c  reason: collision with root package name */
    private final int f1196c;

    /* renamed from: d  reason: collision with root package name */
    private final int f1197d;

    /* renamed from: e  reason: collision with root package name */
    private CharSequence f1198e;

    /* renamed from: f  reason: collision with root package name */
    private CharSequence f1199f;

    /* renamed from: g  reason: collision with root package name */
    private Intent f1200g;

    /* renamed from: h  reason: collision with root package name */
    private char f1201h;

    /* renamed from: j  reason: collision with root package name */
    private char f1203j;

    /* renamed from: l  reason: collision with root package name */
    private Drawable f1205l;

    /* renamed from: n  reason: collision with root package name */
    g f1207n;

    /* renamed from: o  reason: collision with root package name */
    private r f1208o;

    /* renamed from: p  reason: collision with root package name */
    private Runnable f1209p;

    /* renamed from: q  reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f1210q;

    /* renamed from: r  reason: collision with root package name */
    private CharSequence f1211r;

    /* renamed from: s  reason: collision with root package name */
    private CharSequence f1212s;

    /* renamed from: z  reason: collision with root package name */
    private int f1219z;

    /* renamed from: i  reason: collision with root package name */
    private int f1202i = 4096;

    /* renamed from: k  reason: collision with root package name */
    private int f1204k = 4096;

    /* renamed from: m  reason: collision with root package name */
    private int f1206m = 0;

    /* renamed from: t  reason: collision with root package name */
    private ColorStateList f1213t = null;

    /* renamed from: u  reason: collision with root package name */
    private PorterDuff.Mode f1214u = null;

    /* renamed from: v  reason: collision with root package name */
    private boolean f1215v = false;

    /* renamed from: w  reason: collision with root package name */
    private boolean f1216w = false;

    /* renamed from: x  reason: collision with root package name */
    private boolean f1217x = false;

    /* renamed from: y  reason: collision with root package name */
    private int f1218y = 16;
    private boolean D = false;

    /* compiled from: MenuItemImpl.java */
    /* loaded from: classes.dex */
    class a implements b.InterfaceC0061b {
        a() {
        }

        @Override // androidx.core.view.b.InterfaceC0061b
        public void onActionProviderVisibilityChanged(boolean z10) {
            i iVar = i.this;
            iVar.f1207n.L(iVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(g gVar, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        this.f1207n = gVar;
        this.f1194a = i11;
        this.f1195b = i10;
        this.f1196c = i12;
        this.f1197d = i13;
        this.f1198e = charSequence;
        this.f1219z = i14;
    }

    private static void d(StringBuilder sb2, int i10, int i11, String str) {
        if ((i10 & i11) == i11) {
            sb2.append(str);
        }
    }

    private Drawable e(Drawable drawable) {
        if (drawable != null && this.f1217x && (this.f1215v || this.f1216w)) {
            drawable = androidx.core.graphics.drawable.a.r(drawable).mutate();
            if (this.f1215v) {
                androidx.core.graphics.drawable.a.o(drawable, this.f1213t);
            }
            if (this.f1216w) {
                androidx.core.graphics.drawable.a.p(drawable, this.f1214u);
            }
            this.f1217x = false;
        }
        return drawable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean A() {
        if (this.f1207n.J() && g() != 0) {
            return true;
        }
        return false;
    }

    public boolean B() {
        if ((this.f1219z & 4) == 4) {
            return true;
        }
        return false;
    }

    @Override // v0.b
    public androidx.core.view.b a() {
        return this.B;
    }

    @Override // v0.b
    public v0.b b(androidx.core.view.b bVar) {
        androidx.core.view.b bVar2 = this.B;
        if (bVar2 != null) {
            bVar2.h();
        }
        this.A = null;
        this.B = bVar;
        this.f1207n.M(true);
        androidx.core.view.b bVar3 = this.B;
        if (bVar3 != null) {
            bVar3.j(new a());
        }
        return this;
    }

    public void c() {
        this.f1207n.K(this);
    }

    @Override // v0.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f1219z & 8) == 0) {
            return false;
        }
        if (this.A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener != null && !onActionExpandListener.onMenuItemActionCollapse(this)) {
            return false;
        }
        return this.f1207n.f(this);
    }

    @Override // v0.b, android.view.MenuItem
    public boolean expandActionView() {
        if (!j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener != null && !onActionExpandListener.onMenuItemActionExpand(this)) {
            return false;
        }
        return this.f1207n.m(this);
    }

    public int f() {
        return this.f1197d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public char g() {
        if (this.f1207n.I()) {
            return this.f1203j;
        }
        return this.f1201h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // v0.b, android.view.MenuItem
    public View getActionView() {
        View view = this.A;
        if (view != null) {
            return view;
        }
        androidx.core.view.b bVar = this.B;
        if (bVar != null) {
            View d10 = bVar.d(this);
            this.A = d10;
            return d10;
        }
        return null;
    }

    @Override // v0.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f1204k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f1203j;
    }

    @Override // v0.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f1211r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f1195b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f1205l;
        if (drawable != null) {
            return e(drawable);
        }
        if (this.f1206m != 0) {
            Drawable b10 = g.a.b(this.f1207n.w(), this.f1206m);
            this.f1206m = 0;
            this.f1205l = b10;
            return e(b10);
        }
        return null;
    }

    @Override // v0.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f1213t;
    }

    @Override // v0.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f1214u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f1200g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f1194a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.E;
    }

    @Override // v0.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f1202i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f1201h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f1196c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f1208o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f1198e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f1199f;
        if (charSequence == null) {
            return this.f1198e;
        }
        return charSequence;
    }

    @Override // v0.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f1212s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String h() {
        int i10;
        char g10 = g();
        if (g10 == 0) {
            return "";
        }
        Resources resources = this.f1207n.w().getResources();
        StringBuilder sb2 = new StringBuilder();
        if (ViewConfiguration.get(this.f1207n.w()).hasPermanentMenuKey()) {
            sb2.append(resources.getString(R$string.abc_prepend_shortcut_label));
        }
        if (this.f1207n.I()) {
            i10 = this.f1204k;
        } else {
            i10 = this.f1202i;
        }
        d(sb2, i10, ImageSize.MAX_IMAGE_SIDE_DIMENSION, resources.getString(R$string.abc_menu_meta_shortcut_label));
        d(sb2, i10, 4096, resources.getString(R$string.abc_menu_ctrl_shortcut_label));
        d(sb2, i10, 2, resources.getString(R$string.abc_menu_alt_shortcut_label));
        d(sb2, i10, 1, resources.getString(R$string.abc_menu_shift_shortcut_label));
        d(sb2, i10, 4, resources.getString(R$string.abc_menu_sym_shortcut_label));
        d(sb2, i10, 8, resources.getString(R$string.abc_menu_function_shortcut_label));
        if (g10 != '\b') {
            if (g10 != '\n') {
                if (g10 != ' ') {
                    sb2.append(g10);
                } else {
                    sb2.append(resources.getString(R$string.abc_menu_space_shortcut_label));
                }
            } else {
                sb2.append(resources.getString(R$string.abc_menu_enter_shortcut_label));
            }
        } else {
            sb2.append(resources.getString(R$string.abc_menu_delete_shortcut_label));
        }
        return sb2.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        if (this.f1208o != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence i(n.a aVar) {
        if (aVar != null && aVar.d()) {
            return getTitleCondensed();
        }
        return getTitle();
    }

    @Override // v0.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        if ((this.f1218y & 1) == 1) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        if ((this.f1218y & 2) == 2) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        if ((this.f1218y & 16) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        androidx.core.view.b bVar = this.B;
        if (bVar != null && bVar.g()) {
            if ((this.f1218y & 8) == 0 && this.B.b()) {
                return true;
            }
            return false;
        } else if ((this.f1218y & 8) == 0) {
            return true;
        } else {
            return false;
        }
    }

    public boolean j() {
        androidx.core.view.b bVar;
        if ((this.f1219z & 8) == 0) {
            return false;
        }
        if (this.A == null && (bVar = this.B) != null) {
            this.A = bVar.d(this);
        }
        if (this.A == null) {
            return false;
        }
        return true;
    }

    public boolean k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f1210q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        g gVar = this.f1207n;
        if (gVar.h(gVar, this)) {
            return true;
        }
        Runnable runnable = this.f1209p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f1200g != null) {
            try {
                this.f1207n.w().startActivity(this.f1200g);
                return true;
            } catch (ActivityNotFoundException e10) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e10);
            }
        }
        androidx.core.view.b bVar = this.B;
        if (bVar != null && bVar.e()) {
            return true;
        }
        return false;
    }

    public boolean l() {
        if ((this.f1218y & 32) == 32) {
            return true;
        }
        return false;
    }

    public boolean m() {
        if ((this.f1218y & 4) != 0) {
            return true;
        }
        return false;
    }

    public boolean n() {
        if ((this.f1219z & 1) == 1) {
            return true;
        }
        return false;
    }

    public boolean o() {
        if ((this.f1219z & 2) == 2) {
            return true;
        }
        return false;
    }

    @Override // v0.b, android.view.MenuItem
    /* renamed from: p */
    public v0.b setActionView(int i10) {
        Context w10 = this.f1207n.w();
        setActionView(LayoutInflater.from(w10).inflate(i10, (ViewGroup) new LinearLayout(w10), false));
        return this;
    }

    @Override // v0.b, android.view.MenuItem
    /* renamed from: q */
    public v0.b setActionView(View view) {
        int i10;
        this.A = view;
        this.B = null;
        if (view != null && view.getId() == -1 && (i10 = this.f1194a) > 0) {
            view.setId(i10);
        }
        this.f1207n.K(this);
        return this;
    }

    public void r(boolean z10) {
        this.D = z10;
        this.f1207n.M(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(boolean z10) {
        int i10;
        int i11 = this.f1218y;
        int i12 = i11 & (-3);
        if (z10) {
            i10 = 2;
        } else {
            i10 = 0;
        }
        int i13 = i10 | i12;
        this.f1218y = i13;
        if (i11 != i13) {
            this.f1207n.M(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        if (this.f1203j == c10) {
            return this;
        }
        this.f1203j = Character.toLowerCase(c10);
        this.f1207n.M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        int i10 = this.f1218y;
        int i11 = (z10 ? 1 : 0) | (i10 & (-2));
        this.f1218y = i11;
        if (i10 != i11) {
            this.f1207n.M(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        if ((this.f1218y & 4) != 0) {
            this.f1207n.X(this);
        } else {
            s(z10);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        if (z10) {
            this.f1218y |= 16;
        } else {
            this.f1218y &= -17;
        }
        this.f1207n.M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f1206m = 0;
        this.f1205l = drawable;
        this.f1217x = true;
        this.f1207n.M(false);
        return this;
    }

    @Override // v0.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f1213t = colorStateList;
        this.f1215v = true;
        this.f1217x = true;
        this.f1207n.M(false);
        return this;
    }

    @Override // v0.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f1214u = mode;
        this.f1216w = true;
        this.f1217x = true;
        this.f1207n.M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f1200g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        if (this.f1201h == c10) {
            return this;
        }
        this.f1201h = c10;
        this.f1207n.M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f1210q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f1201h = c10;
        this.f1203j = Character.toLowerCase(c11);
        this.f1207n.M(false);
        return this;
    }

    @Override // v0.b, android.view.MenuItem
    public void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f1219z = i10;
        this.f1207n.K(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f1198e = charSequence;
        this.f1207n.M(false);
        r rVar = this.f1208o;
        if (rVar != null) {
            rVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f1199f = charSequence;
        this.f1207n.M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        if (y(z10)) {
            this.f1207n.L(this);
        }
        return this;
    }

    public void t(boolean z10) {
        int i10;
        int i11 = this.f1218y & (-5);
        if (z10) {
            i10 = 4;
        } else {
            i10 = 0;
        }
        this.f1218y = i10 | i11;
    }

    public String toString() {
        CharSequence charSequence = this.f1198e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public void u(boolean z10) {
        if (z10) {
            this.f1218y |= 32;
        } else {
            this.f1218y &= -33;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.E = contextMenuInfo;
    }

    @Override // v0.b, android.view.MenuItem
    /* renamed from: w */
    public v0.b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    public void x(r rVar) {
        this.f1208o = rVar;
        rVar.setHeaderTitle(getTitle());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean y(boolean z10) {
        int i10;
        int i11 = this.f1218y;
        int i12 = i11 & (-9);
        if (z10) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        int i13 = i10 | i12;
        this.f1218y = i13;
        if (i11 == i13) {
            return false;
        }
        return true;
    }

    public boolean z() {
        return this.f1207n.C();
    }

    @Override // android.view.MenuItem
    public v0.b setContentDescription(CharSequence charSequence) {
        this.f1211r = charSequence;
        this.f1207n.M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public v0.b setTooltipText(CharSequence charSequence) {
        this.f1212s = charSequence;
        this.f1207n.M(false);
        return this;
    }

    @Override // v0.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        if (this.f1203j == c10 && this.f1204k == i10) {
            return this;
        }
        this.f1203j = Character.toLowerCase(c10);
        this.f1204k = KeyEvent.normalizeMetaState(i10);
        this.f1207n.M(false);
        return this;
    }

    @Override // v0.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        if (this.f1201h == c10 && this.f1202i == i10) {
            return this;
        }
        this.f1201h = c10;
        this.f1202i = KeyEvent.normalizeMetaState(i10);
        this.f1207n.M(false);
        return this;
    }

    @Override // v0.b, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f1201h = c10;
        this.f1202i = KeyEvent.normalizeMetaState(i10);
        this.f1203j = Character.toLowerCase(c11);
        this.f1204k = KeyEvent.normalizeMetaState(i11);
        this.f1207n.M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f1205l = null;
        this.f1206m = i10;
        this.f1217x = true;
        this.f1207n.M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        return setTitle(this.f1207n.w().getString(i10));
    }
}
