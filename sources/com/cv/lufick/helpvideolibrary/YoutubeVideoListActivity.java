package com.cv.lufick.helpvideolibrary;

import android.content.Context;
import android.os.Bundle;
import android.view.Menu;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.box.androidsdk.content.models.BoxItem;
import com.box.androidsdk.content.models.BoxUploadSessionPart;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.ironsource.b9;
import java.io.IOException;
import java.util.ArrayList;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONObject;
import sg.m;
import xg.h;
/* loaded from: classes2.dex */
public class YoutubeVideoListActivity extends com.cv.lufick.common.activity.b {

    /* renamed from: a  reason: collision with root package name */
    tg.a f14944a;

    /* renamed from: b  reason: collision with root package name */
    SwipeRefreshLayout f14945b;

    /* renamed from: c  reason: collision with root package name */
    TextView f14946c;

    /* renamed from: d  reason: collision with root package name */
    SearchView f14947d;

    /* loaded from: classes2.dex */
    class a implements m.a<f8.a> {
        a() {
        }

        @Override // sg.m.a
        /* renamed from: b */
        public boolean a(f8.a aVar, CharSequence charSequence) {
            if (!w4.s(aVar.f42540a.c(), String.valueOf(charSequence)) && !w4.s(aVar.f42540a.a(), String.valueOf(charSequence))) {
                return false;
            }
            return true;
        }
    }

    /* loaded from: classes2.dex */
    class b implements h<f8.a> {
        b() {
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<f8.a> cVar, f8.a aVar, int i10) {
            e8.b.a(YoutubeVideoListActivity.this, aVar.f42540a.getId());
            return false;
        }
    }

    /* loaded from: classes2.dex */
    class c implements SwipeRefreshLayout.j {
        c() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
        public void onRefresh() {
            YoutubeVideoListActivity.this.O("PLvLXTqZIUm5etwIy3SMYUUi0kcxHilvPn");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            YoutubeVideoListActivity.this.finish();
        }
    }

    /* loaded from: classes2.dex */
    class e implements SearchView.m {
        e() {
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean onQueryTextChange(String str) {
            YoutubeVideoListActivity.this.f14944a.w(str);
            return true;
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean onQueryTextSubmit(String str) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class f implements Callback {

        /* loaded from: classes2.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ ArrayList f14954a;

            a(ArrayList arrayList) {
                this.f14954a = arrayList;
            }

            @Override // java.lang.Runnable
            public void run() {
                YoutubeVideoListActivity youtubeVideoListActivity = YoutubeVideoListActivity.this;
                if (youtubeVideoListActivity.f14945b != null) {
                    youtubeVideoListActivity.f14944a.clear();
                    YoutubeVideoListActivity.this.f14944a.r(this.f14954a);
                    YoutubeVideoListActivity.this.f14945b.setRefreshing(false);
                    YoutubeVideoListActivity.this.Q();
                }
            }
        }

        /* loaded from: classes2.dex */
        class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ String f14956a;

            b(String str) {
                this.f14956a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                YoutubeVideoListActivity.this.Q();
                SwipeRefreshLayout swipeRefreshLayout = YoutubeVideoListActivity.this.f14945b;
                if (swipeRefreshLayout != null) {
                    swipeRefreshLayout.setRefreshing(false);
                }
                Toast.makeText(YoutubeVideoListActivity.this, this.f14956a, 0).show();
            }
        }

        f() {
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            try {
                SwipeRefreshLayout swipeRefreshLayout = YoutubeVideoListActivity.this.f14945b;
                if (swipeRefreshLayout != null) {
                    swipeRefreshLayout.setRefreshing(false);
                }
                YoutubeVideoListActivity.this.Q();
            } catch (Exception unused) {
            }
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            try {
                if (response.isSuccessful()) {
                    String string = response.body().string();
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArray = new JSONObject(string).getJSONArray("items");
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i10).getJSONObject("snippet");
                        arrayList.add(new f8.a(new g8.a(jSONObject.getJSONObject("resourceId").getString("videoId"), jSONObject.getString(b9.h.D0), jSONObject.getString(BoxItem.FIELD_DESCRIPTION), jSONObject.getJSONObject("thumbnails").getJSONObject("high").getString("url"))));
                    }
                    YoutubeVideoListActivity.this.runOnUiThread(new a(arrayList));
                    return;
                }
                throw new IOException("Unexpected code " + response);
            } catch (Exception e10) {
                try {
                    YoutubeVideoListActivity.this.runOnUiThread(new b(o6.a.h(e10)));
                } catch (Exception unused) {
                }
            }
        }
    }

    public static int N(Context context) {
        int i10;
        try {
            i10 = h6.a.n(sh.a.f(context)) / 300;
        } catch (Exception e10) {
            o6.a.h(e10);
            i10 = 0;
        }
        return Math.max(i10, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(String str) {
        String x10 = e0.x();
        HttpUrl.Builder newBuilder = HttpUrl.parse("https://www.googleapis.com/youtube/v3/playlistItems").newBuilder();
        newBuilder.addQueryParameter(BoxUploadSessionPart.FIELD_PART, "id, snippet");
        newBuilder.addQueryParameter("playlistId", str);
        newBuilder.addQueryParameter(b9.h.W, x10);
        newBuilder.addQueryParameter("maxResults", "50");
        e8.a.a().newCall(new Request.Builder().url(newBuilder.build()).get().build()).enqueue(new f());
    }

    private void P() {
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        toolbar.setTitle(R.string.help);
        setSupportActionBar(toolbar);
        toolbar.setTitle(R.string.help);
        toolbar.setNavigationOnClickListener(new d());
    }

    public void Q() {
        tg.a aVar;
        if (this.f14946c != null && (aVar = this.f14944a) != null && aVar.f() > 0) {
            this.f14946c.setVisibility(8);
            return;
        }
        TextView textView = this.f14946c;
        if (textView != null) {
            textView.setVisibility(0);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        SearchView searchView = this.f14947d;
        if (searchView != null && !searchView.isIconified()) {
            this.f14947d.onActionViewCollapsed();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        GridLayoutManager gridLayoutManager;
        super.onCreate(bundle);
        setContentView(R.layout.activity_youtube_video_list);
        P();
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.video_list_view);
        this.f14946c = (TextView) findViewById(R.id.emptyView);
        O("PLvLXTqZIUm5etwIy3SMYUUi0kcxHilvPn");
        tg.a aVar = new tg.a();
        this.f14944a = aVar;
        sg.b l02 = sg.b.l0(aVar);
        recyclerView.setAdapter(l02);
        if (!w4.e1() && !e0.O()) {
            gridLayoutManager = new GridLayoutManager(this, 2);
        } else {
            gridLayoutManager = new GridLayoutManager(this, N(this));
        }
        recyclerView.setLayoutManager(gridLayoutManager);
        this.f14944a.z().b(new a());
        l02.q0(new b());
        Q();
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) findViewById(R.id.swipeRefreshLayout);
        this.f14945b = swipeRefreshLayout;
        swipeRefreshLayout.setRefreshing(true);
        this.f14945b.setOnRefreshListener(new c());
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        ih.b.a(getMenuInflater(), this, R.menu.search_menu, menu);
        SearchView searchView = (SearchView) menu.findItem(R.id.action_search).getActionView();
        this.f14947d = searchView;
        searchView.setQueryHint(q3.e(R.string.search));
        this.f14947d.setOnQueryTextListener(new e());
        return super.onCreateOptionsMenu(menu);
    }
}
