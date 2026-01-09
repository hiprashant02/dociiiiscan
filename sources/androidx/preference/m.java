package androidx.preference;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.g1;
import androidx.recyclerview.widget.RecyclerView;
/* compiled from: PreferenceViewHolder.java */
/* loaded from: classes.dex */
public class m extends RecyclerView.e0 {

    /* renamed from: b  reason: collision with root package name */
    private final Drawable f5977b;

    /* renamed from: c  reason: collision with root package name */
    private ColorStateList f5978c;

    /* renamed from: d  reason: collision with root package name */
    private final SparseArray<View> f5979d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f5980e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f5981f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(View view) {
        super(view);
        SparseArray<View> sparseArray = new SparseArray<>(4);
        this.f5979d = sparseArray;
        TextView textView = (TextView) view.findViewById(16908310);
        sparseArray.put(16908310, textView);
        sparseArray.put(16908304, view.findViewById(16908304));
        sparseArray.put(16908294, view.findViewById(16908294));
        int i10 = R$id.icon_frame;
        sparseArray.put(i10, view.findViewById(i10));
        sparseArray.put(16908350, view.findViewById(16908350));
        this.f5977b = view.getBackground();
        if (textView != null) {
            this.f5978c = textView.getTextColors();
        }
    }

    public View c(int i10) {
        View view = this.f5979d.get(i10);
        if (view != null) {
            return view;
        }
        View findViewById = this.itemView.findViewById(i10);
        if (findViewById != null) {
            this.f5979d.put(i10, findViewById);
        }
        return findViewById;
    }

    public boolean d() {
        return this.f5980e;
    }

    public boolean e() {
        return this.f5981f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        Drawable background = this.itemView.getBackground();
        Drawable drawable = this.f5977b;
        if (background != drawable) {
            g1.t0(this.itemView, drawable);
        }
        TextView textView = (TextView) c(16908310);
        if (textView != null && this.f5978c != null && !textView.getTextColors().equals(this.f5978c)) {
            textView.setTextColor(this.f5978c);
        }
    }

    public void g(boolean z10) {
        this.f5980e = z10;
    }

    public void h(boolean z10) {
        this.f5981f = z10;
    }
}
