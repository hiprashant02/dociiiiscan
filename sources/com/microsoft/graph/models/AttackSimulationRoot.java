package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.AttackSimulationOperationCollectionPage;
import com.microsoft.graph.requests.EndUserNotificationCollectionPage;
import com.microsoft.graph.requests.LandingPageCollectionPage;
import com.microsoft.graph.requests.LoginPageCollectionPage;
import com.microsoft.graph.requests.PayloadCollectionPage;
import com.microsoft.graph.requests.SimulationAutomationCollectionPage;
import com.microsoft.graph.requests.SimulationCollectionPage;
import com.microsoft.graph.requests.TrainingCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AttackSimulationRoot extends Entity {
    @a
    @c(alternate = {"EndUserNotifications"}, value = "endUserNotifications")

    /* renamed from: d  reason: collision with root package name */
    public EndUserNotificationCollectionPage f31478d;
    @a
    @c(alternate = {"LandingPages"}, value = "landingPages")

    /* renamed from: e  reason: collision with root package name */
    public LandingPageCollectionPage f31479e;
    @a
    @c(alternate = {"LoginPages"}, value = "loginPages")

    /* renamed from: f  reason: collision with root package name */
    public LoginPageCollectionPage f31480f;
    @a
    @c(alternate = {"Operations"}, value = "operations")

    /* renamed from: g  reason: collision with root package name */
    public AttackSimulationOperationCollectionPage f31481g;
    @a
    @c(alternate = {"Payloads"}, value = "payloads")

    /* renamed from: h  reason: collision with root package name */
    public PayloadCollectionPage f31482h;
    @a
    @c(alternate = {"SimulationAutomations"}, value = "simulationAutomations")

    /* renamed from: i  reason: collision with root package name */
    public SimulationAutomationCollectionPage f31483i;
    @a
    @c(alternate = {"Simulations"}, value = "simulations")

    /* renamed from: j  reason: collision with root package name */
    public SimulationCollectionPage f31484j;
    @a
    @c(alternate = {"Trainings"}, value = "trainings")

    /* renamed from: k  reason: collision with root package name */
    public TrainingCollectionPage f31485k;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("endUserNotifications")) {
            this.f31478d = (EndUserNotificationCollectionPage) g0Var.b(kVar.s("endUserNotifications"), EndUserNotificationCollectionPage.class);
        }
        if (kVar.v("landingPages")) {
            this.f31479e = (LandingPageCollectionPage) g0Var.b(kVar.s("landingPages"), LandingPageCollectionPage.class);
        }
        if (kVar.v("loginPages")) {
            this.f31480f = (LoginPageCollectionPage) g0Var.b(kVar.s("loginPages"), LoginPageCollectionPage.class);
        }
        if (kVar.v("operations")) {
            this.f31481g = (AttackSimulationOperationCollectionPage) g0Var.b(kVar.s("operations"), AttackSimulationOperationCollectionPage.class);
        }
        if (kVar.v("payloads")) {
            this.f31482h = (PayloadCollectionPage) g0Var.b(kVar.s("payloads"), PayloadCollectionPage.class);
        }
        if (kVar.v("simulationAutomations")) {
            this.f31483i = (SimulationAutomationCollectionPage) g0Var.b(kVar.s("simulationAutomations"), SimulationAutomationCollectionPage.class);
        }
        if (kVar.v("simulations")) {
            this.f31484j = (SimulationCollectionPage) g0Var.b(kVar.s("simulations"), SimulationCollectionPage.class);
        }
        if (kVar.v("trainings")) {
            this.f31485k = (TrainingCollectionPage) g0Var.b(kVar.s("trainings"), TrainingCollectionPage.class);
        }
    }
}
