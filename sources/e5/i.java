package e5;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.box.androidsdk.content.models.BoxItem;
import com.box.androidsdk.content.models.BoxUploadSessionPart;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.helpvideolibrary.YoutubeVideoListActivity;
import com.ironsource.b9;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONObject;
import sg.m;
/* compiled from: HelpVideoFragment.java */
/* loaded from: classes2.dex */
public class i extends Fragment implements xg.d {

    /* renamed from: a */
    ug.a f41877a;

    /* renamed from: b */
    public SwipeRefreshLayout f41878b;

    /* renamed from: c */
    RecyclerView f41879c;

    /* renamed from: d */
    TextView f41880d;

    /* renamed from: e */
    ArrayList<f8.a> f41881e = new ArrayList<>();

    /* compiled from: HelpVideoFragment.java */
    /* loaded from: classes2.dex */
    class a implements m.a<f8.a> {
        a() {
            i.this = r1;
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

    /* compiled from: HelpVideoFragment.java */
    /* loaded from: classes2.dex */
    class b implements xg.h<f8.a> {
        b() {
            i.this = r1;
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<f8.a> cVar, f8.a aVar, int i10) {
            e8.b.a(i.this.getContext(), aVar.f42540a.getId());
            return false;
        }
    }

    /* compiled from: HelpVideoFragment.java */
    /* loaded from: classes2.dex */
    class c implements SwipeRefreshLayout.j {
        c() {
            i.this = r1;
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
        public void onRefresh() {
            i.this.u("PLvLXTqZIUm5edWCjB00PvyvdEazd3ck1V");
        }
    }

    /* compiled from: HelpVideoFragment.java */
    /* loaded from: classes2.dex */
    public class d implements Callback {
        d() {
            i.this = r1;
        }

        public /* synthetic */ void c() {
            i iVar = i.this;
            if (iVar.f41878b != null) {
                iVar.t(iVar.f41881e.size());
                i.this.f41877a.E0();
                i iVar2 = i.this;
                iVar2.f41877a.C0(iVar2.f41881e);
                i.this.f41878b.setRefreshing(false);
            }
        }

        public /* synthetic */ void d(String str) {
            i.this.w();
            SwipeRefreshLayout swipeRefreshLayout = i.this.f41878b;
            if (swipeRefreshLayout != null) {
                swipeRefreshLayout.setRefreshing(false);
            }
            Toast.makeText(i.this.getContext(), str, 0).show();
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            try {
                SwipeRefreshLayout swipeRefreshLayout = i.this.f41878b;
                if (swipeRefreshLayout != null) {
                    swipeRefreshLayout.setRefreshing(false);
                }
                i.this.w();
            } catch (Exception unused) {
            }
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            try {
                if (response.isSuccessful()) {
                    JSONArray jSONArray = new JSONObject(response.body().string()).getJSONArray("items");
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i10).getJSONObject("snippet");
                        i.this.f41881e.add(new f8.a(new g8.a(jSONObject.getJSONObject("resourceId").getString("videoId"), jSONObject.getString(b9.h.D0), jSONObject.getString(BoxItem.FIELD_DESCRIPTION), jSONObject.getJSONObject("thumbnails").getJSONObject("high").getString("url"))));
                    }
                    i.this.getActivity().runOnUiThread(new j(this));
                    return;
                }
                throw new IOException("Unexpected code " + response);
            } catch (Exception e10) {
                try {
                    i.this.getActivity().runOnUiThread(new k(this, o6.a.h(e10)));
                } catch (Exception unused) {
                }
            }
        }
    }

    public void t(int i10) {
        if (i10 > 0) {
            this.f41879c.setVisibility(0);
            this.f41880d.setVisibility(8);
            return;
        }
        this.f41879c.setVisibility(8);
        this.f41880d.setVisibility(0);
    }

    public void u(String str) {
        String x10 = e0.x();
        HttpUrl.Builder newBuilder = HttpUrl.parse("https://www.googleapis.com/youtube/v3/playlistItems").newBuilder();
        newBuilder.addQueryParameter(BoxUploadSessionPart.FIELD_PART, "id, snippet");
        newBuilder.addQueryParameter("playlistId", str);
        newBuilder.addQueryParameter(b9.h.W, x10);
        newBuilder.addQueryParameter("maxResults", "50");
        e8.a.a().newCall(new Request.Builder().url(newBuilder.build()).get().build()).enqueue(new d());
    }

    @Override // xg.d
    public void g(CharSequence charSequence, List list) {
        if (list != null) {
            t(list.size());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        GridLayoutManager gridLayoutManager;
        View inflate = layoutInflater.inflate(R.layout.help_video_fragment_layout, (ViewGroup) null);
        this.f41879c = (RecyclerView) inflate.findViewById(R.id.video_list_view);
        this.f41880d = (TextView) inflate.findViewById(R.id.emptyView);
        this.f41877a = new ug.a();
        u("PLvLXTqZIUm5edWCjB00PvyvdEazd3ck1V");
        this.f41879c.setAdapter(this.f41877a);
        if (!w4.e1() && !e0.O()) {
            gridLayoutManager = new GridLayoutManager(getContext(), 2);
        } else {
            gridLayoutManager = new GridLayoutManager(getContext(), YoutubeVideoListActivity.N(getContext()));
        }
        this.f41879c.setLayoutManager(gridLayoutManager);
        this.f41877a.L0().c(this);
        this.f41877a.L0().b(new a());
        this.f41877a.q0(new b());
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) inflate.findViewById(R.id.swipeRefreshLayout);
        this.f41878b = swipeRefreshLayout;
        swipeRefreshLayout.setRefreshing(true);
        this.f41878b.setOnRefreshListener(new c());
        return inflate;
    }

    public void s(String str) {
        this.f41877a.F0(str);
    }

    public void v() {
        if (this.f41881e.size() > 0) {
            this.f41879c.setVisibility(0);
            this.f41880d.setVisibility(8);
            ug.a aVar = this.f41877a;
            if (aVar != null) {
                aVar.E0();
                this.f41877a.C0(this.f41881e);
                this.f41877a.T();
            }
        }
    }

    public void w() {
        ug.a aVar;
        if (this.f41880d != null && (aVar = this.f41877a) != null && aVar.H0() > 0) {
            this.f41880d.setVisibility(8);
            return;
        }
        TextView textView = this.f41880d;
        if (textView != null) {
            textView.setVisibility(0);
        }
    }

    @Override // xg.d
    public void A() {
    }
}
