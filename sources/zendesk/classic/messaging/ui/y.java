package zendesk.classic.messaging.ui;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
/* compiled from: RecyclerViewScroller.java */
/* loaded from: classes5.dex */
class y {

    /* renamed from: a  reason: collision with root package name */
    private final RecyclerView f56591a;

    /* renamed from: b  reason: collision with root package name */
    private final LinearLayoutManager f56592b;

    /* renamed from: c  reason: collision with root package name */
    private final RecyclerView.Adapter<RecyclerView.e0> f56593c;

    /* renamed from: d  reason: collision with root package name */
    private int f56594d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f56595e = 0;

    /* compiled from: RecyclerViewScroller.java */
    /* loaded from: classes5.dex */
    class a extends RecyclerView.t {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LinearLayoutManager f56596a;

        a(LinearLayoutManager linearLayoutManager) {
            this.f56596a = linearLayoutManager;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i10, int i11) {
            super.b(recyclerView, i10, i11);
            y yVar = y.this;
            yVar.f56595e = yVar.f56594d;
            y.this.f56594d = this.f56596a.j2();
        }
    }

    /* compiled from: RecyclerViewScroller.java */
    /* loaded from: classes5.dex */
    class b implements View.OnLayoutChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RecyclerView.Adapter f56598a;

        b(RecyclerView.Adapter adapter) {
            this.f56598a = adapter;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            if (i13 < i17 && this.f56598a.getItemCount() - 1 == y.this.f56595e) {
                y.this.i(1);
            }
        }
    }

    /* compiled from: RecyclerViewScroller.java */
    /* loaded from: classes5.dex */
    class c extends RecyclerView.i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RecyclerView f56600a;

        c(RecyclerView recyclerView) {
            this.f56600a = recyclerView;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void d(int i10, int i11) {
            if (!this.f56600a.canScrollVertically(1)) {
                y.this.i(3);
            }
        }
    }

    /* compiled from: RecyclerViewScroller.java */
    /* loaded from: classes5.dex */
    class d implements View.OnLayoutChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InputBox f56602a;

        /* compiled from: RecyclerViewScroller.java */
        /* loaded from: classes5.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f56604a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ int f56605b;

            a(int i10, int i11) {
                this.f56604a = i10;
                this.f56605b = i11;
            }

            @Override // java.lang.Runnable
            public void run() {
                int paddingLeft = y.this.f56591a.getPaddingLeft();
                int paddingRight = y.this.f56591a.getPaddingRight();
                int paddingTop = y.this.f56591a.getPaddingTop();
                int height = d.this.f56602a.getHeight();
                if (height != y.this.f56591a.getPaddingBottom()) {
                    y.this.f56591a.setPadding(paddingLeft, paddingTop, paddingRight, height);
                    y.this.f56591a.scrollBy(0, this.f56604a - this.f56605b);
                }
            }
        }

        d(InputBox inputBox) {
            this.f56602a = inputBox;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            y.this.f56591a.post(new a(i15, i11));
        }
    }

    /* compiled from: RecyclerViewScroller.java */
    /* loaded from: classes5.dex */
    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            y.this.i(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecyclerViewScroller.java */
    /* loaded from: classes5.dex */
    public class f extends androidx.recyclerview.widget.p {
        f(Context context) {
            super(context);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.recyclerview.widget.p
        public int calculateTimeForScrolling(int i10) {
            return 50;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecyclerViewScroller.java */
    /* loaded from: classes5.dex */
    public class g implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f56609a;

        g(int i10) {
            this.f56609a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            y.this.j(this.f56609a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public y(RecyclerView recyclerView, LinearLayoutManager linearLayoutManager, RecyclerView.Adapter<RecyclerView.e0> adapter) {
        this.f56591a = recyclerView;
        this.f56592b = linearLayoutManager;
        this.f56593c = adapter;
        recyclerView.l(new a(linearLayoutManager));
        recyclerView.addOnLayoutChangeListener(new b(adapter));
        adapter.registerAdapterDataObserver(new c(recyclerView));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(int i10) {
        this.f56591a.post(new g(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i10) {
        int i11;
        int itemCount = this.f56593c.getItemCount() - 1;
        if (itemCount >= 0) {
            if (i10 == 1) {
                RecyclerView.e0 c02 = this.f56591a.c0(itemCount);
                if (c02 != null) {
                    i11 = c02.itemView.getHeight();
                } else {
                    i11 = 0;
                }
                this.f56592b.K2(itemCount, (this.f56591a.getPaddingBottom() + i11) * (-1));
            } else if (i10 == 3) {
                f fVar = new f(this.f56591a.getContext());
                fVar.setTargetPosition(itemCount);
                this.f56592b.S1(fVar);
            } else if (i10 == 2) {
                androidx.recyclerview.widget.p pVar = new androidx.recyclerview.widget.p(this.f56591a.getContext());
                pVar.setTargetPosition(itemCount);
                this.f56592b.S1(pVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(InputBox inputBox) {
        inputBox.addOnLayoutChangeListener(new d(inputBox));
        inputBox.i(new e());
    }
}
