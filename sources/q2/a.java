package q2;

import android.graphics.PorterDuff;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.commons.R$layout;
import java.util.ArrayList;
import java.util.List;
/* compiled from: MaterialSimpleListAdapter.java */
/* loaded from: classes.dex */
public class a extends RecyclerView.Adapter<b> implements p2.a {

    /* renamed from: d  reason: collision with root package name */
    private MaterialDialog f50889d;

    /* renamed from: e  reason: collision with root package name */
    private List<q2.b> f50890e = new ArrayList(4);

    /* compiled from: MaterialSimpleListAdapter.java */
    /* renamed from: q2.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0673a {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MaterialSimpleListAdapter.java */
    /* loaded from: classes.dex */
    public static class b extends RecyclerView.e0 implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        final ImageView f50891b;

        /* renamed from: c  reason: collision with root package name */
        final TextView f50892c;

        /* renamed from: d  reason: collision with root package name */
        final a f50893d;

        b(View view, a aVar) {
            super(view);
            this.f50891b = (ImageView) view.findViewById(16908294);
            this.f50892c = (TextView) view.findViewById(16908310);
            this.f50893d = aVar;
            view.setOnClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.j(this.f50893d);
        }
    }

    public a(InterfaceC0673a interfaceC0673a) {
    }

    static /* synthetic */ InterfaceC0673a j(a aVar) {
        aVar.getClass();
        return null;
    }

    @Override // p2.a
    public void g(MaterialDialog materialDialog) {
        this.f50889d = materialDialog;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f50890e.size();
    }

    public void k(q2.b bVar) {
        this.f50890e.add(bVar);
        notifyItemInserted(this.f50890e.size() - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: l */
    public void onBindViewHolder(b bVar, int i10) {
        if (this.f50889d != null) {
            q2.b bVar2 = this.f50890e.get(i10);
            if (bVar2.c() != null) {
                bVar.f50891b.setImageDrawable(bVar2.c());
                bVar.f50891b.setPadding(bVar2.d(), bVar2.d(), bVar2.d(), bVar2.d());
                bVar.f50891b.getBackground().setColorFilter(bVar2.a(), PorterDuff.Mode.SRC_ATOP);
            } else {
                bVar.f50891b.setVisibility(8);
            }
            bVar.f50892c.setTextColor(this.f50889d.f().r());
            bVar.f50892c.setText(bVar2.b());
            MaterialDialog materialDialog = this.f50889d;
            materialDialog.D(bVar.f50892c, materialDialog.f().s());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: m */
    public b onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.md_simplelist_item, viewGroup, false), this);
    }
}
