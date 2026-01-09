package zg;

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.mikepenz.fastadapter.R$id;
import java.util.List;
import sg.l;
import xg.m;
/* compiled from: EventHookUtil.java */
/* loaded from: classes2.dex */
public class g {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EventHookUtil.java */
    /* loaded from: classes2.dex */
    public static class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RecyclerView.e0 f56751a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ xg.c f56752b;

        a(RecyclerView.e0 e0Var, xg.c cVar) {
            this.f56751a = e0Var;
            this.f56752b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            sg.b bVar;
            int F;
            l G;
            Object tag = this.f56751a.itemView.getTag(R$id.fastadapter_item_adapter);
            if ((tag instanceof sg.b) && (F = (bVar = (sg.b) tag).F(this.f56751a)) != -1 && (G = bVar.G(F)) != null) {
                ((xg.a) this.f56752b).c(view, F, bVar, G);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EventHookUtil.java */
    /* loaded from: classes2.dex */
    public static class b implements View.OnLongClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RecyclerView.e0 f56753a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ xg.c f56754b;

        b(RecyclerView.e0 e0Var, xg.c cVar) {
            this.f56753a = e0Var;
            this.f56754b = cVar;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            sg.b bVar;
            int F;
            l G;
            Object tag = this.f56753a.itemView.getTag(R$id.fastadapter_item_adapter);
            if ((tag instanceof sg.b) && (F = (bVar = (sg.b) tag).F(this.f56753a)) != -1 && (G = bVar.G(F)) != null) {
                return ((xg.e) this.f56754b).c(view, F, bVar, G);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EventHookUtil.java */
    /* loaded from: classes2.dex */
    public static class c implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RecyclerView.e0 f56755a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ xg.c f56756b;

        c(RecyclerView.e0 e0Var, xg.c cVar) {
            this.f56755a = e0Var;
            this.f56756b = cVar;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            sg.b bVar;
            int F;
            l G;
            Object tag = this.f56755a.itemView.getTag(R$id.fastadapter_item_adapter);
            if ((tag instanceof sg.b) && (F = (bVar = (sg.b) tag).F(this.f56755a)) != -1 && (G = bVar.G(F)) != null) {
                return ((m) this.f56756b).c(view, motionEvent, F, bVar, G);
            }
            return false;
        }
    }

    public static <Item extends l> void a(xg.c<Item> cVar, RecyclerView.e0 e0Var, View view) {
        if (cVar instanceof xg.a) {
            view.setOnClickListener(new a(e0Var, cVar));
        } else if (cVar instanceof xg.e) {
            view.setOnLongClickListener(new b(e0Var, cVar));
        } else if (cVar instanceof m) {
            view.setOnTouchListener(new c(e0Var, cVar));
        } else if (cVar instanceof xg.b) {
            ((xg.b) cVar).c(view, e0Var);
        }
    }

    public static <Item extends l> void b(RecyclerView.e0 e0Var, List<xg.c<Item>> list) {
        if (list == null) {
            return;
        }
        for (xg.c<Item> cVar : list) {
            View a10 = cVar.a(e0Var);
            if (a10 != null) {
                a(cVar, e0Var, a10);
            }
            List<? extends View> b10 = cVar.b(e0Var);
            if (b10 != null) {
                for (View view : b10) {
                    a(cVar, e0Var, view);
                }
            }
        }
    }
}
