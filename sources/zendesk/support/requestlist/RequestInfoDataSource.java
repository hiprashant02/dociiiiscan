package zendesk.support.requestlist;

import aj.f;
import bj.g;
import com.google.gson.reflect.a;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import zendesk.support.Attachment;
import zendesk.support.Comment;
import zendesk.support.Request;
import zendesk.support.RequestProvider;
import zendesk.support.RequestUpdates;
import zendesk.support.SupportUiStorage;
import zendesk.support.User;
import zendesk.support.requestlist.RequestInfo;
import zi.b;
/* loaded from: classes5.dex */
public interface RequestInfoDataSource {
    public static final String LOCAL = "local_request_infos";
    public static final String REMOTE = "remote_request_infos";

    /* loaded from: classes5.dex */
    public static class Disk implements RequestInfoDataSource {
        private final Executor backgroundThreadExecutor;
        private final String cacheKey;
        private final Executor mainThreadExecutor;
        private final SupportUiStorage supportUiStorage;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.requestlist.RequestInfoDataSource$Disk$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ f val$callback;

            /* renamed from: zendesk.support.requestlist.RequestInfoDataSource$Disk$1$1  reason: invalid class name and collision with other inner class name */
            /* loaded from: classes5.dex */
            class C07861 extends a<List<RequestInfo>> {
                C07861() {
                }
            }

            /* renamed from: zendesk.support.requestlist.RequestInfoDataSource$Disk$1$2  reason: invalid class name */
            /* loaded from: classes5.dex */
            class AnonymousClass2 implements Runnable {
                final /* synthetic */ List val$requestInfos;

                AnonymousClass2(List list) {
                    this.val$requestInfos = list;
                }

                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass1.this.val$callback.onSuccess(bj.a.e(this.val$requestInfos));
                }
            }

            AnonymousClass1(f fVar) {
                this.val$callback = fVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                Disk.this.mainThreadExecutor.execute(new AnonymousClass2((List) Disk.this.supportUiStorage.read(Disk.this.cacheKey, new C07861().getType())));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.requestlist.RequestInfoDataSource$Disk$2  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass2 implements Runnable {
            final /* synthetic */ f val$callback;
            final /* synthetic */ List val$requestInfos;

            /* renamed from: zendesk.support.requestlist.RequestInfoDataSource$Disk$2$1  reason: invalid class name */
            /* loaded from: classes5.dex */
            class AnonymousClass1 implements Runnable {
                AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                    anonymousClass2.val$callback.onSuccess(anonymousClass2.val$requestInfos);
                }
            }

            AnonymousClass2(List list, f fVar) {
                this.val$requestInfos = list;
                this.val$callback = fVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                Disk.this.supportUiStorage.write(Disk.this.cacheKey, this.val$requestInfos);
                if (this.val$callback != null) {
                    Disk.this.mainThreadExecutor.execute(new AnonymousClass1());
                }
            }
        }

        public Disk(Executor executor, Executor executor2, SupportUiStorage supportUiStorage, String str) {
            this.mainThreadExecutor = executor;
            this.backgroundThreadExecutor = executor2;
            this.supportUiStorage = supportUiStorage;
            this.cacheKey = str;
        }

        @Override // zendesk.support.requestlist.RequestInfoDataSource
        public void load(f<List<RequestInfo>> fVar) {
            this.backgroundThreadExecutor.execute(new AnonymousClass1(fVar));
        }

