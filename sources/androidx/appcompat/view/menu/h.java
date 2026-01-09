package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.R$layout;
import androidx.appcompat.app.c;
import androidx.appcompat.view.menu.m;
/* compiled from: MenuDialogHelper.java */
/* loaded from: classes.dex */
class h implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, m.a {

    /* renamed from: a  reason: collision with root package name */
    private g f1190a;

    /* renamed from: b  reason: collision with root package name */
    private androidx.appcompat.app.c f1191b;

    /* renamed from: c  reason: collision with root package name */
    e f1192c;

    /* renamed from: d  reason: collision with root package name */
    private m.a f1193d;

    public h(g gVar) {
        this.f1190a = gVar;
    }

    public void a() {
        androidx.appcompat.app.c cVar = this.f1191b;
        if (cVar != null) {
            cVar.dismiss();
        }
    }

    public void b(IBinder iBinder) {
        g gVar = this.f1190a;
        c.a aVar = new c.a(gVar.w());
        e eVar = new e(aVar.b(), R$layout.abc_list_menu_item_layout);
        this.f1192c = eVar;
        eVar.e(this);
        this.f1190a.b(this.f1192c);
        aVar.c(this.f1192c.a(), this);
        View A = gVar.A();
        if (A != null) {
            aVar.e(A);
        } else {
            aVar.f(gVar.y()).u(gVar.z());
        }
        aVar.o(this);
        androidx.appcompat.app.c a10 = aVar.a();
        this.f1191b = a10;
        a10.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f1191b.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f1191b.show();
    }

    @Override // androidx.appcompat.view.menu.m.a
    public void c(g gVar, boolean z10) {
        if (z10 || gVar == this.f1190a) {
            a();
        }
        m.a aVar = this.f1193d;
        if (aVar != null) {
            aVar.c(gVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.m.a
    public boolean d(g gVar) {
        m.a aVar = this.f1193d;
        if (aVar != null) {
            return aVar.d(gVar);
        }
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i10) {
        this.f1190a.N((i) this.f1192c.a().getItem(i10), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f1192c.c(this.f1190a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i10 == 82 || i10 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f1191b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f1191b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f1190a.e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f1190a.performShortcut(i10, keyEvent, 0);
    }
}
