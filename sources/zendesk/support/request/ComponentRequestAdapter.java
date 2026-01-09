package zendesk.support.request;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import androidx.recyclerview.widget.s;
import bj.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import zendesk.support.request.CellType;
import zendesk.support.suas.Listener;
import zendesk.support.suas.State;
import zendesk.support.suas.StateSelector;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class ComponentRequestAdapter implements Listener<List<CellType.Base>> {
    private static final long UPDATE_TIME_WINDOW = 200;
    private final s listUpdateCallback;
    private final RecyclerView recyclerView;
    private final RequestAdapterSelector requestAdapterSelector;
    private final List<CellType.Base> requestMessageList;
    private Runnable updateRunnable;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.request.ComponentRequestAdapter$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ List val$cells;

        AnonymousClass1(List list) {
            this.val$cells = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentRequestAdapter.this.updateDataSet(a.c(ComponentRequestAdapter.this.requestMessageList), a.c(this.val$cells));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static class DiffCalculator extends h.b {
        private final List<CellType.Base> newList;
        private final List<CellType.Base> oldList;

        /* synthetic */ DiffCalculator(List list, List list2, AnonymousClass1 anonymousClass1) {
            this(list, list2);
        }

        @Override // androidx.recyclerview.widget.h.b
        public boolean areContentsTheSame(int i10, int i11) {
            return this.oldList.get(i10).areContentsTheSame(this.newList.get(i11));
        }

        @Override // androidx.recyclerview.widget.h.b
        public boolean areItemsTheSame(int i10, int i11) {
            if (this.oldList.get(i10).getUniqueId() == this.newList.get(i11).getUniqueId()) {
                return true;
            }
            return false;
        }

        @Override // androidx.recyclerview.widget.h.b
        public int getNewListSize() {
            return this.newList.size();
        }

        @Override // androidx.recyclerview.widget.h.b
        public int getOldListSize() {
            return this.oldList.size();
        }

        private DiffCalculator(List<CellType.Base> list, List<CellType.Base> list2) {
            this.oldList = list;
            this.newList = list2;
        }
    }

    /* loaded from: classes5.dex */
    static class RequestAdapter extends RecyclerView.Adapter<RequestViewHolder> {
        private final ComponentRequestAdapter dataSource;
        private int lastPosition = -1;

        /* JADX INFO: Access modifiers changed from: package-private */
        public RequestAdapter(ComponentRequestAdapter componentRequestAdapter) {
            setHasStableIds(true);
            this.dataSource = componentRequestAdapter;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.dataSource.getMessageCount();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int i10) {
            return this.dataSource.getMessageForPos(i10).getUniqueId();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i10) {
            return this.dataSource.getMessageForPos(i10).getLayoutId();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RequestViewHolder requestViewHolder, int i10) {
            this.dataSource.getMessageForPos(i10).bind(requestViewHolder);
            int i11 = this.lastPosition;
            if (i10 > i11 && i11 != -1) {
                this.lastPosition = i10;
                requestViewHolder.startAnimation();
            }
            if (this.lastPosition == -1) {
                this.lastPosition = i10;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RequestViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return new RequestViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(i10, viewGroup, false));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onViewDetachedFromWindow(RequestViewHolder requestViewHolder) {
            super.onViewDetachedFromWindow((RequestAdapter) requestViewHolder);
            requestViewHolder.clearAnimation();
        }
    }

    /* loaded from: classes5.dex */
    static class RequestAdapterSelector implements StateSelector<List<CellType.Base>> {
        private final CellFactory messageFactory;

        RequestAdapterSelector(CellFactory cellFactory) {
            this.messageFactory = cellFactory;
        }

        @Override // zendesk.support.suas.StateSelector
        public List<CellType.Base> selectData(State state) {
            StateConversation fromState = StateConversation.fromState(state);
            StateSettings settings = StateConfig.fromState(state).getSettings();
            return this.messageFactory.generateCells(fromState.getMessages(), fromState.getUsers(), fromState.getStatus(), settings.getSystemMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class RequestViewHolder extends RecyclerView.e0 {
        private static final long ANIMATION_DURATION = 250;
        private static final float ANIMATION_HEIGHT_RATIO = 0.6666667f;
        private static final TimeInterpolator TIME_INTERPOLATOR = androidx.core.view.animation.a.a(0.2f, 0.0f, 0.4f, 1.0f);
        private ValueAnimator animation;
        private final Map<Integer, View> viewCache;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.request.ComponentRequestAdapter$RequestViewHolder$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
            AnonymousClass1() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                RequestViewHolder.this.itemView.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        }

        RequestViewHolder(View view) {
            super(view);
            this.viewCache = new HashMap();
        }

        void clearAnimation() {
            ValueAnimator valueAnimator = this.animation;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.itemView.setTranslationY(0.0f);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public <E extends View> E findCachedView(int i10) {
            E e10;
            synchronized (this.viewCache) {
                if (this.viewCache.containsKey(Integer.valueOf(i10))) {
                    e10 = (E) this.viewCache.get(Integer.valueOf(i10));
                } else {
                    View findViewById = this.itemView.findViewById(i10);
                    this.viewCache.put(Integer.valueOf(i10), findViewById);
                    e10 = (E) findViewById;
                }
            }
            return e10;
        }

        void startAnimation() {
            int measuredHeight = this.itemView.getMeasuredHeight();
            if (measuredHeight == 0) {
                this.itemView.measure(0, 0);
                measuredHeight = this.itemView.getMeasuredHeight();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(measuredHeight * ANIMATION_HEIGHT_RATIO, 0.0f);
            this.animation = ofFloat;
            ofFloat.setInterpolator(TIME_INTERPOLATOR);
            this.animation.setDuration(ANIMATION_DURATION);
            this.animation.addUpdateListener(new AnonymousClass1());
            this.animation.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ComponentRequestAdapter(s sVar, CellFactory cellFactory, RecyclerView recyclerView) {
        this.updateRunnable = null;
        this.listUpdateCallback = sVar;
        this.recyclerView = recyclerView;
        this.requestMessageList = new ArrayList();
        this.requestAdapterSelector = new RequestAdapterSelector(cellFactory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDataSet(List<CellType.Base> list, List<CellType.Base> list2) {
        h.e c10 = h.c(new DiffCalculator(list, list2, null), true);
        this.requestMessageList.clear();
        this.requestMessageList.addAll(list2);
        c10.b(this.listUpdateCallback);
    }

    int getMessageCount() {
        return this.requestMessageList.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CellType.Base getMessageForPos(int i10) {
        return this.requestMessageList.get(i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public StateSelector<List<CellType.Base>> getSelector() {
        return this.requestAdapterSelector;
    }

    @Override // zendesk.support.suas.Listener
    public void update(List<CellType.Base> list) {
        this.recyclerView.removeCallbacks(this.updateRunnable);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(list);
        this.updateRunnable = anonymousClass1;
        this.recyclerView.postDelayed(anonymousClass1, 200L);
    }

    ComponentRequestAdapter(List<CellType.Base> list, s sVar, RequestAdapterSelector requestAdapterSelector, RecyclerView recyclerView) {
        this.updateRunnable = null;
        this.requestMessageList = list;
        this.listUpdateCallback = sVar;
        this.requestAdapterSelector = requestAdapterSelector;
        this.recyclerView = recyclerView;
    }
}