        void save(List<RequestInfo> list, f<List<RequestInfo>> fVar) {
            this.backgroundThreadExecutor.execute(new AnonymousClass2(list, fVar));
        }
    }

    /* loaded from: classes5.dex */
    public static class LocalDataSource implements RequestInfoDataSource {
        private static final Comparator<RequestInfo> REQUEST_INFO_COMPARATOR = new RequestInfo.LastUpdatedComparator();
        private final Disk disk;

        /* renamed from: zendesk.support.requestlist.RequestInfoDataSource$LocalDataSource$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        class AnonymousClass1 extends f<List<RequestInfo>> {
            final /* synthetic */ f val$callback;
            final /* synthetic */ RequestInfo val$requestInfo;

            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: zendesk.support.requestlist.RequestInfoDataSource$LocalDataSource$1$1  reason: invalid class name and collision with other inner class name */
            /* loaded from: classes5.dex */
            public class C07871 implements b<RequestInfo, RequestInfo, Boolean> {
                C07871() {
                }

                @Override // zi.b
                public Boolean apply(RequestInfo requestInfo, RequestInfo requestInfo2) {
                    boolean equals = requestInfo2.getLocalId().equals(requestInfo.getLocalId());
                    boolean z10 = true;
                    boolean z11 = g.b(requestInfo2.getRemoteId()) && requestInfo2.getRemoteId().equals(requestInfo.getRemoteId());
                    if (!equals && !z11) {
                        z10 = false;
                    }
                    return Boolean.valueOf(z10);
                }
            }

            AnonymousClass1(RequestInfo requestInfo, f fVar) {
                this.val$requestInfo = requestInfo;
                this.val$callback = fVar;
            }

            @Override // aj.f
            public void onError(aj.a aVar) {
                f fVar = this.val$callback;
                if (fVar != null) {
                    fVar.onError(aVar);
                }
            }

            @Override // aj.f
            public void onSuccess(List<RequestInfo> list) {
                List<RequestInfo> a10 = bj.a.a(list, this.val$requestInfo, new C07871());
                Collections.sort(a10, LocalDataSource.REQUEST_INFO_COMPARATOR);
                LocalDataSource.this.disk.save(a10, this.val$callback);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.requestlist.RequestInfoDataSource$LocalDataSource$2  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass2 extends f<List<RequestInfo>> {
            final /* synthetic */ f val$callback;
            final /* synthetic */ String val$id;

            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: zendesk.support.requestlist.RequestInfoDataSource$LocalDataSource$2$1  reason: invalid class name */
            /* loaded from: classes5.dex */
            public class AnonymousClass1 implements zi.a<RequestInfo, Boolean> {
                AnonymousClass1() {
                }

                @Override // zi.a
                public Boolean apply(RequestInfo requestInfo) {
                    return Boolean.valueOf(!AnonymousClass2.this.val$id.equals(requestInfo.getLocalId()));
                }
            }

            AnonymousClass2(String str, f fVar) {
                this.val$id = str;
                this.val$callback = fVar;
            }

            @Override // aj.f
            public void onError(aj.a aVar) {
                f fVar = this.val$callback;
                if (fVar != null) {
                    fVar.onError(aVar);
                }
            }

            @Override // aj.f
            public void onSuccess(List<RequestInfo> list) {
                LocalDataSource.this.disk.save(bj.a.f(list, new AnonymousClass1()), this.val$callback);
            }
        }

        public LocalDataSource(Disk disk) {
            this.disk = disk;
        }

        public void insert(RequestInfo requestInfo, f<List<RequestInfo>> fVar) {
            this.disk.load(new AnonymousClass1(requestInfo, fVar));
        }

        @Override // zendesk.support.requestlist.RequestInfoDataSource
        public void load(f<List<RequestInfo>> fVar) {
            this.disk.load(fVar);
        }

        public void remove(String str, f<List<RequestInfo>> fVar) {
            this.disk.load(new AnonymousClass2(str, fVar));
        }
    }

    /* loaded from: classes5.dex */
    public static class Network implements RequestInfoDataSource {
        private final RequestProvider requestProvider;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.requestlist.RequestInfoDataSource$Network$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass1 extends f<List<Request>> {
            final /* synthetic */ f val$callback;

            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: zendesk.support.requestlist.RequestInfoDataSource$Network$1$1  reason: invalid class name and collision with other inner class name */
            /* loaded from: classes5.dex */
            public class C07881 extends f<RequestUpdates> {
                final /* synthetic */ List val$requests;

                /* JADX INFO: Access modifiers changed from: package-private */
                /* renamed from: zendesk.support.requestlist.RequestInfoDataSource$Network$1$1$1  reason: invalid class name and collision with other inner class name */
                /* loaded from: classes5.dex */
                public class C07891 implements zi.a<Request, RequestInfo> {
                    final /* synthetic */ RequestUpdates val$requestUpdates;

                    C07891(RequestUpdates requestUpdates) {
                        this.val$requestUpdates = requestUpdates;
                    }

                    @Override // zi.a
                    public RequestInfo apply(Request request) {
                        return Network.this.map(request, this.val$requestUpdates.isRequestUnread(request.getId()));
                    }
                }

                C07881(List list) {
                    this.val$requests = list;
                }

                @Override // aj.f
                public void onError(aj.a aVar) {
                    AnonymousClass1.this.val$callback.onError(aVar);
                }

                @Override // aj.f
                public void onSuccess(RequestUpdates requestUpdates) {
                    AnonymousClass1.this.val$callback.onSuccess(bj.a.k(this.val$requests, new C07891(requestUpdates)));
                }
            }

            AnonymousClass1(f fVar) {
                this.val$callback = fVar;
            }

            @Override // aj.f
            public void onError(aj.a aVar) {
                this.val$callback.onError(aVar);
            }

            @Override // aj.f
            public void onSuccess(List<Request> list) {
                Network.this.requestProvider.getUpdatesForDevice(new C07881(list));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.requestlist.RequestInfoDataSource$Network$2  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass2 implements zi.a<User, Boolean> {
            AnonymousClass2() {
            }

            @Override // zi.a
            public Boolean apply(User user) {
                return Boolean.valueOf(user != null);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.requestlist.RequestInfoDataSource$Network$3  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass3 implements zi.a<User, RequestInfo.AgentInfo> {
            AnonymousClass3() {
            }

            @Override // zi.a
            public RequestInfo.AgentInfo apply(User user) {
                Attachment photo = user.getPhoto();
                return new RequestInfo.AgentInfo(String.valueOf(user.getId()), user.getName(), photo != null ? photo.getContentUrl() : "");
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Network(RequestProvider requestProvider) {
            this.requestProvider = requestProvider;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public RequestInfo map(Request request, boolean z10) {
            Comment firstComment = request.getFirstComment();
            Comment lastComment = request.getLastComment();
            return new RequestInfo("", request.getId(), request.getStatus(), z10, request.getPublicUpdatedAt(), bj.a.k(bj.a.f(request.getLastCommentingAgents(), new AnonymousClass2()), new AnonymousClass3()), new RequestInfo.MessageInfo(String.valueOf(firstComment.getId()), firstComment.getCreatedAt(), firstComment.getBody()), new RequestInfo.MessageInfo(String.valueOf(lastComment.getId()), lastComment.getCreatedAt(), lastComment.getBody()), new HashSet());
        }

        @Override // zendesk.support.requestlist.RequestInfoDataSource
        public void load(f<List<RequestInfo>> fVar) {
            this.requestProvider.getAllRequests(new AnonymousClass1(fVar));
        }
    }

    /* loaded from: classes5.dex */
    public static class RemoteDataSource implements RequestInfoDataSource {
        private final Disk disk;
        private final Network network;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.requestlist.RequestInfoDataSource$RemoteDataSource$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass1 extends f<List<RequestInfo>> {
            final /* synthetic */ f val$callback;

            /* renamed from: zendesk.support.requestlist.RequestInfoDataSource$RemoteDataSource$1$1  reason: invalid class name and collision with other inner class name */
            /* loaded from: classes5.dex */
            class C07901 extends f<List<RequestInfo>> {
                final /* synthetic */ aj.a val$errorResponse;

                C07901(aj.a aVar) {
                    this.val$errorResponse = aVar;
                }

                @Override // aj.f
                public void onError(aj.a aVar) {
                    AnonymousClass1.this.val$callback.onError(aVar);
                }

                @Override // aj.f
                public void onSuccess(List<RequestInfo> list) {
                    AnonymousClass1.this.val$callback.onSuccess(list);
                    AnonymousClass1.this.val$callback.onError(this.val$errorResponse);
                }
            }

            AnonymousClass1(f fVar) {
                this.val$callback = fVar;
            }

            @Override // aj.f
            public void onError(aj.a aVar) {
                RemoteDataSource.this.disk.load(new C07901(aVar));
            }

            @Override // aj.f
            public void onSuccess(List<RequestInfo> list) {
                RemoteDataSource.this.disk.save(list, this.val$callback);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public RemoteDataSource(Network network, Disk disk) {
            this.network = network;
            this.disk = disk;
        }

        @Override // zendesk.support.requestlist.RequestInfoDataSource
        public void load(f<List<RequestInfo>> fVar) {
            this.network.load(new AnonymousClass1(fVar));
        }
    }

    /* loaded from: classes5.dex */
    public static class Repository implements RequestInfoDataSource {
        private final RequestInfoDataSource localDataSource;
        private final RequestInfoMerger merger;
        private final RequestInfoDataSource remoteDataSource;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.requestlist.RequestInfoDataSource$Repository$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass1 extends f<List<RequestInfo>> {
            final /* synthetic */ f val$callback;

            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: zendesk.support.requestlist.RequestInfoDataSource$Repository$1$1  reason: invalid class name and collision with other inner class name */
            /* loaded from: classes5.dex */
            public class C07911 extends f<List<RequestInfo>> {
                final /* synthetic */ List val$localInfos;

                C07911(List list) {
                    this.val$localInfos = list;
                }

                @Override // aj.f
                public void onError(aj.a aVar) {
                    AnonymousClass1.this.val$callback.onError(aVar);
                }

                @Override // aj.f
                public void onSuccess(List<RequestInfo> list) {
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    anonymousClass1.val$callback.onSuccess(Repository.this.merger.merge(this.val$localInfos, list));
                }
            }

            AnonymousClass1(f fVar) {
                this.val$callback = fVar;
            }

            @Override // aj.f
            public void onSuccess(List<RequestInfo> list) {
                Repository.this.remoteDataSource.load(new C07911(list));
            }

            @Override // aj.f
            public void onError(aj.a aVar) {
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Repository(RequestInfoDataSource requestInfoDataSource, RequestInfoDataSource requestInfoDataSource2, RequestInfoMerger requestInfoMerger) {
            this.localDataSource = requestInfoDataSource;
            this.remoteDataSource = requestInfoDataSource2;
            this.merger = requestInfoMerger;
        }

        @Override // zendesk.support.requestlist.RequestInfoDataSource
        public void load(f<List<RequestInfo>> fVar) {
            this.localDataSource.load(new AnonymousClass1(fVar));
        }
    }

    void load(f<List<RequestInfo>> fVar);
}
