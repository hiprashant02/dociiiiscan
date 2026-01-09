package zendesk.classic.messaging.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.atomic.AtomicReference;
import zendesk.classic.messaging.ConnectionState;
import zendesk.classic.messaging.R$id;
import zendesk.classic.messaging.R$string;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class LostConnectionBanner {

    /* renamed from: a  reason: collision with root package name */
    private final z1.q f56381a;

    /* renamed from: b  reason: collision with root package name */
    private final AnimatorSet f56382b;

    /* renamed from: c  reason: collision with root package name */
    private final ViewGroup f56383c;

    /* renamed from: d  reason: collision with root package name */
    private final View f56384d;

    /* renamed from: e  reason: collision with root package name */
    private final TextView f56385e;

    /* renamed from: f  reason: collision with root package name */
    private final Button f56386f;

    /* renamed from: h  reason: collision with root package name */
    private View.OnClickListener f56388h;

    /* renamed from: i  reason: collision with root package name */
    private State f56389i = State.EXITED;

    /* renamed from: g  reason: collision with root package name */
    private final AtomicReference<ConnectionState> f56387g = new AtomicReference<>(ConnectionState.DISCONNECTED);

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public enum State {
        ENTERING,
        ENTERED,
        EXITING,
        EXITED
    }

    /* loaded from: classes5.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LostConnectionBanner.this.f56388h != null) {
                LostConnectionBanner.this.f56388h.onClick(view);
            }
        }
    }

    /* loaded from: classes5.dex */
    class b extends z1.n {

        /* renamed from: a  reason: collision with root package name */
        final int f56391a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ RecyclerView f56392b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f56393c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ InputBox f56394d;

        b(RecyclerView recyclerView, View view, InputBox inputBox) {
            this.f56392b = recyclerView;
            this.f56393c = view;
            this.f56394d = inputBox;
            this.f56391a = recyclerView.getPaddingTop();
        }

        @Override // z1.n, z1.m.f
        public void a(z1.m mVar) {
            LostConnectionBanner.this.f56389i = State.ENTERING;
        }

        @Override // z1.m.f
        public void b(z1.m mVar) {
            RecyclerView recyclerView = this.f56392b;
            recyclerView.setPadding(recyclerView.getPaddingLeft(), this.f56392b.getPaddingTop() + this.f56393c.getHeight(), this.f56392b.getPaddingRight(), Math.max(this.f56394d.getHeight(), (this.f56392b.getHeight() - this.f56392b.computeVerticalScrollRange()) - this.f56391a));
            LostConnectionBanner.this.f56389i = State.ENTERED;
        }
    }

    /* loaded from: classes5.dex */
    class c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final int f56396a;

        /* renamed from: b  reason: collision with root package name */
        private final int f56397b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ViewGroup.MarginLayoutParams f56398c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ RecyclerView f56399d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ View f56400e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ InputBox f56401f;

        c(ViewGroup.MarginLayoutParams marginLayoutParams, RecyclerView recyclerView, View view, InputBox inputBox) {
            this.f56398c = marginLayoutParams;
            this.f56399d = recyclerView;
            this.f56400e = view;
            this.f56401f = inputBox;
            this.f56396a = marginLayoutParams.topMargin;
            this.f56397b = recyclerView.getPaddingBottom();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ViewGroup.MarginLayoutParams marginLayoutParams = this.f56398c;
            marginLayoutParams.topMargin = this.f56396a;
            this.f56400e.setLayoutParams(marginLayoutParams);
            this.f56400e.setVisibility(8);
            RecyclerView recyclerView = this.f56399d;
            recyclerView.setPadding(recyclerView.getPaddingLeft(), this.f56399d.getPaddingTop(), this.f56399d.getPaddingRight(), this.f56397b + this.f56401f.getHeight());
            LostConnectionBanner.this.f56389i = State.EXITED;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            LostConnectionBanner.this.f56389i = State.EXITING;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class d extends z1.n {
        d() {
        }

        @Override // z1.m.f
        public void b(z1.m mVar) {
            LostConnectionBanner.this.e();
            LostConnectionBanner.this.f56381a.S(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f56404a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f56405b;

        static {
            int[] iArr = new int[State.values().length];
            f56405b = iArr;
            try {
                iArr[State.ENTERING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56405b[State.ENTERED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f56405b[State.EXITED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f56405b[State.EXITING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ConnectionState.values().length];
            f56404a = iArr2;
            try {
                iArr2[ConnectionState.RECONNECTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f56404a[ConnectionState.UNREACHABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f56404a[ConnectionState.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f56404a[ConnectionState.CONNECTING.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f56404a[ConnectionState.CONNECTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f56404a[ConnectionState.DISCONNECTED.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    private LostConnectionBanner(ViewGroup viewGroup, RecyclerView recyclerView, InputBox inputBox, View view) {
        this.f56383c = viewGroup;
        this.f56384d = view;
        this.f56385e = (TextView) view.findViewById(R$id.zui_lost_connection_label);
        int i10 = R$id.zui_lost_connection_button;
        this.f56386f = (Button) view.findViewById(i10);
        view.findViewById(i10).setOnClickListener(new a());
        z1.q a02 = new z1.q().q0(0).i0(new z1.l(48)).a0(new DecelerateInterpolator());
        long j10 = MessagingView.C;
        this.f56381a = a02.Y(j10).a(new b(recyclerView, view, inputBox));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        AnimatorSet animatorSet = new AnimatorSet();
        this.f56382b = animatorSet;
        int i11 = marginLayoutParams.topMargin;
        animatorSet.playTogether(f0.b(recyclerView, recyclerView.getPaddingTop(), recyclerView.getPaddingTop() - view.getHeight(), j10), f0.a(view, i11, i11 - view.getHeight(), j10));
        animatorSet.setInterpolator(new AccelerateInterpolator());
        animatorSet.addListener(new c(marginLayoutParams, recyclerView, view, inputBox));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static LostConnectionBanner d(ViewGroup viewGroup, RecyclerView recyclerView, InputBox inputBox) {
        return new LostConnectionBanner(viewGroup, recyclerView, inputBox, viewGroup.findViewById(R$id.zui_lost_connection_view));
    }

    void e() {
        int i10 = e.f56405b[this.f56389i.ordinal()];
        if (i10 != 1) {
            if (i10 != 3 && i10 != 4) {
                this.f56382b.start();
                return;
            }
            return;
        }
        this.f56381a.a(new d());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(View.OnClickListener onClickListener) {
        this.f56388h = onClickListener;
    }

    void g() {
        int i10 = e.f56405b[this.f56389i.ordinal()];
        if (i10 != 1 && i10 != 2) {
            z1.o.a(this.f56383c, this.f56381a);
            this.f56384d.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(ConnectionState connectionState) {
        if (this.f56387g.getAndSet(connectionState) == connectionState) {
            return;
        }
        switch (e.f56404a[connectionState.ordinal()]) {
            case 1:
                this.f56385e.setText(R$string.zui_label_reconnecting);
                this.f56386f.setVisibility(8);
                g();
                return;
            case 2:
                this.f56385e.setText(R$string.zui_label_reconnecting_failed);
                this.f56386f.setVisibility(8);
                g();
                return;
            case 3:
                this.f56385e.setText(R$string.zui_label_reconnecting_failed);
                this.f56386f.setVisibility(0);
                g();
                return;
            case 4:
            case 5:
            case 6:
                e();
                return;
            default:
                return;
        }
    }
}
