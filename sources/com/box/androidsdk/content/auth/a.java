package com.box.androidsdk.content.auth;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.box.androidsdk.content.auth.c;
import com.box.androidsdk.content.models.BoxUser;
import com.box.androidsdk.content.views.BoxAvatarView;
import com.box.sdk.android.R$id;
import com.box.sdk.android.R$layout;
import java.util.List;
import w2.g;
/* compiled from: AuthenticatedAccountsAdapter.java */
/* loaded from: classes.dex */
public class a extends ArrayAdapter<c.h> {

    /* renamed from: a  reason: collision with root package name */
    private x2.a f9342a;

    /* compiled from: AuthenticatedAccountsAdapter.java */
    /* renamed from: com.box.androidsdk.content.auth.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0153a extends c.h {
    }

    /* compiled from: AuthenticatedAccountsAdapter.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public TextView f9343a;

        /* renamed from: b  reason: collision with root package name */
        public TextView f9344b;

        /* renamed from: c  reason: collision with root package name */
        public BoxAvatarView f9345c;
    }

    public a(Context context, int i10, List<c.h> list) {
        super(context, i10, list);
        this.f9342a = new x2.a(context);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    /* renamed from: a */
    public c.h getItem(int i10) {
        if (i10 == getCount() - 1) {
            return new C0153a();
        }
        return (c.h) super.getItem(i10);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        return super.getCount() + 1;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i10) {
        if (i10 == getCount() - 1) {
            return 1;
        }
        return super.getItemViewType(i10);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        String login;
        if (getItemViewType(i10) == 1) {
            return LayoutInflater.from(getContext()).inflate(R$layout.boxsdk_list_item_new_account, viewGroup, false);
        }
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.boxsdk_list_item_account, viewGroup, false);
        b bVar = (b) inflate.getTag();
        if (bVar == null) {
            bVar = new b();
            bVar.f9343a = (TextView) inflate.findViewById(R$id.box_account_title);
            bVar.f9344b = (TextView) inflate.findViewById(R$id.box_account_description);
            bVar.f9345c = (BoxAvatarView) inflate.findViewById(R$id.box_account_initials);
            inflate.setTag(bVar);
        }
        c.h item = getItem(i10);
        if (item != null && item.getUser() != null) {
            boolean z10 = !g.g(item.getUser().getName());
            BoxUser user = item.getUser();
            if (z10) {
                login = user.getName();
            } else {
                login = user.getLogin();
            }
            bVar.f9343a.setText(login);
            if (z10) {
                bVar.f9344b.setText(item.getUser().getLogin());
            }
            bVar.f9345c.a(item.getUser(), this.f9342a);
        } else if (item != null) {
            w2.b.a("invalid account info", item.toJson());
        }
        return inflate;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }
}
