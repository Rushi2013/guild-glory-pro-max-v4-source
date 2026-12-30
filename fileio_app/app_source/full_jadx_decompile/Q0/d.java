package Q0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final android.content.ContextWrapper f2700a;

    /* renamed from: b  reason: collision with root package name */
    public final java.util.ArrayList f2701b;

    /* renamed from: c  reason: collision with root package name */
    public final java.util.ArrayList f2702c;

    /* renamed from: d  reason: collision with root package name */
    public final java.util.ArrayList f2703d;

    /* renamed from: e  reason: collision with root package name */
    public java.lang.CharSequence f2704e;

    /* renamed from: f  reason: collision with root package name */
    public java.lang.CharSequence f2705f;

    /* renamed from: g  reason: collision with root package name */
    public int f2706g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f2707h;

    /* renamed from: i  reason: collision with root package name */
    public java.lang.String f2708i;

    /* renamed from: j  reason: collision with root package name */
    public android.os.Bundle f2709j;

    /* renamed from: k  reason: collision with root package name */
    public final java.lang.String f2710k;

    /* renamed from: l  reason: collision with root package name */
    public final boolean f2711l;

    /* renamed from: m  reason: collision with root package name */
    public final android.app.Notification f2712m;

    /* renamed from: n  reason: collision with root package name */
    public final java.util.ArrayList f2713n;

    public d(android.content.ContextWrapper r5) {
            r4 = this;
            r4.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r4.f2701b = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r4.f2702c = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r4.f2703d = r0
            r0 = 1
            r4.f2707h = r0
            android.app.Notification r1 = new android.app.Notification
            r1.<init>()
            r4.f2712m = r1
            r4.f2700a = r5
            java.lang.String r5 = "develop_by_suresh_engine"
            r4.f2710k = r5
            long r2 = java.lang.System.currentTimeMillis()
            r1.when = r2
            r5 = -1
            r1.audioStreamType = r5
            r5 = 0
            r4.f2706g = r5
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r4.f2713n = r5
            r4.f2711l = r0
            return
    }

    public static java.lang.CharSequence a(java.lang.String r2) {
            if (r2 != 0) goto L3
            return r2
        L3:
            int r0 = r2.length()
            r1 = 5120(0x1400, float:7.175E-42)
            if (r0 <= r1) goto L10
            r0 = 0
            java.lang.CharSequence r2 = r2.subSequence(r0, r1)
        L10:
            return r2
    }
}
