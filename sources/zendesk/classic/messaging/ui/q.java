package zendesk.classic.messaging.ui;

import android.content.Context;
import android.view.View;
import com.squareup.picasso.Picasso;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import zendesk.classic.messaging.MessagingItem;
import zendesk.classic.messaging.R$layout;
import zendesk.classic.messaging.c;
import zendesk.classic.messaging.ui.ActionOptionsView;
import zendesk.classic.messaging.ui.AgentFileCellView;
import zendesk.classic.messaging.ui.AgentImageCellView;
import zendesk.classic.messaging.ui.AgentMessageView;
import zendesk.classic.messaging.ui.ArticlesResponseView;
import zendesk.classic.messaging.ui.SystemMessageView;
import zendesk.classic.messaging.ui.TypingIndicatorView;
import zendesk.classic.messaging.ui.w;
/* compiled from: MessagingCellFactory.java */
/* loaded from: classes5.dex */
public class q {

    /* renamed from: h  reason: collision with root package name */
    static final String f56516h = UUID.randomUUID().toString();

    /* renamed from: i  reason: collision with root package name */
    private static final hp.a f56517i = new hp.a("", "", false);

    /* renamed from: a  reason: collision with root package name */
    private final MessagingCellPropsFactory f56518a;

    /* renamed from: b  reason: collision with root package name */
    private final ip.a f56519b;

    /* renamed from: c  reason: collision with root package name */
    private final hp.i f56520c;

    /* renamed from: d  reason: collision with root package name */
    private final zendesk.classic.messaging.e f56521d;

    /* renamed from: e  reason: collision with root package name */
    private final zendesk.classic.messaging.ui.d f56522e;

    /* renamed from: f  reason: collision with root package name */
    private final zendesk.classic.messaging.ui.b f56523f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f56524g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessagingCellFactory.java */
    /* loaded from: classes5.dex */
    public class a implements x {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ hp.i f56525a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ zendesk.classic.messaging.e f56526b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ MessagingItem.c.a f56527c;

        a(hp.i iVar, zendesk.classic.messaging.e eVar, MessagingItem.c.a aVar) {
            this.f56525a = iVar;
            this.f56526b = eVar;
            this.f56527c = aVar;
        }

