package zendesk.classic.messaging.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import java.util.List;
import zendesk.classic.messaging.MessagingItem;
import zendesk.classic.messaging.R$id;
import zendesk.classic.messaging.R$layout;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ResponseOptionsAdapter.java */
/* loaded from: classes5.dex */
public class a0 extends androidx.recyclerview.widget.r<MessagingItem.g, RecyclerView.e0> {

    /* renamed from: f  reason: collision with root package name */
    private z f56446f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f56447g;

    /* renamed from: h  reason: collision with root package name */
    private MessagingItem.g f56448h;

    /* compiled from: ResponseOptionsAdapter.java */
    /* loaded from: classes5.dex */
    class a extends RecyclerView.e0 {
        a(View view) {
            super(view);
        }
    }

    /* compiled from: ResponseOptionsAdapter.java */
    /* loaded from: classes5.dex */
    class b implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RecyclerView.e0 f56450a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MessagingItem.g f56451b;

        /* compiled from: ResponseOptionsAdapter.java */
        /* loaded from: classes5.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a0.this.f56446f.a(b.this.f56451b);
            }
        }

        b(RecyclerView.e0 e0Var, MessagingItem.g gVar) {
            this.f56450a = e0Var;
            this.f56451b = gVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (a0.this.f56447g) {
                if (a0.this.f56446f != null) {
                    this.f56450a.itemView.post(new a());
                }
                a0.this.f56447g = false;
            }
        }
    }

    /* compiled from: ResponseOptionsAdapter.java */
    /* loaded from: classes5.dex */
    private static class c extends h.f<MessagingItem.g> {
        private c() {
        }

        @Override // androidx.recyclerview.widget.h.f
        /* renamed from: d */
        public boolean a(MessagingItem.g gVar, MessagingItem.g gVar2) {
            return gVar.equals(gVar2);
        }

        @Override // androidx.recyclerview.widget.h.f
        /* renamed from: e */
        public boolean b(MessagingItem.g gVar, MessagingItem.g gVar2) {
            return gVar.equals(gVar2);
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a0() {
        super(new c(null));
        this.f56447g = true;
        this.f56448h = null;
    }

    private void p(MessagingItem.g gVar) {
        for (int i10 = 0; i10 < getItemCount(); i10++) {
            if (j(i10).equals(gVar)) {
                notifyItemChanged(i10);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        if (j(i10) == this.f56448h) {
            return R$layout.zui_response_options_selected_option;
        }
        return R$layout.zui_response_options_option;
    }

    @Override // androidx.recyclerview.widget.r
    public void l(List<MessagingItem.g> list) {
        super.l(list);
        this.f56447g = true;
        this.f56448h = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.e0 e0Var, int i10) {
        MessagingItem.g j10 = j(i10);
        ((TextView) e0Var.itemView.findViewById(R$id.zui_response_option_text)).setText(j10.a());
        e0Var.itemView.setOnClickListener(new b(e0Var, j10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.e0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(i10, viewGroup, false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(z zVar) {
        this.f56446f = zVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(MessagingItem.g gVar) {
        this.f56448h = gVar;
        p(gVar);
    }
}
