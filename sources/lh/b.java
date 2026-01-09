package lh;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.e0;
import com.mikepenz.materialdrawer.R$id;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import jh.b;
/* compiled from: AbstractDrawerItem.java */
/* loaded from: classes2.dex */
public abstract class b<T, VH extends RecyclerView.e0> implements mh.a<T, VH>, mh.b<T> {

    /* renamed from: g  reason: collision with root package name */
    private mh.a f48532g;

    /* renamed from: h  reason: collision with root package name */
    protected List<mh.a> f48533h;

    /* renamed from: a  reason: collision with root package name */
    protected long f48526a = -1;

    /* renamed from: b  reason: collision with root package name */
    protected boolean f48527b = true;

    /* renamed from: c  reason: collision with root package name */
    protected boolean f48528c = false;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f48529d = true;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f48530e = true;

    /* renamed from: f  reason: collision with root package name */
    public b.a f48531f = null;

    /* renamed from: i  reason: collision with root package name */
    private boolean f48534i = false;

    public b.a a() {
        return this.f48531f;
    }

    @Override // sg.p
    /* renamed from: b */
    public mh.a getParent() {
        return this.f48532g;
    }

    @Override // sg.l
    public void bindView(VH vh2, List<Object> list) {
        vh2.itemView.setTag(R$id.material_drawer_item, this);
    }

    public abstract VH c(View view);

    public boolean d() {
        return this.f48530e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass() && this.f48526a == ((b) obj).f48526a) {
            return true;
        }
        return false;
    }

    @Override // sg.p
    /* renamed from: f */
    public mh.a withParent(mh.a aVar) {
        this.f48532g = aVar;
        return this;
    }

    @Override // sg.l
    public boolean failedToRecycle(VH vh2) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T g(boolean z10) {
        this.f48529d = z10;
        return this;
    }

    @Override // mh.a
    public View generateView(Context context, ViewGroup viewGroup) {
        VH c10 = c(LayoutInflater.from(context).inflate(getLayoutRes(), viewGroup, false));
        bindView(c10, Collections.emptyList());
        return c10.itemView;
    }

    @Override // sg.j
    public long getIdentifier() {
        return this.f48526a;
    }

    @Override // sg.g
    public List<mh.a> getSubItems() {
        return this.f48533h;
    }

    @Override // sg.l
    public VH getViewHolder(ViewGroup viewGroup) {
        return c(LayoutInflater.from(viewGroup.getContext()).inflate(getLayoutRes(), viewGroup, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T h(List<mh.a> list) {
        this.f48533h = list;
        for (mh.a aVar : list) {
            aVar.withParent(this);
        }
        return this;
    }

    public int hashCode() {
        return Long.valueOf(this.f48526a).hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T i(mh.a... aVarArr) {
        if (this.f48533h == null) {
            this.f48533h = new ArrayList();
        }
        for (mh.a aVar : aVarArr) {
            aVar.withParent(this);
        }
        Collections.addAll(this.f48533h, aVarArr);
        return this;
    }

    @Override // sg.g
    public boolean isAutoExpanding() {
        return true;
    }

    @Override // mh.a, sg.l
    public boolean isEnabled() {
        return this.f48527b;
    }

    @Override // sg.g
    public boolean isExpanded() {
        return this.f48534i;
    }

    @Override // mh.a, sg.l
    public boolean isSelectable() {
        return this.f48529d;
    }

    @Override // mh.a, sg.l
    public boolean isSelected() {
        return this.f48528c;
    }

    @Override // sg.l
    public void unbindView(VH vh2) {
        vh2.itemView.clearAnimation();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sg.j
    public T withIdentifier(long j10) {
        this.f48526a = j10;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sg.g
    public T withIsExpanded(boolean z10) {
        this.f48534i = z10;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sg.l
    public T withSetSelected(boolean z10) {
        this.f48528c = z10;
        return this;
    }

    @Override // sg.l
    public void attachToWindow(VH vh2) {
    }

    @Override // sg.l
    public void detachFromWindow(VH vh2) {
    }

    public void e(mh.a aVar, View view) {
    }
}
