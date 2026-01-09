package zendesk.classic.messaging.ui;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.g1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
import zendesk.classic.messaging.MessagingItem;
import zendesk.classic.messaging.R$dimen;
import zendesk.classic.messaging.R$id;
import zendesk.classic.messaging.R$layout;
/* loaded from: classes5.dex */
public class ResponseOptionsView extends FrameLayout implements c0<b0> {

    /* renamed from: a  reason: collision with root package name */
    private a0 f56418a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class a implements z {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b0 f56419a;

        a(b0 b0Var) {
            this.f56419a = b0Var;
        }

        @Override // zendesk.classic.messaging.ui.z
        public void a(MessagingItem.g gVar) {
            ResponseOptionsView.this.f56418a.l(Collections.singletonList(gVar));
            this.f56419a.a().a(gVar);
        }
    }

    /* loaded from: classes5.dex */
    private static class b extends RecyclerView.n {

        /* renamed from: a  reason: collision with root package name */
        private int f56421a;

        b(Context context, int i10) {
            this.f56421a = context.getResources().getDimensionPixelSize(i10);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            boolean z10;
            super.getItemOffsets(rect, view, recyclerView, a0Var);
            int i02 = recyclerView.i0(view);
            if (i02 == -1) {
                return;
            }
            boolean z11 = true;
            if (i02 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (g1.B(recyclerView) != 0) {
                z11 = false;
            }
            if (z11) {
                if (!z10) {
                    rect.set(0, 0, this.f56421a, 0);
                }
            } else if (!z10) {
                rect.set(this.f56421a, 0, 0, 0);
            }
        }
    }

    public ResponseOptionsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
    }

    private void b() {
        View.inflate(getContext(), R$layout.zui_view_response_options_content, this);
    }

    @Override // zendesk.classic.messaging.ui.c0
    /* renamed from: c */
    public void update(b0 b0Var) {
        b0Var.c().a(this);
        this.f56418a.q(new a(b0Var));
        this.f56418a.l(b0Var.b());
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.zui_response_options_recycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, true));
        a0 a0Var = new a0();
        this.f56418a = a0Var;
        recyclerView.setAdapter(a0Var);
        recyclerView.h(new b(getContext(), R$dimen.zui_cell_response_options_horizontal_spacing));
    }
}
