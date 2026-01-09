package s4;

import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.NewBatchEditorActivity;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.f0;
import g5.q7;
import java.util.ArrayList;
/* compiled from: NewBatchEditorCropAdapter.java */
/* loaded from: classes.dex */
public class n extends androidx.viewpager.widget.a {

    /* renamed from: h */
    private final LayoutInflater f52252h;

    /* renamed from: i */
    public NewBatchEditorActivity f52253i;

    /* renamed from: j */
    public ArrayList<q7> f52254j;

    public n(NewBatchEditorActivity newBatchEditorActivity, ArrayList<q7> arrayList) {
        this.f52253i = newBatchEditorActivity;
        this.f52254j = arrayList;
        this.f52252h = (LayoutInflater) newBatchEditorActivity.getSystemService("layout_inflater");
    }

    public static /* synthetic */ m2.e e(f0 f0Var, q7 q7Var, m2.e eVar) {
        f0Var.J(q7Var.f43356o.rotation);
        return null;
    }

    public /* synthetic */ void f(f0 f0Var, q7 q7Var, Bitmap bitmap) {
        f0Var.N(q7Var, this.f52253i.f11273s, true).f(new m(f0Var, q7Var));
    }

    public /* synthetic */ void g(q7 q7Var) {
        try {
            if (this.f52253i.f11271q.f41896d != null) {
                q7Var.p();
                this.f52253i.f11271q.f41896d.setPagingEnabled(true);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public q7 d(int i10) {
        if (w4.S0(this.f52254j, i10)) {
            return this.f52254j.get(i10);
        }
        return null;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup viewGroup, int i10, Object obj) {
        viewGroup.removeView((View) obj);
        if (d(i10) != null) {
            d(i10).f43347f = false;
            if (d(i10).f43345d != null) {
                d(i10).f43345d.E();
            }
            d(i10).f43345d = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f52254j.size();
    }

    @Override // androidx.viewpager.widget.a
    public int getItemPosition(Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup viewGroup, int i10) {
        View inflate = this.f52252h.inflate(R.layout.multi_batch_edit_view_pager, viewGroup, false);
        q7 q7Var = this.f52254j.get(i10);
        com.cv.lufick.common.model.p pVar = q7Var.f43344c;
        f0 f0Var = new f0(false);
        f0Var.D(inflate);
        f0Var.f14302o = false;
        f0Var.f14303p = new k(this, f0Var, q7Var);
        f0Var.L(pVar.N().getPath(), pVar);
        f0Var.f14291d.q(this.f52253i.f11271q.f41896d, new l(this, q7Var));
        q7Var.f43347f = true;
        q7Var.f43345d = f0Var;
        viewGroup.addView(inflate);
        return inflate;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