        @Override // zendesk.classic.messaging.ui.x
        public void a(Context context) {
            this.f56525a.a(this.f56526b.b(this.f56527c));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessagingCellFactory.java */
    /* loaded from: classes5.dex */
    public class b implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ hp.i f56528a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ zendesk.classic.messaging.e f56529b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c.b f56530c;

        b(hp.i iVar, zendesk.classic.messaging.e eVar, c.b bVar) {
            this.f56528a = iVar;
            this.f56529b = eVar;
            this.f56530c = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f56528a.a(this.f56529b.m(this.f56530c));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessagingCellFactory.java */
    /* loaded from: classes5.dex */
    public class c implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ hp.i f56531a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ zendesk.classic.messaging.e f56532b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ MessagingItem.a f56533c;

        c(hp.i iVar, zendesk.classic.messaging.e eVar, MessagingItem.a aVar) {
            this.f56531a = iVar;
            this.f56532b = eVar;
            this.f56533c = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f56531a.a(this.f56532b.a(this.f56533c));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessagingCellFactory.java */
    /* loaded from: classes5.dex */
    public class d implements z {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ hp.i f56534a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ zendesk.classic.messaging.e f56535b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ MessagingItem.h f56536c;

        d(hp.i iVar, zendesk.classic.messaging.e eVar, MessagingItem.h hVar) {
            this.f56534a = iVar;
            this.f56535b = eVar;
            this.f56536c = hVar;
        }

        @Override // zendesk.classic.messaging.ui.z
        public void a(MessagingItem.g gVar) {
            this.f56534a.a(this.f56535b.e(this.f56536c, gVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessagingCellFactory.java */
    /* loaded from: classes5.dex */
    public static class e implements o {

        /* renamed from: a  reason: collision with root package name */
        private final hp.i f56537a;

        /* renamed from: b  reason: collision with root package name */
        private final MessagingItem.Query f56538b;

        /* renamed from: c  reason: collision with root package name */
        private final zendesk.classic.messaging.e f56539c;

        e(hp.i iVar, MessagingItem.Query query, zendesk.classic.messaging.e eVar) {
            this.f56537a = iVar;
            this.f56538b = query;
            this.f56539c = eVar;
        }

        @Override // zendesk.classic.messaging.ui.o
        public void a(String str) {
            MessagingItem.Query query = this.f56538b;
            if (query instanceof MessagingItem.FileQuery) {
                this.f56537a.a(this.f56539c.j((MessagingItem.FileQuery) query));
            } else {
                this.f56537a.a(this.f56539c.i(query));
            }
        }

        @Override // zendesk.classic.messaging.ui.o
        public void b(String str) {
            this.f56537a.a(this.f56539c.c(this.f56538b));
        }

        @Override // zendesk.classic.messaging.ui.o
        public void delete(String str) {
            this.f56537a.a(this.f56539c.d(this.f56538b));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MessagingCellFactory.java */
    /* loaded from: classes5.dex */
    public static class f extends MessagingItem.i {
        /* synthetic */ f(Date date, String str, hp.a aVar, a aVar2) {
            this(date, str, aVar);
        }

        private f(Date date, String str, hp.a aVar) {
            super(date, str, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(MessagingCellPropsFactory messagingCellPropsFactory, ip.a aVar, hp.i iVar, zendesk.classic.messaging.e eVar, zendesk.classic.messaging.ui.d dVar, zendesk.classic.messaging.ui.b bVar, boolean z10) {
        this.f56518a = messagingCellPropsFactory;
        this.f56519b = aVar;
        this.f56520c = iVar;
        this.f56521d = eVar;
        this.f56522e = dVar;
        this.f56523f = bVar;
        this.f56524g = z10;
    }

    private static p<ActionOptionsView.b, ActionOptionsView> a(MessagingItem.b bVar, s sVar, hp.i iVar, zendesk.classic.messaging.e eVar, zendesk.classic.messaging.ui.b bVar2, zendesk.classic.messaging.ui.d dVar) {
        ArrayList arrayList = new ArrayList();
        for (MessagingItem.a aVar : bVar.d()) {
            arrayList.add(new ActionOptionsView.a(aVar.a(), new c(iVar, eVar, aVar)));
        }
        return new p<>(bVar.b(), new ActionOptionsView.b(bVar.e(), bVar.c().b(), bVar.c().e(), sVar, arrayList, true, bVar2.a(bVar.c()), dVar), R$layout.zui_cell_action_options, ActionOptionsView.class);
    }

    private static p<ActionOptionsView.b, ActionOptionsView> b(MessagingItem.m mVar, s sVar, hp.i iVar, zendesk.classic.messaging.e eVar, zendesk.classic.messaging.ui.b bVar, zendesk.classic.messaging.ui.d dVar) {
        ArrayList arrayList = new ArrayList();
        for (c.b bVar2 : mVar.d()) {
            arrayList.add(new ActionOptionsView.a(bVar2.a(), new b(iVar, eVar, bVar2)));
        }
        return new p<>(mVar.b(), new ActionOptionsView.b(mVar.e(), mVar.c().b(), mVar.c().e(), sVar, arrayList, mVar.f(), bVar.a(mVar.c()), dVar), R$layout.zui_cell_action_options, ActionOptionsView.class);
    }

    private static p<AgentFileCellView.b, AgentFileCellView> c(MessagingItem.d dVar, s sVar, zendesk.classic.messaging.ui.b bVar, zendesk.classic.messaging.ui.d dVar2) {
        dVar.d();
        return new p<>(dVar.b(), new AgentFileCellView.b(null, sVar, dVar.c().b(), dVar.c().e(), bVar.a(dVar.c()), dVar2), R$layout.zui_cell_agent_file_view, AgentFileCellView.class);
    }

    private static p<AgentImageCellView.b, AgentImageCellView> d(MessagingItem.f fVar, s sVar, Picasso picasso, zendesk.classic.messaging.ui.b bVar, zendesk.classic.messaging.ui.d dVar) {
        fVar.d();
        return new p<>(fVar.b(), new AgentImageCellView.b(picasso, sVar, null, fVar.c().b(), fVar.c().e(), bVar.a(fVar.c()), dVar), R$layout.zui_cell_agent_image_view, AgentImageCellView.class);
    }

    private static ArticlesResponseView.b e(MessagingItem.c.a aVar, hp.i iVar, zendesk.classic.messaging.e eVar) {
        return new ArticlesResponseView.b(aVar.b(), aVar.a(), new a(iVar, eVar, aVar));
    }

    private static List<ArticlesResponseView.b> f(List<MessagingItem.c.a> list, hp.i iVar, zendesk.classic.messaging.e eVar) {
        ArrayList arrayList = new ArrayList(list.size());
        for (MessagingItem.c.a aVar : list) {
            arrayList.add(e(aVar, iVar, eVar));
        }
        return arrayList;
    }

    private static p<ArticlesResponseView.c, ArticlesResponseView> g(MessagingItem.c cVar, s sVar, hp.i iVar, zendesk.classic.messaging.e eVar, zendesk.classic.messaging.ui.b bVar, zendesk.classic.messaging.ui.d dVar) {
        return new p<>(cVar.b(), new ArticlesResponseView.c(cVar.c().b(), cVar.c().e(), sVar, f(cVar.d(), iVar, eVar), bVar.a(cVar.c()), dVar), R$layout.zui_cell_articles_response, ArticlesResponseView.class);
    }

    private static p h(MessagingItem messagingItem, s sVar, Picasso picasso, hp.c cVar, zendesk.classic.messaging.ui.d dVar, zendesk.classic.messaging.ui.b bVar, hp.i iVar, zendesk.classic.messaging.e eVar, boolean z10) {
        if (messagingItem instanceof MessagingItem.Query) {
            return m(messagingItem, sVar, picasso, cVar, iVar, eVar);
        }
        if (messagingItem instanceof MessagingItem.i) {
            return n((MessagingItem.i) messagingItem, sVar, picasso, iVar, eVar, dVar, bVar);
        }
        if (messagingItem instanceof MessagingItem.h) {
            return o((MessagingItem.h) messagingItem, sVar, iVar, eVar, z10);
        }
        if (messagingItem instanceof MessagingItem.j) {
            return p((MessagingItem.j) messagingItem, sVar);
        }
        return null;
    }

    private static p<h, EndUserFileCellView> j(MessagingItem.FileQuery fileQuery, s sVar, hp.c cVar, hp.i iVar, zendesk.classic.messaging.e eVar) {
        String b10 = fileQuery.b();
        MessagingItem.Query.Status c10 = fileQuery.c();
        e eVar2 = new e(iVar, fileQuery, eVar);
        fileQuery.d();
        return new p<>(fileQuery.b(), new h(b10, sVar, c10, eVar2, null, fileQuery.e(), cVar), R$layout.zui_cell_end_user_file_view, EndUserFileCellView.class);
    }

    private static p<i, EndUserImageCellView> k(MessagingItem.e eVar, s sVar, Picasso picasso, hp.c cVar, hp.i iVar, zendesk.classic.messaging.e eVar2) {
        String b10 = eVar.b();
        MessagingItem.Query.Status c10 = eVar.c();
        e eVar3 = new e(iVar, eVar, eVar2);
        eVar.d();
        return new p<>(eVar.b(), new i(b10, sVar, c10, eVar3, null, eVar.e(), cVar, picasso), R$layout.zui_cell_end_user_image_view, EndUserImageCellView.class);
    }

    private static p<i, EndUserImageCellView> l(MessagingItem.e eVar, s sVar, Picasso picasso, hp.c cVar, hp.i iVar, zendesk.classic.messaging.e eVar2) {
        return k(eVar, sVar, picasso, cVar, iVar, eVar2);
    }

    private static p m(MessagingItem messagingItem, s sVar, Picasso picasso, hp.c cVar, hp.i iVar, zendesk.classic.messaging.e eVar) {
        if (messagingItem instanceof MessagingItem.k) {
            return q((MessagingItem.k) messagingItem, sVar, iVar, eVar);
        }
        if (messagingItem instanceof MessagingItem.e) {
            return l((MessagingItem.e) messagingItem, sVar, picasso, cVar, iVar, eVar);
        }
        if (messagingItem instanceof MessagingItem.FileQuery) {
            return j((MessagingItem.FileQuery) messagingItem, sVar, cVar, iVar, eVar);
        }
        return null;
    }

    private static p n(MessagingItem.i iVar, s sVar, Picasso picasso, hp.i iVar2, zendesk.classic.messaging.e eVar, zendesk.classic.messaging.ui.d dVar, zendesk.classic.messaging.ui.b bVar) {
        if (iVar instanceof MessagingItem.c) {
            return g((MessagingItem.c) iVar, sVar, iVar2, eVar, bVar, dVar);
        }
        if (iVar instanceof MessagingItem.m) {
            return b((MessagingItem.m) iVar, sVar, iVar2, eVar, bVar, dVar);
        }
        if (iVar instanceof MessagingItem.b) {
            return a((MessagingItem.b) iVar, sVar, iVar2, eVar, bVar, dVar);
        }
        if (iVar instanceof MessagingItem.f) {
            return d((MessagingItem.f) iVar, sVar, picasso, bVar, dVar);
        }
        if (iVar instanceof MessagingItem.d) {
            return c((MessagingItem.d) iVar, sVar, bVar, dVar);
        }
        if (iVar instanceof f) {
            return s((f) iVar, sVar, dVar, bVar);
        }
        if (iVar instanceof MessagingItem.l) {
            return r((MessagingItem.l) iVar, sVar, dVar, bVar);
        }
        return null;
    }

    private static p<b0, ?> o(MessagingItem.h hVar, s sVar, hp.i iVar, zendesk.classic.messaging.e eVar, boolean z10) {
        b0 b0Var = new b0(hVar.c(), new d(iVar, eVar, hVar), sVar);
        if (z10) {
            return new p<>(hVar.b(), b0Var, R$layout.zui_cell_response_options_stacked, StackedResponseOptionsView.class);
        }
        return new p<>(hVar.b(), b0Var, R$layout.zui_cell_response_options, ResponseOptionsView.class);
    }

    private static p<SystemMessageView.a, SystemMessageView> p(MessagingItem.j jVar, s sVar) {
        return new p<>(jVar.b(), new SystemMessageView.a(sVar, jVar.c()), R$layout.zui_cell_system_message, SystemMessageView.class);
    }

    private static p<j, EndUserMessageView> q(MessagingItem.k kVar, s sVar, hp.i iVar, zendesk.classic.messaging.e eVar) {
        return new p<>(kVar.b(), new j(kVar.b(), sVar, kVar.c(), new e(iVar, kVar, eVar), kVar.d()), R$layout.zui_cell_end_user_message, EndUserMessageView.class);
    }

    private static p<AgentMessageView.a, AgentMessageView> r(MessagingItem.l lVar, s sVar, zendesk.classic.messaging.ui.d dVar, zendesk.classic.messaging.ui.b bVar) {
        return new p<>(lVar.b(), new AgentMessageView.a(sVar, lVar.d(), lVar.c().b(), lVar.c().e(), bVar.a(lVar.c()), dVar), R$layout.zui_cell_agent_message_view, AgentMessageView.class);
    }

    private static p<TypingIndicatorView.b, TypingIndicatorView> s(f fVar, s sVar, zendesk.classic.messaging.ui.d dVar, zendesk.classic.messaging.ui.b bVar) {
        return new p<>(f56516h, new TypingIndicatorView.b(sVar, fVar.c().b(), fVar.c().e(), bVar.a(fVar.c()), dVar), R$layout.zui_cell_typing_indicator, TypingIndicatorView.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<p> i(List<MessagingItem> list, w.c cVar, Picasso picasso, hp.c cVar2) {
        hp.a aVar;
        if (list == null) {
            return Collections.emptyList();
        }
        List<MessagingItem> c10 = bj.a.c(list);
        if (cVar != null && cVar.b()) {
            if (cVar.a() != null) {
                aVar = cVar.a();
            } else {
                aVar = f56517i;
            }
            c10.add(new f(this.f56519b.a(), f56516h, aVar, null));
        }
        List<s> d10 = this.f56518a.d(c10);
        ArrayList arrayList = new ArrayList(c10.size());
        for (int i10 = 0; i10 < c10.size(); i10++) {
            p h10 = h(c10.get(i10), d10.get(i10), picasso, cVar2, this.f56522e, this.f56523f, this.f56520c, this.f56521d, this.f56524g);
            if (h10 != null) {
                arrayList.add(h10);
            }
        }
        return arrayList;
    }
}
