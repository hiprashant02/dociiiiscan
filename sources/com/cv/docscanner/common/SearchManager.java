package com.cv.docscanner.common;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.widget.SearchView;
import com.cv.docscanner.DocumentSubTypeEnum;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.MoveDocumentsActivity;
import com.cv.docscanner.model.SearchCountAndData;
import com.cv.docscanner.model.SearchResults;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.DocumentCategoryEnum;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.pdfeditor.WEditorActivity;
import g5.e2;
import g5.e7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
/* loaded from: classes2.dex */
public class SearchManager {

    /* renamed from: l  reason: collision with root package name */
    public static final Object f11972l = new Object();

    /* renamed from: a  reason: collision with root package name */
    private SearchView f11973a;

    /* renamed from: b  reason: collision with root package name */
    private com.cv.lufick.common.activity.b f11974b;

    /* renamed from: c  reason: collision with root package name */
    private p4.e f11975c;

    /* renamed from: d  reason: collision with root package name */
    private ug.a f11976d;

    /* renamed from: f  reason: collision with root package name */
    private com.cv.lufick.common.model.q f11978f;

    /* renamed from: h  reason: collision with root package name */
    private c f11980h;

    /* renamed from: i  reason: collision with root package name */
    View f11981i;

    /* renamed from: j  reason: collision with root package name */
    Runnable f11982j;

    /* renamed from: k  reason: collision with root package name */
    Handler f11983k;

    /* renamed from: e  reason: collision with root package name */
    public TYPE f11977e = TYPE.BUCKET_SEARCH;

    /* renamed from: g  reason: collision with root package name */
    public boolean f11979g = false;

    /* loaded from: classes2.dex */
    public enum TYPE {
        BUCKET_SEARCH,
        FOLDER_SEARCH,
        DM_MOVE_COPY_SEARCH,
        IMAGE_SEARCH,
        TRASH_SEARCH
    }

    /* loaded from: classes2.dex */
    class a implements SearchView.m {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f11984a;

