package zendesk.classic.messaging.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.squareup.picasso.Picasso;
import java.util.concurrent.TimeUnit;
import zendesk.classic.messaging.R$id;
import zendesk.classic.messaging.R$layout;
import zendesk.commonui.AlmostRealProgressBar;
/* loaded from: classes5.dex */
public class MessagingView extends CoordinatorLayout {
    public static final long C = TimeUnit.MILLISECONDS.toMillis(300);
    private final f A;
    private final LostConnectionBanner B;

    /* renamed from: z  reason: collision with root package name */
    private final AlmostRealProgressBar f56414z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ hp.i f56415a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ zendesk.classic.messaging.e f56416b;

        a(hp.i iVar, zendesk.classic.messaging.e eVar) {
            this.f56415a = iVar;
            this.f56416b = eVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f56415a.a(this.f56416b.h());
        }
    }

    public MessagingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void Y(w wVar, q qVar, Picasso picasso, hp.i iVar, zendesk.classic.messaging.e eVar) {
        if (wVar == null) {
            return;
        }
        this.A.l(qVar.i(wVar.f56573a, wVar.f56576d, picasso, wVar.f56579g));
        if (wVar.f56574b) {
            this.f56414z.n(AlmostRealProgressBar.f56657g);
        } else {
            this.f56414z.p(300L);
        }
        this.B.h(wVar.f56577e);
        this.B.f(new a(iVar, eVar));
    }

    public MessagingView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(R$layout.zui_view_messaging, (ViewGroup) this, true);
        this.f56414z = (AlmostRealProgressBar) findViewById(R$id.zui_progressBar);
        f fVar = new f();
        this.A = fVar;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.zui_recycler_view);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(fVar);
        recyclerView.getRecycledViewPool().m(R$layout.zui_cell_response_options_stacked, 0);
        androidx.recyclerview.widget.g gVar = new androidx.recyclerview.widget.g();
        long j10 = C;
        gVar.setAddDuration(j10);
        gVar.setChangeDuration(j10);
        gVar.setRemoveDuration(j10);
        gVar.setMoveDuration(j10);
        gVar.setSupportsChangeAnimations(false);
        recyclerView.setItemAnimator(gVar);
        InputBox inputBox = (InputBox) findViewById(R$id.zui_input_box);
        this.B = LostConnectionBanner.d(this, recyclerView, inputBox);
        new y(recyclerView, linearLayoutManager, fVar).h(inputBox);
    }
}
