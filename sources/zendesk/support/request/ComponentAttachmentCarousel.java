package zendesk.support.request;

import android.view.MenuItem;
import android.view.View;
import android.widget.ScrollView;
import androidx.appcompat.app.d;
import androidx.recyclerview.widget.RecyclerView;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.zendesk.sdk.R$id;
import java.util.Collection;
import java.util.List;
import zendesk.belvedere.e;
import zendesk.belvedere.t;
import zendesk.support.request.RequestViewConversationsDisabled;
import zendesk.support.suas.Dispatcher;
import zendesk.support.suas.Listener;
import zendesk.support.suas.State;
import zendesk.support.suas.StateSelector;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class ComponentAttachmentCarousel implements e.b, Listener<AttachmentCarouselModel>, RequestViewConversationsDisabled.MenuItemsDelegate {
    private final ActionFactory actionFactory;
    private final d activity;
    private MenuItem attachmentButton;
    private final AttachmentHelper attachmentHelper;
    private final Dispatcher dispatcher;
    private final e imageStream;
    private final RecyclerView recyclerView;
    private final ScrollView scrollView;
    private boolean attachmentSupportEnabled = false;
    private final StateSelector<AttachmentCarouselModel> selector = new AttachmentCarouselSelector();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.request.ComponentAttachmentCarousel$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentAttachmentCarousel.this.onAddAttachmentsRequested(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.request.ComponentAttachmentCarousel$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ int val$direction;

        AnonymousClass2(int i10) {
            this.val$direction = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentAttachmentCarousel.this.scrollView.fullScroll(this.val$direction);
        }
    }

    /* renamed from: zendesk.support.request.ComponentAttachmentCarousel$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass3 implements View.OnClickListener {
        AnonymousClass3() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ComponentAttachmentCarousel.this.onAddAttachmentsRequested(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class AttachmentCarouselModel {
        private final Collection<StateRequestAttachment> additionalAttachments;
        private final boolean isAttachmentSupportEnabled;
        private final boolean isLoading;
        private final long maxAttachmentSize;
        private final Collection<StateRequestAttachment> selectedAttachments;

        AttachmentCarouselModel(Collection<StateRequestAttachment> collection, Collection<StateRequestAttachment> collection2, boolean z10, boolean z11, long j10) {
            this.selectedAttachments = collection;
            this.additionalAttachments = collection2;
            this.isLoading = z10;
            this.isAttachmentSupportEnabled = z11;
            this.maxAttachmentSize = j10;
        }

        Collection<StateRequestAttachment> getAdditionalAttachments() {
            return this.additionalAttachments;
        }

        long getMaxAttachmentSize() {
            return this.maxAttachmentSize;
        }

        Collection<StateRequestAttachment> getSelectedAttachments() {
            return this.selectedAttachments;
        }

        boolean isAttachmentSupportEnabled() {
            return this.isAttachmentSupportEnabled;
        }

        boolean isLoading() {
            return this.isLoading;
        }
    }

    /* loaded from: classes5.dex */
    static class AttachmentCarouselSelector implements StateSelector<AttachmentCarouselModel> {
        AttachmentCarouselSelector() {
        }

        @Override // zendesk.support.suas.StateSelector
        public AttachmentCarouselModel selectData(State state) {
            StateAttachments fromState = StateAttachments.fromState(state);
            StateConfig fromState2 = StateConfig.fromState(state);
            return new AttachmentCarouselModel(fromState.getSelectedAttachments(), fromState.getAllSelectedAttachments(), StateProgress.fomState(state).getRunningRequests() > 0, fromState2.getSettings().isAttachmentsEnabled(), fromState2.getSettings().getMaxAttachmentSize());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ComponentAttachmentCarousel(Dispatcher dispatcher, ActionFactory actionFactory, e eVar, d dVar, AttachmentHelper attachmentHelper, RecyclerView recyclerView) {
        this.dispatcher = dispatcher;
        this.actionFactory = actionFactory;
        this.imageStream = eVar;
        this.activity = dVar;
        this.attachmentHelper = attachmentHelper;
        this.recyclerView = recyclerView;
        this.scrollView = (ScrollView) dVar.findViewById(R$id.request_conversations_disabled_scrollview);
        initImagePicker();
    }

    private void attachmentButtonVisibility(boolean z10, boolean z11) {
        MenuItem menuItem = this.attachmentButton;
        if (menuItem != null) {
            menuItem.setVisible(z10);
            this.attachmentButton.getActionView().setEnabled(z11);
        }
    }

    private void attachmentCount(int i10) {
        MenuItem menuItem = this.attachmentButton;
        if (menuItem != null) {
            ((ViewCellAttachmentMenuItem) menuItem.getActionView()).setBadgeCount(i10);
        }
    }

    private void initImagePicker() {
        this.imageStream.r(this);
        if (this.imageStream.t().getInputTrap().hasFocus()) {
            this.scrollView.requestFocus();
        }
        if (this.imageStream.G()) {
            this.scrollView.post(new AnonymousClass1());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAddAttachmentsRequested(boolean z10) {
        if (!this.imageStream.v()) {
            this.attachmentHelper.showImagePicker(this.activity);
        } else if (z10) {
            this.imageStream.dismiss();
        }
    }

    private void scroll(int i10) {
        this.scrollView.post(new AnonymousClass2(i10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public StateSelector<AttachmentCarouselModel> getSelector() {
        return this.selector;
    }

    @Override // zendesk.belvedere.e.b
    public void onDismissed() {
        this.scrollView.requestFocus();
        scroll(33);
    }

    @Override // zendesk.belvedere.e.b
    public void onMediaDeselected(List<t> list) {
        this.dispatcher.dispatch(this.actionFactory.deselectAttachment(list));
        onAddAttachmentsRequested(false);
    }

    @Override // zendesk.belvedere.e.b
    public void onMediaSelected(List<t> list) {
        this.dispatcher.dispatch(this.actionFactory.selectAttachment(list));
        onAddAttachmentsRequested(false);
    }

    @Override // zendesk.support.request.RequestViewConversationsDisabled.MenuItemsDelegate
    public void onMenuItemsInflated(MenuItem menuItem, MenuItem menuItem2) {
        this.attachmentButton = menuItem2;
        menuItem2.getActionView().setOnClickListener(new AnonymousClass3());
        attachmentButtonVisibility(this.attachmentSupportEnabled, true);
    }

    @Override // zendesk.belvedere.e.b
    public void onVisible() {
        scroll(Sdk$SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE);
    }

    @Override // zendesk.support.suas.Listener
    public void update(AttachmentCarouselModel attachmentCarouselModel) {
        boolean isAttachmentSupportEnabled = attachmentCarouselModel.isAttachmentSupportEnabled();
        this.attachmentSupportEnabled = isAttachmentSupportEnabled;
        attachmentButtonVisibility(isAttachmentSupportEnabled, !attachmentCarouselModel.isLoading());
        if (attachmentCarouselModel.isLoading()) {
            return;
        }
        this.attachmentHelper.updateAttachments(attachmentCarouselModel.getSelectedAttachments(), attachmentCarouselModel.getAdditionalAttachments());
        this.attachmentHelper.updateMaxFileSize(attachmentCarouselModel.getMaxAttachmentSize());
        attachmentCount(this.attachmentHelper.getSelectedAttachments().size());
        if (this.attachmentHelper.getSelectedAttachments().size() > 0) {
            scroll(Sdk$SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE);
        } else {
            scroll(33);
        }
        this.recyclerView.getAdapter().notifyDataSetChanged();
    }

    @Override // zendesk.support.request.RequestViewConversationsDisabled.MenuItemsDelegate
    public void onMenuItemsClicked(MenuItem menuItem) {
    }
}
