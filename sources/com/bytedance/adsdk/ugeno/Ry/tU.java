package com.bytedance.adsdk.ugeno.Ry;

import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU {
    private String ISU;
    private Ry KN;
    private String LbE;
    private long QlQ;
    private Map<String, TreeMap<Float, String>> Ry;
    private JSONObject jC;
    private long tU;
    private int zJ;

    /* loaded from: classes.dex */
    public static class Ry {
        public String Ry;
        public String tU;
    }

    public Ry ISU() {
        return this.KN;
    }

    public long KN() {
        return this.QlQ;
    }

    public int LbE() {
        return this.zJ;
    }

    public String QlQ() {
        return this.LbE;
    }

    public JSONObject Ry() {
        return this.jC;
    }

    public String jC() {
        return this.ISU;
    }

    public Map<String, TreeMap<Float, String>> tU() {
        return this.Ry;
    }

    public String toString() {
        return "AnimationModel{mKeyFramesMap=" + this.Ry + ", mDuration=" + this.tU + ", mPlayCount=" + this.zJ + ", mPlayDirection=" + this.LbE + ", mDelay=" + this.QlQ + ", mTransformOrigin='" + this.KN + "', mTimingFunction='" + this.ISU + "'}";
    }

    public long zJ() {
        return this.tU;
    }

    public void Ry(JSONObject jSONObject) {
        this.jC = jSONObject;
    }

    public void tU(long j10) {
        this.QlQ = j10;
    }

    public void Ry(Map<String, TreeMap<Float, String>> map) {
        this.Ry = map;
    }

    public void tU(String str) {
        this.ISU = str;
    }

    public void Ry(long j10) {
        this.tU = j10;
    }

    public void Ry(int i10) {
        this.zJ = i10;
    }

    public void Ry(String str) {
        this.LbE = str;
    }

    public void Ry(Ry ry) {
        this.KN = ry;
    }
}
