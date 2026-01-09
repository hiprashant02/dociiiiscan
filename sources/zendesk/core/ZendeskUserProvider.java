package zendesk.core;

import aj.d;
import aj.f;
import bj.a;
import bj.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes5.dex */
class ZendeskUserProvider implements UserProvider {
    private final UserService userService;
    private static final d.b<UserResponse, User> USER_EXTRACTOR = new AnonymousClass6();
    private static final d.b<UserFieldResponse, List<UserField>> FIELDS_EXTRACTOR = new AnonymousClass7();
    private static final d.b<UserResponse, Map<String, String>> FIELDS_MAP_EXTRACTOR = new AnonymousClass8();
    private static final d.b<UserResponse, List<String>> TAGS_EXTRACTOR = new AnonymousClass9();

    /* renamed from: zendesk.core.ZendeskUserProvider$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 extends PassThroughErrorZendeskCallback<List<String>> {
        final /* synthetic */ f val$callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(f fVar, f fVar2) {
            super(fVar);
            this.val$callback = fVar2;
        }

        @Override // zendesk.core.PassThroughErrorZendeskCallback, aj.f
        public void onSuccess(List<String> list) {
            f fVar = this.val$callback;
            if (fVar != null) {
                fVar.onSuccess(list);
            }
        }
    }

    /* renamed from: zendesk.core.ZendeskUserProvider$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass2 extends PassThroughErrorZendeskCallback<List<String>> {
        final /* synthetic */ f val$callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(f fVar, f fVar2) {
            super(fVar);
            this.val$callback = fVar2;
        }

        @Override // zendesk.core.PassThroughErrorZendeskCallback, aj.f
        public void onSuccess(List<String> list) {
            f fVar = this.val$callback;
            if (fVar != null) {
                fVar.onSuccess(list);
            }
        }
    }

    /* renamed from: zendesk.core.ZendeskUserProvider$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass3 extends PassThroughErrorZendeskCallback<List<UserField>> {
        final /* synthetic */ f val$callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(f fVar, f fVar2) {
            super(fVar);
            this.val$callback = fVar2;
        }

        @Override // zendesk.core.PassThroughErrorZendeskCallback, aj.f
        public void onSuccess(List<UserField> list) {
            f fVar = this.val$callback;
            if (fVar != null) {
                fVar.onSuccess(list);
            }
        }
    }

    /* renamed from: zendesk.core.ZendeskUserProvider$4  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass4 extends PassThroughErrorZendeskCallback<Map<String, String>> {
        final /* synthetic */ f val$callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(f fVar, f fVar2) {
            super(fVar);
            this.val$callback = fVar2;
        }

        @Override // zendesk.core.PassThroughErrorZendeskCallback, aj.f
        public void onSuccess(Map<String, String> map) {
            f fVar = this.val$callback;
            if (fVar != null) {
                fVar.onSuccess(map);
            }
        }
    }

    /* renamed from: zendesk.core.ZendeskUserProvider$5  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass5 extends PassThroughErrorZendeskCallback<User> {
        final /* synthetic */ f val$callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(f fVar, f fVar2) {
            super(fVar);
            this.val$callback = fVar2;
        }

        @Override // zendesk.core.PassThroughErrorZendeskCallback, aj.f
        public void onSuccess(User user) {
            f fVar = this.val$callback;
            if (fVar != null) {
                fVar.onSuccess(user);
            }
        }
    }

    /* renamed from: zendesk.core.ZendeskUserProvider$6  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass6 implements d.b<UserResponse, User> {
        AnonymousClass6() {
        }

        @Override // aj.d.b
        public User extract(UserResponse userResponse) {
            return userResponse.getUser();
        }
    }

    /* renamed from: zendesk.core.ZendeskUserProvider$7  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass7 implements d.b<UserFieldResponse, List<UserField>> {
        AnonymousClass7() {
        }

        @Override // aj.d.b
        public List<UserField> extract(UserFieldResponse userFieldResponse) {
            return userFieldResponse.getUserFields();
        }
    }

    /* renamed from: zendesk.core.ZendeskUserProvider$8  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass8 implements d.b<UserResponse, Map<String, String>> {
        AnonymousClass8() {
        }

        @Override // aj.d.b
        public Map<String, String> extract(UserResponse userResponse) {
            if (userResponse != null && userResponse.getUser() != null) {
                return userResponse.getUser().getUserFields();
            }
            return a.d(new HashMap());
        }
    }

    /* renamed from: zendesk.core.ZendeskUserProvider$9  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass9 implements d.b<UserResponse, List<String>> {
        AnonymousClass9() {
        }

        @Override // aj.d.b
        public List<String> extract(UserResponse userResponse) {
            if (userResponse != null && userResponse.getUser() != null) {
                return userResponse.getUser().getTags();
            }
            return a.c(new ArrayList());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ZendeskUserProvider(UserService userService) {
        this.userService = userService;
    }

    @Override // zendesk.core.UserProvider
    public void addTags(List<String> list, f<List<String>> fVar) {
        this.userService.addTags(new UserTagRequest(a.e(list))).f(new d(new AnonymousClass1(fVar, fVar), TAGS_EXTRACTOR));
    }

    @Override // zendesk.core.UserProvider
    public void deleteTags(List<String> list, f<List<String>> fVar) {
        this.userService.deleteTags(g.f(a.e(list))).f(new d(new AnonymousClass2(fVar, fVar), TAGS_EXTRACTOR));
    }

    @Override // zendesk.core.UserProvider
    public void getUser(f<User> fVar) {
        this.userService.getUser().f(new d(new AnonymousClass5(fVar, fVar), USER_EXTRACTOR));
    }

    @Override // zendesk.core.UserProvider
    public void getUserFields(f<List<UserField>> fVar) {
        this.userService.getUserFields().f(new d(new AnonymousClass3(fVar, fVar), FIELDS_EXTRACTOR));
    }

    @Override // zendesk.core.UserProvider
    public void setUserFields(Map<String, String> map, f<Map<String, String>> fVar) {
        this.userService.setUserFields(new UserFieldRequest(map)).f(new d(new AnonymousClass4(fVar, fVar), FIELDS_MAP_EXTRACTOR));
    }
}
