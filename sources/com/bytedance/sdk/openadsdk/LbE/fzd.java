package com.bytedance.sdk.openadsdk.LbE;
/* loaded from: classes.dex */
public class fzd {
    public static String Ry() {
        return "CREATE TABLE IF NOT EXISTS logstats (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , encrypt INTEGER default 0 , retry INTEGER default 0)";
    }

    public static String tU() {
        return "ALTER TABLE logstats ADD COLUMN encrypt INTEGER default 0";
    }
}
