package zendesk.classic.messaging.ui;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MessagingCellProps.java */
/* loaded from: classes5.dex */
public class s {

    /* renamed from: a  reason: collision with root package name */
    private final int f56547a;

    /* renamed from: b  reason: collision with root package name */
    private final int f56548b;

    /* renamed from: c  reason: collision with root package name */
    private final int f56549c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(int i10, int i11, int i12) {
        this.f56547a = i10;
        this.f56548b = i11;
        this.f56549c = i12;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(View view) {
        c(view, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(View view, View view2) {
        c(view, view2, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(View view, View view2, View view3) {
        if (view2 != null) {
            view2.setVisibility(this.f56547a);
        }
        if (view3 != null) {
            view3.setVisibility(this.f56549c);
        }
        ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).bottomMargin = this.f56548b;
        view.requestLayout();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        s sVar = (s) obj;
        if (this.f56547a == sVar.f56547a && this.f56548b == sVar.f56548b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.f56547a * 31) + this.f56548b;
    }
}
