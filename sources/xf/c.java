package xf;

import android.view.MenuItem;
import android.widget.PopupMenu;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class c implements PopupMenu.OnMenuItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f54756a;

    public /* synthetic */ c(i iVar) {
        this.f54756a = iVar;
    }

    @Override // android.widget.PopupMenu.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        return i.Q(this.f54756a, menuItem);
    }
}
