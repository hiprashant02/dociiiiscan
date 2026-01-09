package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.MeetingAttendanceReportCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class OnlineMeetingBase extends Entity {
    @a
    @c(alternate = {"AllowAttendeeToEnableCamera"}, value = "allowAttendeeToEnableCamera")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f35365d;
    @a
    @c(alternate = {"AllowAttendeeToEnableMic"}, value = "allowAttendeeToEnableMic")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f35366e;
    @a
    @c(alternate = {"AllowedPresenters"}, value = "allowedPresenters")

    /* renamed from: f  reason: collision with root package name */
    public OnlineMeetingPresenters f35367f;
    @a
    @c(alternate = {"AllowMeetingChat"}, value = "allowMeetingChat")

    /* renamed from: g  reason: collision with root package name */
    public MeetingChatMode f35368g;
    @a
    @c(alternate = {"AllowParticipantsToChangeName"}, value = "allowParticipantsToChangeName")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f35369h;
    @a
    @c(alternate = {"AllowTeamworkReactions"}, value = "allowTeamworkReactions")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f35370i;
    @a
    @c(alternate = {"AudioConferencing"}, value = "audioConferencing")

    /* renamed from: j  reason: collision with root package name */
    public AudioConferencing f35371j;
    @a
    @c(alternate = {"ChatInfo"}, value = "chatInfo")

    /* renamed from: k  reason: collision with root package name */
    public ChatInfo f35372k;
    @a
    @c(alternate = {"IsEntryExitAnnounced"}, value = "isEntryExitAnnounced")

    /* renamed from: l  reason: collision with root package name */
    public Boolean f35373l;
    @a
    @c(alternate = {"JoinInformation"}, value = "joinInformation")

    /* renamed from: m  reason: collision with root package name */
    public ItemBody f35374m;
    @a
    @c(alternate = {"JoinMeetingIdSettings"}, value = "joinMeetingIdSettings")

    /* renamed from: n  reason: collision with root package name */
    public JoinMeetingIdSettings f35375n;
    @a
    @c(alternate = {"JoinWebUrl"}, value = "joinWebUrl")

    /* renamed from: o  reason: collision with root package name */
    public String f35376o;
    @a
    @c(alternate = {"LobbyBypassSettings"}, value = "lobbyBypassSettings")

    /* renamed from: p  reason: collision with root package name */
    public LobbyBypassSettings f35377p;
    @a
    @c(alternate = {"RecordAutomatically"}, value = "recordAutomatically")

    /* renamed from: q  reason: collision with root package name */
    public Boolean f35378q;
    @a
    @c(alternate = {"ShareMeetingChatHistoryDefault"}, value = "shareMeetingChatHistoryDefault")

    /* renamed from: r  reason: collision with root package name */
    public MeetingChatHistoryDefaultMode f35379r;
    @a
    @c(alternate = {"Subject"}, value = "subject")

    /* renamed from: s  reason: collision with root package name */
    public String f35380s;
    @a
    @c(alternate = {"VideoTeleconferenceId"}, value = "videoTeleconferenceId")

    /* renamed from: t  reason: collision with root package name */
    public String f35381t;
    @a
    @c(alternate = {"WatermarkProtection"}, value = "watermarkProtection")

    /* renamed from: u  reason: collision with root package name */
    public WatermarkProtectionValues f35382u;
    @a
    @c(alternate = {"AttendanceReports"}, value = "attendanceReports")

    /* renamed from: v  reason: collision with root package name */
    public MeetingAttendanceReportCollectionPage f35383v;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("attendanceReports")) {
            this.f35383v = (MeetingAttendanceReportCollectionPage) g0Var.b(kVar.s("attendanceReports"), MeetingAttendanceReportCollectionPage.class);
        }
    }
}
