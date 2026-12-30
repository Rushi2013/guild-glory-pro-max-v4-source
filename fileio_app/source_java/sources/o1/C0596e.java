package o1;
/* renamed from: o1.e  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class C0596e implements kotlin.jvm.functions.Function0 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5431d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ q1.C0779f f5432e;

    public /* synthetic */ C0596e(q1.C0779f r1, int r2) {
            r0 = this;
            r0.f5431d = r2
            r0.f5432e = r1
            r0.<init>()
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r28 = this;
            r0 = r28
            int r1 = r0.f5431d
            switch(r1) {
                case 0: goto L145;
                case 1: goto Le1;
                case 2: goto L7f;
                case 3: goto Lf;
                default: goto L7;
            }
        L7:
            q1.f r1 = r0.f5432e
            r1.e()
            r1.m r1 = r1.C0871m.f7018a
            return r1
        Lf:
            boolean r1 = p1.AbstractC0718r.g()
            q1.f r2 = r0.f5432e
            if (r1 == 0) goto L79
            boolean r1 = p1.AbstractC0718r.j()
            if (r1 == 0) goto L79
            boolean r1 = p1.AbstractC0711k.v()
            if (r1 == 0) goto L79
            boolean r1 = p1.AbstractC0718r.j()
            if (r1 != 0) goto L2a
            goto L7c
        L2a:
            p1.u r1 = r2.f6371c
            r1.getClass()
            boolean r3 = p1.AbstractC0718r.j()
            if (r3 != 0) goto L36
            goto L46
        L36:
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]
            p1.t r4 = new p1.t
            r5 = 1
            java.lang.String r6 = "clear_logs"
            r4.<init>(r5, r1, r6, r3)
            java.util.concurrent.ExecutorService r1 = r1.f6071a
            r1.execute(r4)
        L46:
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r1 = r2.f6372d
            r1.clearLogs()
            q1.i r3 = r2.h()
            r22 = 0
            r25 = 2095103(0x1ff7ff, float:2.935865E-39)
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
            java.lang.String r15 = ""
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 0
            r24 = 0
            q1.i r1 = q1.C0782i.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r2.l(r1)
            goto L7c
        L79:
            r2.g()
        L7c:
            r1.m r1 = r1.C0871m.f7018a
            return r1
        L7f:
            boolean r1 = p1.AbstractC0718r.j()
            q1.f r2 = r0.f5432e
            if (r1 == 0) goto Ldb
            boolean r1 = p1.AbstractC0718r.g()
            if (r1 == 0) goto Ldb
            boolean r1 = p1.AbstractC0718r.g()
            if (r1 == 0) goto Lde
            boolean r1 = p1.AbstractC0718r.j()
            if (r1 != 0) goto L9a
            goto Lde
        L9a:
            q1.i r1 = r2.h()
            boolean r1 = r1.f6399a
            if (r1 != 0) goto Lde
            q1.i r1 = r2.h()
            boolean r1 = r1.f6400b
            if (r1 == 0) goto Lab
            goto Lde
        Lab:
            boolean r1 = p1.AbstractC0711k.v()
            if (r1 == 0) goto Lde
            int r1 = p1.AbstractC0718r.i()
            if (r1 == 0) goto Lb8
            goto Lde
        Lb8:
            p1.u r1 = r2.f6371c
            r1.getClass()
            boolean r2 = p1.AbstractC0718r.g()
            if (r2 == 0) goto Lde
            int r2 = p1.AbstractC0718r.i()
            if (r2 == 0) goto Lca
            goto Lde
        Lca:
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            p1.t r3 = new p1.t
            r4 = 1
            java.lang.String r5 = "delete_all_bots"
            r3.<init>(r4, r1, r5, r2)
            java.util.concurrent.ExecutorService r1 = r1.f6071a
            r1.execute(r3)
            goto Lde
        Ldb:
            r2.g()
        Lde:
            r1.m r1 = r1.C0871m.f7018a
            return r1
        Le1:
            q1.f r1 = r0.f5432e
            q1.i r2 = r1.h()
            boolean r2 = r2.f6400b
            p1.u r3 = r1.f6371c
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r4 = r1.f6372d
            if (r2 == 0) goto L127
            r2 = 1
            r1.f6375g = r2
            q1.i r5 = r1.h()
            r24 = 0
            r27 = 2097147(0x1ffffb, float:2.938729E-39)
            r6 = 0
            r7 = 0
            r8 = 1
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r25 = 0
            r26 = 0
            q1.i r2 = q1.C0782i.a(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r1.l(r2)
            r4.gracefulStop()
            r3.d()
            goto L142
        L127:
            r2 = 0
            r1.f6375g = r2
            r4.gracefulStop()
            r3.d()
            android.app.Application r2 = r1.d()
            android.content.Intent r3 = new android.content.Intent
            android.app.Application r1 = r1.d()
            java.lang.Class<com.guild.glory.updated.dbs3.engine.BotService> r4 = com.guild.glory.updated.dbs3.engine.BotService.class
            r3.<init>(r1, r4)
            r2.stopService(r3)
        L142:
            r1.m r1 = r1.C0871m.f7018a
            return r1
        L145:
            q1.f r1 = r0.f5432e
            r1.e()
            r1.m r1 = r1.C0871m.f7018a
            return r1
    }
}
