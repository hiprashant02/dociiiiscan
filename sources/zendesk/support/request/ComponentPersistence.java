package zendesk.support.request;

import bj.a;
import bj.g;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import zendesk.support.SupportUiStorage;
import zendesk.support.suas.Listener;
import zendesk.support.suas.State;
import zendesk.support.suas.StateSelector;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class ComponentPersistence implements Listener<RequestPersistenceModel> {
    private static final String LOG_TAG = "ComponentPersistence";
    private final Executor executor;
    private final AtomicBoolean isMappingComplete = new AtomicBoolean(false);
    private final PersistenceSelector persistenceSelector = new PersistenceSelector();
    private final PersistenceQueue queue;
    private final SupportUiStorage supportUiStorage;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.request.ComponentPersistence$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ String val$localId;
        final /* synthetic */ boolean val$mappingComplete;
        final /* synthetic */ String val$remoteId;

        AnonymousClass1(boolean z10, String str, String str2) {
            this.val$mappingComplete = z10;
            this.val$remoteId = str;
            this.val$localId = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            RequestIdMapper requestIdMapper = (RequestIdMapper) ComponentPersistence.this.supportUiStorage.read(SupportUiStorage.REQUEST_MAPPER, RequestIdMapper.class);
            if (requestIdMapper == null) {
                requestIdMapper = new RequestIdMapper();
            }
            if (this.val$mappingComplete) {
                if (!requestIdMapper.hasLocalId(this.val$remoteId) || !requestIdMapper.hasRemoteId(this.val$localId)) {
                    ComponentPersistence.this.supportUiStorage.write(SupportUiStorage.REQUEST_MAPPER, requestIdMapper.addIdMapping(this.val$remoteId, this.val$localId));
                }
            } else if (!requestIdMapper.hasRemoteId(this.val$localId)) {
                ComponentPersistence.this.supportUiStorage.write(SupportUiStorage.REQUEST_MAPPER, requestIdMapper.addLocalId(this.val$localId));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.request.ComponentPersistence$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ RequestPersistenceModel val$requestPersistenceModel;

        AnonymousClass2(RequestPersistenceModel requestPersistenceModel) {
            this.val$requestPersistenceModel = requestPersistenceModel;
        }

        @Override // java.lang.Runnable
        public void run() {
            RequestIdMapper requestIdMapper = (RequestIdMapper) ComponentPersistence.this.supportUiStorage.read(SupportUiStorage.REQUEST_MAPPER, RequestIdMapper.class);
            String localRequestId = this.val$requestPersistenceModel.getLocalRequestId();
            if (requestIdMapper != null) {
                ComponentPersistence.this.supportUiStorage.write(SupportUiStorage.REQUEST_MAPPER, requestIdMapper.removeLocalIdMapping(localRequestId));
                ComponentPersistence.this.isMappingComplete.set(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public interface Item {
        void persist();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class PersistenceItem implements Item {
        private final RequestPersistenceModel model;
        private final SupportUiStorage supportUiStorage;

        PersistenceItem(SupportUiStorage supportUiStorage, RequestPersistenceModel requestPersistenceModel) {
            this.supportUiStorage = supportUiStorage;
            this.model = requestPersistenceModel;
        }

        @Override // zendesk.support.request.ComponentPersistence.Item
        public void persist() {
            this.supportUiStorage.write(this.model.getLocalRequestId(), this.model);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class PersistenceQueue {
        private final Executor executor;
        private final List<Item> actions = new ArrayList(2);
        private final AtomicBoolean workerRunning = new AtomicBoolean(false);

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes5.dex */
        public class Worker implements Runnable {
            private Worker() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Item item;
                while (true) {
                    synchronized (PersistenceQueue.this.actions) {
                        if (PersistenceQueue.this.actions.size() > 0) {
                            item = (Item) PersistenceQueue.this.actions.get(0);
                        } else {
                            PersistenceQueue.this.workerRunning.set(false);
                            return;
                        }
                    }
                    if (item != null) {
                        try {
                            item.persist();
                        } catch (Exception unused) {
                        } catch (Throwable th2) {
                            PersistenceQueue.this.actions.remove(item);
                            throw th2;
                        }
                        PersistenceQueue.this.actions.remove(item);
                    }
                }
            }

            /* synthetic */ Worker(PersistenceQueue persistenceQueue, AnonymousClass1 anonymousClass1) {
                this();
            }
        }

        public PersistenceQueue(Executor executor) {
            this.executor = executor;
        }

        private void startWorker() {
            if (this.workerRunning.compareAndSet(false, true)) {
                this.executor.execute(new Worker(this, null));
            }
        }

        void dispatch(Item item) {
            if (item != null) {
                synchronized (this.actions) {
                    if (this.actions.size() >= 2) {
                        this.actions.set(1, item);
                    } else {
                        this.actions.add(item);
                    }
                    startWorker();
                }
            }
        }
    }

    /* loaded from: classes5.dex */
    static class PersistenceSelector implements StateSelector<RequestPersistenceModel> {
        PersistenceSelector() {
        }

        @Override // zendesk.support.suas.StateSelector
        public RequestPersistenceModel selectData(State state) {
            StateConversation fromState = StateConversation.fromState(state);
            return new RequestPersistenceModel(fromState.getLocalId(), new Date(), "5.1.2", fromState, StateAndroidLifecycle.fromState(state).getState() == 2);
        }
    }

    /* loaded from: classes5.dex */
    static class RequestIdMapper {
        private final Map<String, String> localToRemote = new HashMap();
        private final Map<String, String> remoteToLocal = new HashMap();

        RequestIdMapper addIdMapping(String str, String str2) {
            this.localToRemote.put(str2, str);
            this.remoteToLocal.put(str, str2);
            return this;
        }

        RequestIdMapper addLocalId(String str) {
            this.localToRemote.put(str, "");
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public String getLocalId(String str) {
            return this.remoteToLocal.get(str);
        }

        Set<String> getLocalIds() {
            return this.localToRemote.keySet();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public String getRemoteId(String str) {
            return this.localToRemote.get(str);
        }

        boolean hasLocalId(String str) {
            if (this.remoteToLocal.containsKey(str) && g.b(this.remoteToLocal.get(str))) {
                return true;
            }
            return false;
        }

        boolean hasRemoteId(String str) {
            if (this.localToRemote.containsKey(str) && g.b(this.localToRemote.get(str))) {
                return true;
            }
            return false;
        }

        RequestIdMapper removeLocalIdMapping(String str) {
            this.localToRemote.remove(str);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class RequestPersistenceModel {
        private final transient boolean activityStopped;
        private final StateConversation conversation;
        private final Date date;
        private final transient String requestId;
        private final String version;

        RequestPersistenceModel(String str, Date date, String str2, StateConversation stateConversation, boolean z10) {
            this.requestId = str;
            this.date = date;
            this.version = str2;
            this.conversation = stateConversation;
            this.activityStopped = z10;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public StateConversation getConversation() {
            return this.conversation;
        }

        Date getDate() {
            return this.date;
        }

        String getLocalRequestId() {
            return this.requestId;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public String getVersion() {
            return this.version;
        }

        boolean isActivityStopped() {
            return this.activityStopped;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ComponentPersistence(SupportUiStorage supportUiStorage, PersistenceQueue persistenceQueue, Executor executor) {
        this.supportUiStorage = supportUiStorage;
        this.queue = persistenceQueue;
        this.executor = executor;
    }

    private void persistConversation(RequestPersistenceModel requestPersistenceModel) {
        boolean z10;
        boolean isActivityStopped = requestPersistenceModel.isActivityStopped();
        boolean b10 = g.b(requestPersistenceModel.getLocalRequestId());
        if (requestPersistenceModel.getConversation().getMessages().size() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (isActivityStopped && b10 && z10) {
            this.queue.dispatch(new PersistenceItem(this.supportUiStorage, requestPersistenceModel));
        }
    }

    private void persistRequestId(RequestPersistenceModel requestPersistenceModel) {
        boolean z10;
        if (!this.isMappingComplete.get()) {
            String remoteId = requestPersistenceModel.getConversation().getRemoteId();
            String localId = requestPersistenceModel.getConversation().getLocalId();
            boolean z11 = false;
            if (requestPersistenceModel.getConversation().getMessages().size() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (g.b(remoteId) && g.b(localId)) {
                z11 = true;
            }
            if (z11 || z10) {
                if (z11) {
                    this.isMappingComplete.set(true);
                }
                this.executor.execute(new AnonymousClass1(z11, remoteId, localId));
            }
        } else if (a.g(requestPersistenceModel.getConversation().getMessages())) {
            this.executor.execute(new AnonymousClass2(requestPersistenceModel));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public StateSelector<RequestPersistenceModel> getSelector() {
        return this.persistenceSelector;
    }

    @Override // zendesk.support.suas.Listener
    public void update(RequestPersistenceModel requestPersistenceModel) {
        persistConversation(requestPersistenceModel);
        persistRequestId(requestPersistenceModel);
    }
}
