package zendesk.support.request;

import android.content.Context;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import androidx.appcompat.app.d;
import androidx.core.view.animation.a;
import androidx.core.view.g1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import androidx.recyclerview.widget.p;
import androidx.recyclerview.widget.s;
import com.squareup.picasso.Picasso;
import com.zendesk.sdk.R$dimen;
import com.zendesk.sdk.R$id;
import com.zendesk.sdk.R$layout;
import zendesk.belvedere.b;
import zendesk.belvedere.e;
import zendesk.support.request.CellType;
import zendesk.support.request.ComponentRequestAdapter;
import zendesk.support.request.ViewMessageComposer;
import zendesk.support.suas.CombinedSubscription;
import zendesk.support.suas.Store;
import zendesk.support.suas.Subscription;
/* loaded from: classes5.dex */
public class RequestViewConversationsEnabled extends FrameLayout implements RequestView {
    private d activity;

    /* renamed from: af  reason: collision with root package name */
    ActionFactory f56723af;
    CellFactory cellFactory;
    private ImagePickerDragAnimation imagePickerDragAnimation;
    private e imageStream;
    private ComponentMessageComposer messageComposerComponent;
    private ViewMessageComposer messageComposerView;
    Picasso picasso;
    private RecyclerView recyclerView;
    Store store;
    private Subscription subscription;
    private View toolbar;
    private View toolbarContainer;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class ImagePickerDragAnimation implements e.c {
        private final Interpolator cubicBezierInterpolator = a.a(0.19f, 0.0f, 0.2f, 1.0f);
        private final View messageComposer;
        private final View recycler;
        private final View toolbar;
        private final View toolbarContainer;

        ImagePickerDragAnimation(View view, View view2, View view3, View view4) {
            this.toolbarContainer = view;
            this.messageComposer = view2;
            this.recycler = view3;
            this.toolbar = view4;
        }

        private void animateBackground(int i10, float f10) {
            float interpolation = (int) (this.cubicBezierInterpolator.getInterpolation(f10 * 0.3f) * (-1.0f) * i10);
            this.messageComposer.setTranslationY(interpolation);
            this.recycler.setTranslationY(interpolation);
        }

        private void animateToolbar(int i10, float f10) {
            float f11 = i10;
            float f12 = f10 * f11;
            int C = g1.C(this.toolbar);
            if (i10 > 0) {
                float f13 = f11 - f12;
                float f14 = C;
                if (f13 < f14) {
                    this.toolbarContainer.setTranslationY(f13 - f14);
                    return;
                }
            }
            this.toolbarContainer.setTranslationY(0.0f);
        }

        @Override // zendesk.belvedere.e.c
        public void onScroll(int i10, int i11, float f10) {
            animateToolbar(i11, f10);
            animateBackground(i11, f10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class RecyclerListener implements ViewMessageComposer.OnHeightChangeListener, View.OnFocusChangeListener, View.OnLayoutChangeListener, s {
        private static final int FIXED_SCROLL_TIME = 50;
        private static final int SCROLL_INSTANT = 1;
        private static final int SCROLL_SMOOTH_FIXED_TIME = 3;
        private static final int SCROLL_SMOOTH_FIXED_VELOCITY = 2;
        private final LinearLayoutManager linearLayoutManager;
        private final int recyclerDefaultBottomPadding;
        private final RecyclerView recyclerView;

        /* renamed from: zendesk.support.request.RequestViewConversationsEnabled$RecyclerListener$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ int val$currentHeight;

            AnonymousClass1(int i10) {
                this.val$currentHeight = i10;
            }

            @Override // java.lang.Runnable
            public void run() {
                int paddingLeft = RecyclerListener.this.recyclerView.getPaddingLeft();
                int paddingRight = RecyclerListener.this.recyclerView.getPaddingRight();
                int paddingTop = RecyclerListener.this.recyclerView.getPaddingTop();
                int i10 = RecyclerListener.this.recyclerDefaultBottomPadding;
                int i11 = this.val$currentHeight;
                if (i11 > 0) {
                    i10 += i11;
                }
                if (i10 != RecyclerListener.this.recyclerView.getPaddingBottom()) {
                    RecyclerListener.this.recyclerView.setPadding(paddingLeft, paddingTop, paddingRight, i10);
                    RecyclerListener.this.scrollToBottom(1);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.request.RequestViewConversationsEnabled$RecyclerListener$2  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass2 extends p {
            AnonymousClass2(Context context) {
                super(context);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.recyclerview.widget.p
            public int calculateTimeForScrolling(int i10) {
                return 50;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.request.RequestViewConversationsEnabled$RecyclerListener$3  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass3 implements Runnable {
            final /* synthetic */ int val$scrollMode;

            AnonymousClass3(int i10) {
                this.val$scrollMode = i10;
            }

            @Override // java.lang.Runnable
            public void run() {
                RecyclerListener.this.scrollToBottom(this.val$scrollMode);
            }
        }

        RecyclerListener(RecyclerView recyclerView, LinearLayoutManager linearLayoutManager) {
            this.recyclerView = recyclerView;
            this.linearLayoutManager = linearLayoutManager;
            this.recyclerDefaultBottomPadding = recyclerView.getResources().getDimensionPixelOffset(R$dimen.zs_request_recycler_padding_bottom);
        }

        private void postScrollToBottom(int i10) {
            this.recyclerView.post(new AnonymousClass3(i10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void scrollToBottom(int i10) {
            int i11;
            View view;
            int itemCount = this.recyclerView.getAdapter().getItemCount() - 1;
            if (itemCount >= 0) {
                if (i10 == 1) {
                    RecyclerView.e0 c02 = this.recyclerView.c0(itemCount);
                    if (c02 != null && (view = c02.itemView) != null) {
                        i11 = view.getHeight();
                    } else {
                        i11 = 0;
                    }
                    this.linearLayoutManager.K2(itemCount, (this.recyclerView.getPaddingBottom() + i11) * (-1));
                } else if (i10 == 3) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.recyclerView.getContext());
                    anonymousClass2.setTargetPosition(itemCount);
                    this.recyclerView.getLayoutManager().S1(anonymousClass2);
                } else if (i10 == 2) {
                    p pVar = new p(this.recyclerView.getContext());
                    pVar.setTargetPosition(itemCount);
                    this.recyclerView.getLayoutManager().S1(pVar);
                }
            }
        }

        @Override // androidx.recyclerview.widget.s
        public void onChanged(int i10, int i11, Object obj) {
            this.recyclerView.getAdapter().notifyItemRangeChanged(i10, i11, obj);
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            if (z10) {
                postScrollToBottom(2);
            }
        }

        @Override // zendesk.support.request.ViewMessageComposer.OnHeightChangeListener
        public void onHeightChange(int i10) {
            this.recyclerView.post(new AnonymousClass1(i10));
        }

        @Override // androidx.recyclerview.widget.s
        public void onInserted(int i10, int i11) {
            this.recyclerView.getAdapter().notifyItemRangeChanged(i10, i11);
            postScrollToBottom(3);
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            if (i13 < i17) {
                postScrollToBottom(1);
            }
        }

        @Override // androidx.recyclerview.widget.s
        public void onMoved(int i10, int i11) {
            this.recyclerView.getAdapter().notifyItemMoved(i10, i11);
        }

        @Override // androidx.recyclerview.widget.s
        public void onRemoved(int i10, int i11) {
            this.recyclerView.getAdapter().notifyItemRangeRemoved(i10, i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class RequestItemAnimator extends g {
        private final ComponentRequestAdapter component;

        RequestItemAnimator(ComponentRequestAdapter componentRequestAdapter) {
            this.component = componentRequestAdapter;
            setSupportsChangeAnimations(false);
        }

        @Override // androidx.recyclerview.widget.y, androidx.recyclerview.widget.RecyclerView.l
        public boolean canReuseUpdatedViewHolder(RecyclerView.e0 e0Var) {
            if (this.component.getMessageForPos(e0Var.getAdapterPosition()) instanceof CellType.Attachment) {
                return true;
            }
            return super.canReuseUpdatedViewHolder(e0Var);
        }
    }

    public RequestViewConversationsEnabled(Context context) {
        super(context);
        viewInit(context);
    }

    private Subscription bindComponents(Store store) {
        return CombinedSubscription.from(bindMessageComposer(store), bindRecycler(store), bindDialogComponent(store));
    }

    private Subscription bindDialogComponent(Store store) {
        return store.addListener(StateUi.class, new ComponentDialog(this.activity, this.f56723af, store));
    }

    private Subscription bindMessageComposer(Store store) {
        ComponentMessageComposer componentMessageComposer = new ComponentMessageComposer(this.activity, this.imageStream, this.messageComposerView, store, this.f56723af);
        this.messageComposerComponent = componentMessageComposer;
        return store.addListener(componentMessageComposer.getSelector(), this.messageComposerComponent);
    }

    private Subscription bindRecycler(Store store) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.activity);
        RecyclerListener recyclerListener = new RecyclerListener(this.recyclerView, linearLayoutManager);
        ComponentRequestAdapter componentRequestAdapter = new ComponentRequestAdapter(recyclerListener, this.cellFactory, this.recyclerView);
        CellMarginDecorator cellMarginDecorator = new CellMarginDecorator(componentRequestAdapter, this.activity);
        RequestItemAnimator requestItemAnimator = new RequestItemAnimator(componentRequestAdapter);
        ComponentRequestAdapter.RequestAdapter requestAdapter = new ComponentRequestAdapter.RequestAdapter(componentRequestAdapter);
        this.recyclerView.setItemAnimator(requestItemAnimator);
        this.recyclerView.setLayoutManager(linearLayoutManager);
        this.recyclerView.h(cellMarginDecorator);
        this.recyclerView.setAdapter(requestAdapter);
        this.recyclerView.setNestedScrollingEnabled(false);
        this.messageComposerView.setOnHeightChangeListener(recyclerListener);
        this.messageComposerView.addOnFocusChangeListener(recyclerListener);
        this.recyclerView.addOnLayoutChangeListener(recyclerListener);
        return store.addListener(componentRequestAdapter.getSelector(), componentRequestAdapter);
    }

    private void bindViews() {
        this.imageStream = b.b(this.activity);
        this.recyclerView = (RecyclerView) findViewById(R$id.activity_request_recycler_view);
        this.messageComposerView = (ViewMessageComposer) findViewById(R$id.activity_request_message_composer);
        this.toolbarContainer = this.activity.findViewById(R$id.activity_request_appbar);
        this.toolbar = this.activity.findViewById(R$id.activity_request_toolbar);
        this.messageComposerView.init(this.imageStream);
        installDragAnimation();
    }

    private void installDragAnimation() {
        ImagePickerDragAnimation imagePickerDragAnimation = new ImagePickerDragAnimation(this.toolbarContainer, this.messageComposerView, this.recyclerView, this.toolbar);
        this.imagePickerDragAnimation = imagePickerDragAnimation;
        this.imageStream.s(imagePickerDragAnimation);
    }

    private void viewInit(Context context) {
        View.inflate(context, R$layout.zs_view_request_conversations_enabled, this);
        this.activity = (d) context;
    }

    @Override // zendesk.support.request.RequestView
    public boolean hasUnsavedInput() {
        ComponentMessageComposer componentMessageComposer = this.messageComposerComponent;
        if (componentMessageComposer != null && componentMessageComposer.hasUnsavedInput()) {
            return true;
        }
        return false;
    }

    @Override // zendesk.support.request.RequestView
    public boolean inflateMenu(MenuInflater menuInflater, Menu menu) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void init(RequestComponent requestComponent, boolean z10) {
        requestComponent.inject(this);
        bindViews();
        Subscription bindComponents = bindComponents(this.store);
        this.subscription = bindComponents;
        bindComponents.informWithCurrentState();
        if (z10) {
            this.store.dispatch(this.f56723af.loadCommentsFromCacheAsync());
            this.store.dispatch(this.f56723af.loadRequestAsync());
            this.store.dispatch(this.f56723af.initialLoadCommentsAsync());
            this.messageComposerView.requestFocusForInput();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Subscription subscription = this.subscription;
        if (subscription != null) {
            subscription.removeListener();
        }
    }

    @Override // zendesk.support.request.RequestView
    public boolean onOptionsItemClicked(MenuItem menuItem) {
        return false;
    }

    public RequestViewConversationsEnabled(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        viewInit(context);
    }

    public RequestViewConversationsEnabled(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        viewInit(context);
    }
}
