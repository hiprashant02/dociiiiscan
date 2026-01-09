package zendesk.support.request;

import androidx.appcompat.app.d;
import bj.a;
import bj.g;
import com.zendesk.sdk.R$id;
import java.util.ArrayList;
import java.util.List;
import zendesk.belvedere.e;
import zendesk.belvedere.t;
import zendesk.support.RequestStatus;
import zendesk.support.UiUtils;
import zendesk.support.request.ViewMessageComposer;
import zendesk.support.suas.Dispatcher;
import zendesk.support.suas.Listener;
import zendesk.support.suas.State;
import zendesk.support.suas.StateSelector;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class ComponentMessageComposer implements Listener<MessageComposerModel>, ViewMessageComposer.InputListener, e.b {
    private final ActionFactory actionFactory;
    private final d activity;
    private final Dispatcher dispatcher;
    private final e imageStream;
    private final ViewMessageComposer messageComposerView;
    private final MessageComposerSelector messageFieldSelector = new MessageComposerSelector();
    private final AttachmentHelper attachmentHelper = new AttachmentHelper(R$id.attachments_indicator_icon, R$id.message_composer_send_btn);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.request.ComponentMessageComposer$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentMessageComposer.this.onAddAttachmentsRequested();
        }
    }

    /* renamed from: zendesk.support.request.ComponentMessageComposer$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass2 implements Runnable {
        AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentMessageComposer.this.messageComposerView.triggerStateUpdate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class MessageComposerModel {
        private final boolean attachmentsButtonEnabled;
        private final List<StateRequestAttachment> extraAttachments;
        private final long maxFileSize;
        private final boolean messageComposerVisible;
        private final List<StateRequestAttachment> requestAttachments;
        private final boolean sendButtonEnabled;

        MessageComposerModel(List<StateRequestAttachment> list, List<StateRequestAttachment> list2, long j10, boolean z10, boolean z11, boolean z12) {
            this.requestAttachments = list;
            this.extraAttachments = list2;
            this.maxFileSize = j10;
            this.sendButtonEnabled = z10;
            this.attachmentsButtonEnabled = z11;
            this.messageComposerVisible = z12;
        }

        List<StateRequestAttachment> getExtraAttachments() {
            return this.extraAttachments;
        }

        long getMaxFileSize() {
            return this.maxFileSize;
        }

        List<StateRequestAttachment> getRequestAttachments() {
            return this.requestAttachments;
        }

        boolean isAttachmentsButtonEnabled() {
            return this.attachmentsButtonEnabled;
        }

        boolean isMessageComposerVisible() {
            return this.messageComposerVisible;
        }

        boolean isSendButtonEnabled() {
            return this.sendButtonEnabled;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class MessageComposerSelector implements StateSelector<MessageComposerModel> {
        MessageComposerSelector() {
        }

        @Override // zendesk.support.suas.StateSelector
        public MessageComposerModel selectData(State state) {
            StateAttachments fromState = StateAttachments.fromState(state);
            StateConfig fromState2 = StateConfig.fromState(state);
            StateConversation fromState3 = StateConversation.fromState(state);
            ArrayList arrayList = new ArrayList(fromState.getAllSelectedAttachments());
            return new MessageComposerModel(a.c(fromState.getSelectedAttachments()), arrayList, fromState2.getSettings().getMaxAttachmentSize(), g.b(fromState3.getRemoteId()), fromState2.getSettings().isAttachmentsEnabled(), fromState3.getStatus() != RequestStatus.Closed);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ComponentMessageComposer(d dVar, e eVar, ViewMessageComposer viewMessageComposer, Dispatcher dispatcher, ActionFactory actionFactory) {
        this.activity = dVar;
        this.messageComposerView = viewMessageComposer;
        this.dispatcher = dispatcher;
        this.actionFactory = actionFactory;
        this.imageStream = eVar;
        viewMessageComposer.addListener(this);
        initImagePicker();
    }

    private void initImagePicker() {
        this.imageStream.r(this);
        if (this.imageStream.t().getInputTrap().hasFocus()) {
            this.messageComposerView.requestFocusForInput();
        }
        if (this.imageStream.G()) {
            this.messageComposerView.post(new AnonymousClass1());
        }
    }

    public StateSelector<MessageComposerModel> getSelector() {
        return this.messageFieldSelector;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean hasUnsavedInput() {
        if (!g.b(this.messageComposerView.getMessage()) && !a.i(this.attachmentHelper.getSelectedAttachments())) {
            return false;
        }
        return true;
    }

    @Override // zendesk.support.request.ViewMessageComposer.InputListener
    public void onAddAttachmentsRequested() {
        if (!this.imageStream.v()) {
            this.attachmentHelper.showImagePicker(this.activity);
        } else {
            this.imageStream.dismiss();
        }
    }

    @Override // zendesk.belvedere.e.b
    public void onDismissed() {
        this.messageComposerView.requestFocusForInput();
    }

    @Override // zendesk.belvedere.e.b
    public void onMediaDeselected(List<t> list) {
        this.dispatcher.dispatch(this.actionFactory.deselectAttachment(list));
        if (!this.imageStream.v()) {
            onAddAttachmentsRequested();
        }
    }

    @Override // zendesk.belvedere.e.b
    public void onMediaSelected(List<t> list) {
        this.dispatcher.dispatch(this.actionFactory.selectAttachment(list));
        if (!this.imageStream.v()) {
            onAddAttachmentsRequested();
        }
    }

    @Override // zendesk.support.request.ViewMessageComposer.InputListener
    public void onSendMessageRequested(String str) {
        if (this.imageStream.v()) {
            this.imageStream.dismiss();
        }
        this.dispatcher.dispatch(this.actionFactory.createCommentAsync(str, this.attachmentHelper.getSelectedAttachments()));
        this.dispatcher.dispatch(this.actionFactory.clearAttachments());
        this.dispatcher.dispatch(this.actionFactory.updateCommentsAsync());
    }

    @Override // zendesk.belvedere.e.b
    public void onVisible() {
        this.messageComposerView.post(new AnonymousClass2());
    }

    @Override // zendesk.support.suas.Listener
    public void update(MessageComposerModel messageComposerModel) {
        this.attachmentHelper.updateMaxFileSize(messageComposerModel.getMaxFileSize());
        this.attachmentHelper.updateAttachments(messageComposerModel.getRequestAttachments(), messageComposerModel.getExtraAttachments());
        this.messageComposerView.setAttachmentsCount(messageComposerModel.getRequestAttachments().size());
        this.messageComposerView.enableSendButton(messageComposerModel.isSendButtonEnabled());
        this.messageComposerView.enableAttachmentsButton(messageComposerModel.isAttachmentsButtonEnabled());
        this.messageComposerView.hide(!messageComposerModel.isMessageComposerVisible());
        if (messageComposerModel.isMessageComposerVisible()) {
            return;
        }
        UiUtils.dismissKeyboard(this.messageComposerView);
    }
}
