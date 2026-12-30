package q1;
/* renamed from: q1.e  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0778e extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f6369h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ q1.C0779f f6370i;

    public C0778e(q1.C0779f r1, v1.d r2) {
            r0 = this;
            r0.f6370i = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r2, v1.d r3) {
            r1 = this;
            q1.e r2 = new q1.e
            q1.f r0 = r1.f6370i
            r2.<init>(r0, r3)
            return r2
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r9) {
            r8 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r8.f6369h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r9)
            goto L23
        Ld:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L15:
            Y.d.o0(r9)
        L18:
            r8.f6369h = r2
            r3 = 1500(0x5dc, double:7.41E-321)
            java.lang.Object r9 = M1.AbstractC0157x.e(r3, r8)
            if (r9 != r0) goto L23
            return r0
        L23:
            boolean r9 = p1.AbstractC0718r.g()
            q1.f r1 = r8.f6370i
            if (r9 == 0) goto L12f
            boolean r9 = p1.AbstractC0718r.j()
            if (r9 != 0) goto L33
            goto L12f
        L33:
            r1.k()
            boolean r9 = p1.AbstractC0718r.g()
            if (r9 != 0) goto L41
            r1.g()
            goto L132
        L41:
            q1.i r9 = r1.h()
            java.lang.Double r9 = r9.f6406h
            if (r9 == 0) goto L5c
            double r3 = r9.doubleValue()
            int r9 = F1.a.Z(r3)
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r9)
            java.lang.String r9 = r3.toString()
            if (r9 != 0) goto L5e
        L5c:
            java.lang.String r9 = "—"
        L5e:
            p1.g r3 = com.guild.glory.updated.dbs3.engine.BotService.Companion
            q1.i r4 = r1.h()
            boolean r4 = r4.f6401c
            if (r4 == 0) goto L79
            q1.i r9 = r1.h()
            java.lang.String r9 = r9.f6417s
            java.lang.String r9 = q1.AbstractC0780g.a(r9)
            java.lang.String r4 = " · finishing live matches…"
            java.lang.String r9 = r9.concat(r4)
            goto Lb8
        L79:
            q1.i r4 = r1.h()
            java.lang.String r4 = r4.f6417s
            java.lang.String r4 = q1.AbstractC0780g.a(r4)
            q1.i r5 = r1.h()
            int r5 = r5.f6403e
            q1.i r6 = r1.h()
            int r6 = r6.f6404f
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r4)
            java.lang.String r4 = " · "
            r7.append(r4)
            r7.append(r5)
            java.lang.String r4 = " live · "
            r7.append(r4)
            r7.append(r6)
            java.lang.String r4 = " done · "
            r7.append(r4)
            r7.append(r9)
            java.lang.String r9 = " avg honor"
            r7.append(r9)
            java.lang.String r9 = r7.toString()
        Lb8:
            r3.getClass()
            java.lang.String r3 = "<set-?>"
            D1.i.e(r9, r3)
            com.guild.glory.updated.dbs3.engine.BotService.access$setStatsLine$cp(r9)
            android.app.Application r9 = r1.d()
            boolean r1 = com.guild.glory.updated.dbs3.engine.BotService.access$getRunning$cp()
            if (r1 == 0) goto L18
            boolean r1 = p1.AbstractC0718r.g()
            if (r1 != 0) goto Ld5
            goto L18
        Ld5:
            java.lang.Class<android.app.NotificationManager> r1 = android.app.NotificationManager.class
            java.lang.Object r1 = r9.getSystemService(r1)
            android.app.NotificationManager r1 = (android.app.NotificationManager) r1
            if (r1 == 0) goto L18
            Q0.d r3 = new Q0.d
            r3.<init>(r9)
            java.lang.String r9 = "Guild Glory Pro Max"
            java.lang.CharSequence r9 = Q0.d.a(r9)
            r3.f2704e = r9
            java.lang.String r9 = com.guild.glory.updated.dbs3.engine.BotService.access$getStatsLine$cp()
            java.lang.CharSequence r9 = Q0.d.a(r9)
            r3.f2705f = r9
            int r9 = com.guild.glory.updated.dbs3.R$drawable.ic_launcher_legacy
            android.app.Notification r4 = r3.f2712m
            r4.icon = r9
            int r9 = r4.flags
            r9 = r9 | 2
            r4.flags = r9
            r9 = -1
            r3.f2706g = r9
            java.lang.String r9 = "service"
            r3.f2708i = r9
            F0.n r9 = new F0.n
            r9.<init>(r3)
            java.lang.Object r3 = r9.f1268a
            Q0.d r3 = (Q0.d) r3
            r3.getClass()
            int r3 = android.os.Build.VERSION.SDK_INT
            java.lang.Object r9 = r9.f1269b
            android.app.Notification$Builder r9 = (android.app.Notification.Builder) r9
            r4 = 26
            if (r3 < r4) goto L124
            android.app.Notification r9 = r9.build()
            goto L128
        L124:
            android.app.Notification r9 = r9.build()
        L128:
            r3 = 1001(0x3e9, float:1.403E-42)
            r1.notify(r3, r9)
            goto L18
        L12f:
            r1.g()
        L132:
            r1.m r9 = r1.C0871m.f7018a
            return r9
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            q1.e r1 = (q1.C0778e) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
