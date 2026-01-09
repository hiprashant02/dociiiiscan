package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
/* compiled from: ActionMenuItem.java */
/* loaded from: classes.dex */
public class a implements v0.b {

    /* renamed from: a  reason: collision with root package name */
    private final int f1078a;

    /* renamed from: b  reason: collision with root package name */
    private final int f1079b;

    /* renamed from: c  reason: collision with root package name */
    private final int f1080c;

    /* renamed from: d  reason: collision with root package name */
    private CharSequence f1081d;

    /* renamed from: e  reason: collision with root package name */
    private CharSequence f1082e;

    /* renamed from: f  reason: collision with root package name */
    private Intent f1083f;

    /* renamed from: g  reason: collision with root package name */
    private char f1084g;

    /* renamed from: i  reason: collision with root package name */
    private char f1086i;

    /* renamed from: k  reason: collision with root package name */
    private Drawable f1088k;

    /* renamed from: l  reason: collision with root package name */
    private Context f1089l;

    /* renamed from: m  reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f1090m;

    /* renamed from: n  reason: collision with root package name */
    private CharSequence f1091n;

    /* renamed from: o  reason: collision with root package name */
    private CharSequence f1092o;

    /* renamed from: h  reason: collision with root package name */
    private int f1085h = 4096;

    /* renamed from: j  reason: collision with root package name */
    private int f1087j = 4096;

    /* renamed from: p  reason: collision with root package name */
    private ColorStateList f1093p = null;

    /* renamed from: q  reason: collision with root package name */
    private PorterDuff.Mode f1094q = null;

    /* renamed from: r  reason: collision with root package name */
    private boolean f1095r = false;

    /* renamed from: s  reason: collision with root package name */
    private boolean f1096s = false;

    /* renamed from: t  reason: collision with root package name */
    private int f1097t = 16;

    public a(Context context, int i10, int i11, int i12, int i13, CharSequence charSequence) {
        this.f1089l = context;
        this.f1078a = i11;
        this.f1079b = i10;
        this.f1080c = i13;
        this.f1081d = charSequence;
    }

    private void c() {
        Drawable drawable = this.f1088k;
        if (drawable != null) {
            if (this.f1095r || this.f1096s) {
                Drawable r10 = androidx.core.graphics.drawable.a.r(drawable);
                this.f1088k = r10;
                Drawable mutate = r10.mutate();
                this.f1088k = mutate;
                if (this.f1095r) {
                    androidx.core.graphics.drawable.a.o(mutate, this.f1093p);
                }
                if (this.f1096s) {
                    androidx.core.graphics.drawable.a.p(this.f1088k, this.f1094q);
                }
            }
        }
    }

    @Override // v0.b
    public androidx.core.view.b a() {
        return null;
    }

    @Override // v0.b
    public v0.b b(androidx.core.view.b bVar) {
        throw new UnsupportedOperationException();
    }

    @Override // v0.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // v0.b, android.view.MenuItem
    /* renamed from: d */
    public v0.b setActionView(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // v0.b, android.view.MenuItem
    /* renamed from: e */
    public v0.b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // v0.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // v0.b, android.view.MenuItem
    /* renamed from: f */
    public v0.b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // v0.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // v0.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f1087j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f1086i;
    }

    @Override // v0.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f1091n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f1079b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f1088k;
    }

    @Override // v0.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f1093p;
    }

    @Override // v0.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f1094q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f1083f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f1078a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // v0.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f1085h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f1084g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f1080c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f1081d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f1082e;
        if (charSequence == null) {
            return this.f1081d;
        }
        return charSequence;
    }

    @Override // v0.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f1092o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // v0.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        if ((this.f1097t & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        if ((this.f1097t & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        if ((this.f1097t & 16) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        if ((this.f1097t & 8) == 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        this.f1086i = Character.toLowerCase(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        this.f1097t = (z10 ? 1 : 0) | (this.f1097t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        int i10;
        int i11 = this.f1097t & (-3);
        if (z10) {
            i10 = 2;
        } else {
            i10 = 0;
        }
        this.f1097t = i10 | i11;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        int i10;
        int i11 = this.f1097t & (-17);
        if (z10) {
            i10 = 16;
        } else {
            i10 = 0;
        }
        this.f1097t = i10 | i11;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f1088k = drawable;
        c();
        return this;
    }

    @Override // v0.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f1093p = colorStateList;
        this.f1095r = true;
        c();
        return this;
    }

    @Override // v0.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f1094q = mode;
        this.f1096s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f1083f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        this.f1084g = c10;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f1090m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f1084g = c10;
        this.f1086i = Character.toLowerCase(c11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f1081d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f1082e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        int i10 = 8;
        int i11 = this.f1097t & 8;
        if (z10) {
            i10 = 0;
        }
        this.f1097t = i11 | i10;
        return this;
    }

    @Override // v0.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f1086i = Character.toLowerCase(c10);
        this.f1087j = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public v0.b setContentDescription(CharSequence charSequence) {
        this.f1091n = charSequence;
        return this;
    }

    @Override // v0.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        this.f1084g = c10;
        this.f1085h = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        this.f1081d = this.f1089l.getResources().getString(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public v0.b setTooltipText(CharSequence charSequence) {
        this.f1092o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f1088k = androidx.core.content.b.getDrawable(this.f1089l, i10);
        c();
        return this;
    }

    @Override // v0.b, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f1084g = c10;
        this.f1085h = KeyEvent.normalizeMetaState(i10);
        this.f1086i = Character.toLowerCase(c11);
        this.f1087j = KeyEvent.normalizeMetaState(i11);
        return this;
    }

    @Override // v0.b, android.view.MenuItem
    public void setShowAsAction(int i10) {
    }
}
