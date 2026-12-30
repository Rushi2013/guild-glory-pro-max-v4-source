package o1;
/* renamed from: o1.l  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class C0603l implements kotlin.jvm.functions.Function1 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5474d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ q1.C0779f f5475e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5476f;

    public /* synthetic */ C0603l(androidx.lifecycle.InterfaceC0260u r2, q1.C0779f r3) {
            r1 = this;
            r0 = 1
            r1.f5474d = r0
            r1.<init>()
            r1.f5476f = r2
            r1.f5475e = r3
            return
    }

    public /* synthetic */ C0603l(q1.C0779f r2, G.InterfaceC0088c0 r3) {
            r1 = this;
            r0 = 0
            r1.f5474d = r0
            r1.<init>()
            r1.f5475e = r2
            r1.f5476f = r3
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r27) {
            r26 = this;
            r0 = r26
            int r1 = r0.f5474d
            switch(r1) {
                case 0: goto L2a;
                default: goto L7;
            }
        L7:
            r1 = r27
            G.I r1 = (G.I) r1
            java.lang.String r2 = "$this$DisposableEffect"
            D1.i.e(r1, r2)
            Y0.f r1 = new Y0.f
            q1.f r2 = r0.f5475e
            r3 = 2
            r1.<init>(r3, r2)
            java.lang.Object r2 = r0.f5476f
            androidx.lifecycle.u r2 = (androidx.lifecycle.InterfaceC0260u) r2
            androidx.lifecycle.p r3 = r2.getLifecycle()
            r3.a(r1)
            m.H r3 = new m.H
            r4 = 4
            r3.<init>(r2, r4, r1)
            return r3
        L2a:
            r1 = r27
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            int r1 = q1.AbstractC0780g.b(r1)
            java.lang.Object r2 = r0.f5476f
            G.c0 r2 = (G.InterfaceC0088c0) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            r2.setValue(r3)
            q1.f r2 = r0.f5475e
            int r1 = q1.AbstractC0780g.b(r1)
            r17 = r1
            q1.i r3 = r2.h()
            r22 = 0
            r25 = 2088959(0x1fdfff, float:2.927255E-39)
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 0
            r24 = 0
            q1.i r3 = q1.C0782i.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r2.l(r3)
            android.content.SharedPreferences r2 = r2.f6373e
            android.content.SharedPreferences$Editor r2 = r2.edit()
            java.lang.String r3 = "selected_count"
            android.content.SharedPreferences$Editor r1 = r2.putInt(r3, r1)
            r1.apply()
            r1.m r1 = r1.C0871m.f7018a
            return r1
    }
}