        a(boolean z10) {
            this.f11984a = z10;
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean onQueryTextChange(String str) {
            if (!TextUtils.isEmpty(str)) {
                SearchManager.this.r(str.trim(), this.f11984a);
                return false;
            }
            SearchManager.this.k("", true);
            return false;
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean onQueryTextSubmit(String str) {
            SearchManager.this.t();
            return false;
        }
    }

    /* loaded from: classes2.dex */
    class b implements MenuItem.OnActionExpandListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f11986a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f11987b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Menu f11988c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ MenuItem f11989d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ com.cv.lufick.common.activity.b f11990e;

        b(c cVar, boolean z10, Menu menu, MenuItem menuItem, com.cv.lufick.common.activity.b bVar) {
            this.f11986a = cVar;
            this.f11987b = z10;
            this.f11988c = menu;
            this.f11989d = menuItem;
            this.f11990e = bVar;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            SearchManager.this.f11979g = false;
            this.f11986a.c();
            SearchManager.this.h(8, "");
            this.f11990e.invalidateOptionsMenu();
            return true;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            SearchManager.this.f11979g = true;
            this.f11986a.b();
            SearchManager.this.q(8);
            SearchManager.this.k("", this.f11987b);
            e2.s0(this.f11988c, this.f11989d, false);
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public interface c {
        long a();

        void b();

        void c();

        void d(int i10);
    }

    public SearchManager(com.cv.lufick.common.activity.b bVar, View view, Menu menu, ug.a aVar, c cVar, boolean z10) {
        this.f11974b = bVar;
        this.f11976d = aVar;
        this.f11980h = cVar;
        this.f11981i = view;
        MenuItem findItem = menu.findItem(R.id.search_section);
        findItem.setVisible(true);
        SearchView searchView = (SearchView) findItem.getActionView();
        this.f11973a = searchView;
        searchView.setOnQueryTextListener(new a(z10));
        findItem.setOnActionExpandListener(new b(cVar, z10, menu, findItem, bVar));
        View findViewById = this.f11973a.findViewById(R.id.search_close_btn);
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.common.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SearchManager.this.j(view2);
                }
            });
        }
    }

    private void e(ArrayList<com.mikepenz.fastadapter.items.a> arrayList, List<com.mikepenz.fastadapter.items.a> list, String str) {
        if (str != null) {
            com.cv.lufick.common.model.s sVar = new com.cv.lufick.common.model.s();
            sVar.f13978a = str;
            sVar.f13979b = "";
            list.add(sVar);
        }
        list.addAll(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(View view) {
        this.f11973a.setQuery("", true);
        k(null, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ SearchCountAndData l(String str, boolean z10) {
        SearchCountAndData searchCountAndData;
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList;
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList2;
        synchronized (f11972l) {
            searchCountAndData = new SearchCountAndData();
            long a10 = this.f11980h.a();
            int i10 = 0;
            if (this.f11977e == TYPE.IMAGE_SEARCH) {
                if (this.f11978f != null) {
                    searchCountAndData.allItems.addAll(CVDatabaseHandler.c2().u1(new com.cv.lufick.common.db.a(this.f11978f.A(), Boolean.FALSE).a(str)));
                }
            } else {
                com.cv.lufick.common.activity.b bVar = this.f11974b;
                if (bVar instanceof MoveDocumentsActivity) {
                    searchCountAndData.allItems.addAll(CVDatabaseHandler.c2().X0(str, a10));
                    SearchResults A1 = CVDatabaseHandler.c2().A1(str, a10, z10);
                    ArrayList arrayList3 = new ArrayList();
                    Iterator<com.mikepenz.fastadapter.items.a> it2 = A1.docNameMatchedResults.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add((com.cv.lufick.common.model.q) it2.next());
                    }
                    e7.e(arrayList3, ((MoveDocumentsActivity) this.f11974b).f11239k);
                    searchCountAndData.allItems.addAll(arrayList3);
                } else if (bVar instanceof WEditorActivity) {
                    SearchResults A12 = CVDatabaseHandler.c2().A1(str, a10, z10);
                    ArrayList arrayList4 = new ArrayList();
                    Iterator<com.mikepenz.fastadapter.items.a> it3 = A12.docNameMatchedResults.iterator();
                    while (it3.hasNext()) {
                        com.cv.lufick.common.model.q qVar = (com.cv.lufick.common.model.q) it3.next();
                        DocumentCategoryEnum m10 = qVar.m();
                        DocumentCategoryEnum documentCategoryEnum = DocumentCategoryEnum.SCANNED_DOCUMENT_CATEGORY;
                        if ((m10 == documentCategoryEnum && CVDatabaseHandler.c2().s1(qVar.A()).isEmpty()) || (qVar.m() != documentCategoryEnum && qVar.n() != DocumentSubTypeEnum.PDF)) {
                            qVar.f13963p = true;
                        }
                        arrayList4.add(qVar);
                    }
                    searchCountAndData.allItems.addAll(arrayList4);
                } else {
                    ArrayList<com.mikepenz.fastadapter.items.a> X0 = CVDatabaseHandler.c2().X0(str, a10);
                    SearchResults A13 = CVDatabaseHandler.c2().A1(str, a10, z10);
                    ArrayList<com.mikepenz.fastadapter.items.a> arrayList5 = A13.docNameMatchedResults;
                    if (arrayList5 != null && arrayList5.size() > 0) {
                        X0.addAll(A13.docNameMatchedResults);
                        e(X0, searchCountAndData.allItems, q3.e(R.string.documents_and_folder_resut));
                    } else {
                        if (X0.size() > 0) {
                            e(X0, searchCountAndData.allItems, q3.e(R.string.documents_and_folder_resut));
                        }
                        arrayList = A13.pageNameMatchedResults;
                        if (arrayList != null && arrayList.size() > 0) {
                            e(A13.pageNameMatchedResults, searchCountAndData.allItems, q3.e(R.string.page_match_results));
                            i10++;
                        }
                        arrayList2 = A13.ocrMatchedResults;
                        if (arrayList2 != null && arrayList2.size() > 0) {
                            e(A13.ocrMatchedResults, searchCountAndData.allItems, q3.e(R.string.text_matched_results));
                            i10++;
                        }
                    }
                    i10 = 1;
                    arrayList = A13.pageNameMatchedResults;
                    if (arrayList != null) {
                        e(A13.pageNameMatchedResults, searchCountAndData.allItems, q3.e(R.string.page_match_results));
                        i10++;
                    }
                    arrayList2 = A13.ocrMatchedResults;
                    if (arrayList2 != null) {
                        e(A13.ocrMatchedResults, searchCountAndData.allItems, q3.e(R.string.text_matched_results));
                        i10++;
                    }
                }
            }
            r6.c.a(searchCountAndData.allItems);
            searchCountAndData.headerCount = i10;
        }
        return searchCountAndData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object m(m2.e eVar) {
        this.f11976d.E0();
        if (this.f11975c == null) {
            this.f11975c = new p4.e(this);
        }
        this.f11976d.B0(0, this.f11975c);
        if (eVar.j() != null && !eVar.m()) {
            SearchCountAndData searchCountAndData = (SearchCountAndData) eVar.j();
            if (searchCountAndData.allItems.size() != 0 && !TextUtils.isEmpty(this.f11973a.getQuery().toString())) {
                this.f11975c.l(searchCountAndData.getResultCount());
                this.f11976d.notifyItemChanged(0);
                this.f11975c.j();
                h(8, "");
                this.f11976d.C0(searchCountAndData.allItems);
            } else {
                this.f11975c.l(0);
                this.f11976d.notifyItemChanged(0);
                h(0, q3.e(R.string.search_not_found));
                return null;
            }
        } else {
            Toast.makeText(this.f11974b, o6.a.h(eVar.i()), 0).show();
        }
        return null;
    }

    public void f() {
        if (i()) {
            this.f11979g = false;
            h(8, "");
            this.f11980h.c();
            this.f11974b.invalidateOptionsMenu();
        }
    }

    public String g() {
        if (TextUtils.isEmpty(this.f11973a.getQuery())) {
            return "";
        }
        return this.f11973a.getQuery().toString().trim();
    }

    public void h(int i10, String str) {
        View view = this.f11981i;
        if (view != null) {
            view.setVisibility(i10);
        }
    }

    public boolean i() {
        return this.f11979g;
    }

    public void n() {
        p4.e eVar = this.f11975c;
        if (eVar != null) {
            eVar.j();
        }
    }

    public void o(com.cv.lufick.common.model.q qVar) {
        this.f11977e = TYPE.IMAGE_SEARCH;
        this.f11978f = qVar;
    }

    public void p(String str) {
        if (this.f11973a != null && !TextUtils.isEmpty(str)) {
            this.f11973a.setQuery(str, true);
        }
    }

    public void q(int i10) {
        c cVar = this.f11980h;
        if (cVar != null) {
            cVar.d(i10);
        }
    }

    public void r(final String str, final boolean z10) {
        try {
            if (this.f11983k == null) {
                this.f11983k = new Handler(Looper.myLooper());
            }
            Runnable runnable = this.f11982j;
            if (runnable != null) {
                this.f11983k.removeCallbacks(runnable);
            }
            Runnable runnable2 = new Runnable() { // from class: com.cv.docscanner.common.p
                @Override // java.lang.Runnable
                public final void run() {
                    SearchManager.this.k(str, z10);
                }
            };
            this.f11982j = runnable2;
            this.f11983k.postDelayed(runnable2, 800L);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* renamed from: s */
    public void k(final String str, final boolean z10) {
        if (!this.f11979g) {
            return;
        }
        System.currentTimeMillis();
        this.f11976d.E0();
        if (this.f11975c == null) {
            this.f11975c = new p4.e(this);
        }
        this.f11976d.B0(0, this.f11975c);
        if (!TextUtils.isEmpty(str)) {
            m2.e.d(new Callable() { // from class: com.cv.docscanner.common.r
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    SearchCountAndData l10;
                    l10 = SearchManager.this.l(str, z10);
                    return l10;
                }
            }).g(new m2.d() { // from class: com.cv.docscanner.common.s
                @Override // m2.d
                public final Object a(m2.e eVar) {
                    Object m10;
                    m10 = SearchManager.this.m(eVar);
                    return m10;
                }
            }, m2.e.f48664k);
            return;
        }
        this.f11975c.l(0);
        n();
        h(0, q3.e(R.string.search_not_found));
    }

    public void t() {
        SearchView searchView = this.f11973a;
        if (searchView != null && !TextUtils.isEmpty(searchView.getQuery())) {
            CVDatabaseHandler.c2().r2(this.f11973a.getQuery().toString());
            n();
        }
    }
}
