package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.Executor;
/* compiled from: SharedPreferencesQueue.java */
/* loaded from: classes2.dex */
public final class u0 {

    /* renamed from: a */
    private final SharedPreferences f19633a;

    /* renamed from: b */
    private final String f19634b;

    /* renamed from: c */
    private final String f19635c;

    /* renamed from: e */
    private final Executor f19637e;

    /* renamed from: d */
    final ArrayDeque<String> f19636d = new ArrayDeque<>();

    /* renamed from: f */
    private boolean f19638f = false;

    private u0(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        this.f19633a = sharedPreferences;
        this.f19634b = str;
        this.f19635c = str2;
        this.f19637e = executor;
    }

    private boolean c(boolean z10) {
        if (z10 && !this.f19638f) {
            j();
        }
        return z10;
    }

    public static u0 d(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        u0 u0Var = new u0(sharedPreferences, str, str2, executor);
        u0Var.e();
        return u0Var;
    }

    private void e() {
        synchronized (this.f19636d) {
            this.f19636d.clear();
            String string = this.f19633a.getString(this.f19634b, "");
            if (!TextUtils.isEmpty(string) && string.contains(this.f19635c)) {
                String[] split = string.split(this.f19635c, -1);
                if (split.length == 0) {
                    Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                }
                for (String str : split) {
                    if (!TextUtils.isEmpty(str)) {
                        this.f19636d.add(str);
                    }
                }
            }
        }
    }

    public void i() {
        synchronized (this.f19636d) {
            this.f19633a.edit().putString(this.f19634b, h()).commit();
        }
    }

    private void j() {
        this.f19637e.execute(new t0(this));
    }

    public boolean b(String str) {
        boolean c10;
        if (!TextUtils.isEmpty(str) && !str.contains(this.f19635c)) {
            synchronized (this.f19636d) {
                c10 = c(this.f19636d.add(str));
            }
            return c10;
        }
        return false;
    }

    public String f() {
        String peek;
        synchronized (this.f19636d) {
            peek = this.f19636d.peek();
        }
        return peek;
    }

    public boolean g(Object obj) {
        boolean c10;
        synchronized (this.f19636d) {
            c10 = c(this.f19636d.remove(obj));
        }
        return c10;
    }

    public String h() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it2 = this.f19636d.iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next());
            sb2.append(this.f19635c);
        }
        return sb2.toString();
    }
}
