package o9;

import android.content.res.Resources;
import android.graphics.drawable.InsetDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.hbb20.R$dimen;
import com.hbb20.R$drawable;
import com.hbb20.R$layout;
import o9.e;
/* compiled from: DefaultScrollerViewProvider.java */
/* loaded from: classes2.dex */
public class b extends c {

    /* renamed from: d  reason: collision with root package name */
    protected View f49456d;

    /* renamed from: e  reason: collision with root package name */
    protected View f49457e;

    @Override // o9.c
    public int b() {
        float width;
        int width2;
        if (e().l()) {
            width = this.f49457e.getHeight() / 2.0f;
            width2 = this.f49456d.getHeight();
        } else {
            width = this.f49457e.getWidth() / 2.0f;
            width2 = this.f49456d.getWidth();
        }
        return (int) (width - width2);
    }

    @Override // o9.c
    protected d j() {
        return new a(new e.c(this.f49456d).b(1.0f).c(1.0f).a());
    }

    @Override // o9.c
    public TextView k() {
        return (TextView) this.f49456d;
    }

    @Override // o9.c
    public View l(ViewGroup viewGroup) {
        View inflate = LayoutInflater.from(c()).inflate(R$layout.fastscroll__default_bubble, viewGroup, false);
        this.f49456d = inflate;
        return inflate;
    }

    @Override // o9.c
    protected d m() {
        return null;
    }

    @Override // o9.c
    public View n(ViewGroup viewGroup) {
        int dimensionPixelSize;
        int i10;
        int i11;
        this.f49457e = new View(c());
        int i12 = 0;
        if (e().l()) {
            dimensionPixelSize = 0;
        } else {
            dimensionPixelSize = c().getResources().getDimensionPixelSize(R$dimen.fastscroll__handle_inset);
        }
        if (e().l()) {
            i12 = c().getResources().getDimensionPixelSize(R$dimen.fastscroll__handle_inset);
        }
        int i13 = i12;
        com.futuremind.recyclerviewfastscroll.c.d(this.f49457e, new InsetDrawable(androidx.core.content.b.getDrawable(c(), R$drawable.fastscroll__default_handle), i13, dimensionPixelSize, i13, dimensionPixelSize));
        Resources resources = c().getResources();
        if (e().l()) {
            i10 = R$dimen.fastscroll__handle_clickable_width;
        } else {
            i10 = R$dimen.fastscroll__handle_height;
        }
        int dimensionPixelSize2 = resources.getDimensionPixelSize(i10);
        Resources resources2 = c().getResources();
        if (e().l()) {
            i11 = R$dimen.fastscroll__handle_height;
        } else {
            i11 = R$dimen.fastscroll__handle_clickable_width;
        }
        this.f49457e.setLayoutParams(new ViewGroup.LayoutParams(dimensionPixelSize2, resources2.getDimensionPixelSize(i11)));
        return this.f49457e;
    }
}
