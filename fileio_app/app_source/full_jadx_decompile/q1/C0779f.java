package q1;
/* renamed from: q1.f  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0779f extends androidx.lifecycle.AbstractC0241a {

    /* renamed from: c  reason: collision with root package name */
    public final p1.C0721u f6371c;

    /* renamed from: d  reason: collision with root package name */
    public final com.guild.glory.updated.dbs3.engine.TargetEngineBridge f6372d;

    /* renamed from: e  reason: collision with root package name */
    public final android.content.SharedPreferences f6373e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f6374f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f6375g;

    /* renamed from: h  reason: collision with root package name */
    public final G.C0102j0 f6376h;

    public C0779f(android.app.Application r27) {
            r26 = this;
            r1 = r26
            r0 = r27
            java.lang.String r2 = "app"
            D1.i.e(r0, r2)
            r26.<init>(r27)
            E0.a r2 = p1.C0721u.f6069e
            monitor-enter(r2)
            p1.u r3 = p1.C0721u.f6070f     // Catch: java.lang.Throwable -> L24
            if (r3 != 0) goto L27
            p1.u r3 = new p1.u     // Catch: java.lang.Throwable -> L24
            android.content.Context r4 = r27.getApplicationContext()     // Catch: java.lang.Throwable -> L24
            java.lang.String r5 = "getApplicationContext(...)"
            D1.i.d(r4, r5)     // Catch: java.lang.Throwable -> L24
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L24
            p1.C0721u.f6070f = r3     // Catch: java.lang.Throwable -> L24
            goto L27
        L24:
            r0 = move-exception
            goto Lb4
        L27:
            monitor-exit(r2)
            r1.f6371c = r3
            p1.F r2 = com.guild.glory.updated.dbs3.engine.TargetEngineBridge.Companion
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r2 = r2.a(r0)
            r1.f6372d = r2
            java.lang.String r2 = "develop_by_suresh_ui"
            r3 = 0
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r2, r3)
            r1.f6373e = r0
            java.lang.String r2 = "guild_id"
            java.lang.String r3 = ""
            java.lang.String r2 = r0.getString(r2, r3)
            if (r2 != 0) goto L48
            r21 = r3
            goto L4a
        L48:
            r21 = r2
        L4a:
            java.lang.String r2 = "region"
            java.lang.String r3 = "IND"
            java.lang.String r2 = r0.getString(r2, r3)
            if (r2 == 0) goto L6e
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toUpperCase(r4)
            java.lang.String r4 = "toUpperCase(...)"
            D1.i.d(r2, r4)
            java.util.List r4 = q1.AbstractC0780g.f6377a
            boolean r4 = r4.contains(r2)
            if (r4 == 0) goto L68
            goto L69
        L68:
            r2 = 0
        L69:
            if (r2 == 0) goto L6e
            r22 = r2
            goto L70
        L6e:
            r22 = r3
        L70:
            java.lang.String r2 = "selected_count"
            r3 = 4
            int r2 = r0.getInt(r2, r3)
            int r18 = q1.AbstractC0780g.b(r2)
            java.lang.String r2 = "selected_mode"
            java.lang.String r3 = "BR_RANK"
            java.lang.String r0 = r0.getString(r2, r3)
            if (r0 != 0) goto L86
            goto L87
        L86:
            r3 = r0
        L87:
            java.lang.String r23 = q1.AbstractC0780g.c(r3)
            q1.i r0 = new q1.i
            s1.t r20 = s1.t.f7169d
            java.lang.String r16 = ""
            r17 = 0
            r19 = 0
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
            r24 = 0
            r25 = 0
            r4 = r0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            G.W r2 = G.W.f1429i
            G.j0 r0 = G.C0089d.J(r0, r2)
            r1.f6376h = r0
            r26.k()
            return
        Lb4:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L24
            throw r0
    }

    public final void e() {
            r24 = this;
            q1.i r0 = r24.h()
            java.lang.String r0 = r0.f6419u
            if (r0 == 0) goto L35
            q1.i r1 = r24.h()
            r21 = 0
            r22 = 0
            r2 = 0
            r3 = 0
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
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r23 = 1048575(0xfffff, float:1.469367E-39)
            q1.i r0 = q1.C0782i.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            r1 = r24
            r1.l(r0)
            goto L37
        L35:
            r1 = r24
        L37:
            return
    }

    public final void f(java.io.File r27) {
            r26 = this;
            r0 = r26
            r1 = r27
            java.lang.String r2 = "dest"
            D1.i.e(r1, r2)
            boolean r2 = p1.AbstractC0718r.g()
            if (r2 == 0) goto L71
            boolean r2 = p1.AbstractC0718r.j()
            if (r2 != 0) goto L16
            goto L71
        L16:
            q1.i r2 = r26.h()
            boolean r2 = r2.f6399a
            if (r2 != 0) goto L71
            q1.i r2 = r26.h()
            boolean r2 = r2.f6400b
            if (r2 != 0) goto L71
            q1.i r2 = r26.h()
            boolean r2 = r2.f6401c
            if (r2 != 0) goto L71
            q1.i r2 = r26.h()
            boolean r2 = r2.f6418t
            if (r2 == 0) goto L37
            goto L71
        L37:
            q1.i r3 = r26.h()
            r23 = 1
            r24 = 0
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
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r25 = 524287(0x7ffff, float:7.34683E-40)
            q1.i r2 = q1.C0782i.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r0.l(r2)
            i1.a r2 = androidx.lifecycle.J.g(r26)
            q1.b r3 = new q1.b
            r4 = 0
            r3.<init>(r0, r1, r4)
            r1 = 3
            M1.AbstractC0157x.p(r2, r4, r5, r3, r1)
        L71:
            return
    }

    public final void g() {
            r25 = this;
            r0 = r25
            r1 = 0
            r0.f6375g = r1
            q1.i r2 = r25.h()
            r22 = 0
            r23 = 0
            r3 = 0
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
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r24 = 2097147(0x1ffffb, float:2.938729E-39)
            q1.i r1 = q1.C0782i.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r0.l(r1)
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r1 = r0.f6372d
            r1.forceStop()
            p1.u r1 = r0.f6371c
            r1.d()
            android.app.Application r1 = r25.d()
            android.content.Intent r2 = new android.content.Intent
            android.app.Application r3 = r25.d()
            java.lang.Class<com.guild.glory.updated.dbs3.engine.BotService> r4 = com.guild.glory.updated.dbs3.engine.BotService.class
            r2.<init>(r3, r4)
            r1.stopService(r2)
            return
    }

    public final q1.C0782i h() {
            r1 = this;
            G.j0 r0 = r1.f6376h
            java.lang.Object r0 = r0.getValue()
            q1.i r0 = (q1.C0782i) r0
            return r0
    }

    public final void i(java.util.ArrayList r26) {
            r25 = this;
            r0 = r25
            boolean r1 = p1.AbstractC0718r.g()
            if (r1 == 0) goto L84
            boolean r1 = p1.AbstractC0718r.j()
            if (r1 != 0) goto L10
            goto L84
        L10:
            q1.i r1 = r25.h()
            boolean r1 = r1.f6399a
            if (r1 != 0) goto L84
            q1.i r1 = r25.h()
            boolean r1 = r1.f6400b
            if (r1 != 0) goto L84
            q1.i r1 = r25.h()
            boolean r1 = r1.f6401c
            if (r1 != 0) goto L84
            q1.i r1 = r25.h()
            boolean r1 = r1.f6418t
            if (r1 == 0) goto L31
            goto L84
        L31:
            boolean r1 = r26.isEmpty()
            if (r1 == 0) goto L38
            return
        L38:
            boolean r1 = p1.AbstractC0711k.v()
            if (r1 == 0) goto L81
            int r1 = p1.AbstractC0718r.i()
            if (r1 == 0) goto L45
            goto L81
        L45:
            q1.i r2 = r25.h()
            r22 = 1
            r23 = 0
            r3 = 0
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
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r24 = 524287(0x7ffff, float:7.34683E-40)
            q1.i r1 = q1.C0782i.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r0.l(r1)
            i1.a r1 = androidx.lifecycle.J.g(r25)
            q1.d r2 = new q1.d
            r3 = 0
            r4 = r26
            r2.<init>(r4, r0, r3)
            r4 = 3
            M1.AbstractC0157x.p(r1, r3, r5, r2, r4)
            return
        L81:
            r25.g()
        L84:
            return
    }

    public final void j() {
            r3 = this;
            boolean r0 = p1.AbstractC0718r.j()
            if (r0 != 0) goto L7
            return
        L7:
            android.content.SharedPreferences r0 = r3.f6373e
            android.content.SharedPreferences$Editor r0 = r0.edit()
            q1.i r1 = r3.h()
            java.lang.String r1 = r1.f6415q
            java.lang.String r2 = "guild_id"
            android.content.SharedPreferences$Editor r0 = r0.putString(r2, r1)
            q1.i r1 = r3.h()
            java.lang.String r1 = r1.f6416r
            java.lang.String r2 = "region"
            android.content.SharedPreferences$Editor r0 = r0.putString(r2, r1)
            q1.i r1 = r3.h()
            int r1 = r1.f6412n
            java.lang.String r2 = "selected_count"
            android.content.SharedPreferences$Editor r0 = r0.putInt(r2, r1)
            q1.i r1 = r3.h()
            java.lang.String r1 = r1.f6417s
            java.lang.String r2 = "selected_mode"
            android.content.SharedPreferences$Editor r0 = r0.putString(r2, r1)
            r0.apply()
            return
    }

    public final void k() {
            r49 = this;
            r0 = r49
            r1 = 0
            r3 = 1
            boolean r4 = p1.AbstractC0718r.j()
            if (r4 != 0) goto Lb
            return
        Lb:
            p1.u r4 = r0.f6371c
            q1.i r5 = r49.h()
            int r5 = r5.f6412n
            r4.getClass()
            boolean r6 = p1.AbstractC0718r.j()
            r7 = 5
            r9 = 0
            if (r6 != 0) goto L21
        L1f:
            r5 = r9
            goto L36
        L21:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r6 = "status_json"
            java.lang.String r4 = r4.a(r6, r5, r7)
            if (r4 == 0) goto L1f
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L1f
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L1f
        L36:
            if (r5 != 0) goto L3d
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
        L3d:
            java.lang.String r4 = "busy"
            boolean r11 = r5.optBoolean(r4)
            p1.u r4 = r0.f6371c
            r4.getClass()
            boolean r6 = p1.AbstractC0718r.g()
            s1.t r10 = s1.t.f7169d
            if (r6 != 0) goto L52
        L50:
            r7 = r10
            goto L8c
        L52:
            java.lang.Object[] r6 = new java.lang.Object[r1]
            java.lang.String r12 = "logs_json"
            java.lang.String r4 = r4.a(r12, r6, r7)
            if (r4 == 0) goto L50
            org.json.JSONArray r6 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L50
            r6.<init>(r4)     // Catch: java.lang.Throwable -> L50
            int r4 = r6.length()     // Catch: java.lang.Throwable -> L50
            I1.d r4 = a.AbstractC0220a.O(r1, r4)     // Catch: java.lang.Throwable -> L50
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L50
            int r8 = s1.n.K(r4)     // Catch: java.lang.Throwable -> L50
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L50
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L50
        L76:
            r8 = r4
            I1.c r8 = (I1.c) r8     // Catch: java.lang.Throwable -> L50
            boolean r8 = r8.f1775f     // Catch: java.lang.Throwable -> L50
            if (r8 == 0) goto L8c
            r8 = r4
            I1.c r8 = (I1.c) r8     // Catch: java.lang.Throwable -> L50
            int r8 = r8.a()     // Catch: java.lang.Throwable -> L50
            java.lang.String r8 = r6.getString(r8)     // Catch: java.lang.Throwable -> L50
            r7.add(r8)     // Catch: java.lang.Throwable -> L50
            goto L76
        L8c:
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r4 = r0.f6372d
            if (r11 != 0) goto L9a
            q1.i r6 = r49.h()
            boolean r6 = r6.f6399a
            if (r6 != 0) goto L9a
            r6 = r3
            goto L9b
        L9a:
            r6 = r1
        L9b:
            p1.H r4 = com.guild.glory.updated.dbs3.engine.TargetEngineBridge.poll$default(r4, r1, r6, r3, r9)
            java.lang.String r6 = "account_count"
            int r6 = r5.optInt(r6)
            if (r4 == 0) goto Laf
            java.util.List r8 = r4.f5941l
            if (r8 != 0) goto Lac
            goto Laf
        Lac:
            r26 = r8
            goto Lb1
        Laf:
            r26 = r10
        Lb1:
            int r8 = r26.size()
            int r6 = java.lang.Math.max(r6, r8)
            if (r4 == 0) goto Lc1
            boolean r8 = r4.f5931b
            if (r8 != r3) goto Lc1
            r12 = r3
            goto Lc2
        Lc1:
            r12 = r1
        Lc2:
            if (r4 == 0) goto Lc9
            boolean r8 = r4.f5932c
            if (r8 != r3) goto Lc9
            goto Lcf
        Lc9:
            boolean r8 = r0.f6375g
            if (r8 == 0) goto Ld1
            if (r12 == 0) goto Ld1
        Lcf:
            r13 = r3
            goto Ld2
        Ld1:
            r13 = r1
        Ld2:
            boolean r8 = r0.f6375g
            if (r8 == 0) goto Lf0
            if (r4 == 0) goto Lf0
            boolean r8 = r4.f5931b
            if (r8 != 0) goto Lf0
            r0.f6375g = r1
            android.app.Application r8 = r49.d()
            android.content.Intent r14 = new android.content.Intent
            android.app.Application r15 = r49.d()
            java.lang.Class<com.guild.glory.updated.dbs3.engine.BotService> r9 = com.guild.glory.updated.dbs3.engine.BotService.class
            r14.<init>(r15, r9)
            r8.stopService(r14)
        Lf0:
            if (r4 == 0) goto Lfc
            int r8 = r4.a()
            if (r8 <= r6) goto Lf9
            r8 = r6
        Lf9:
            r20 = r8
            goto Lfe
        Lfc:
            r20 = r1
        Lfe:
            if (r4 == 0) goto L106
            java.util.List r8 = r4.f5942m
            if (r8 != 0) goto L105
            goto L106
        L105:
            r10 = r8
        L106:
            L1.e r8 = p1.AbstractC0715o.f6006a
            if (r12 != 0) goto L111
            if (r13 == 0) goto L10d
            goto L111
        L10d:
            java.util.ArrayList r10 = s1.l.Y(r7, r10)
        L111:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r8 = r10.iterator()
        L11a:
            boolean r9 = r8.hasNext()
            java.lang.String r10 = ""
            r14 = 2
            if (r9 == 0) goto L1ac
            java.lang.Object r9 = r8.next()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.CharSequence r9 = L1.g.D0(r9)
            java.lang.String r9 = r9.toString()
            int r15 = r9.length()
            if (r15 != 0) goto L139
            r9 = 0
            goto L1a5
        L139:
            L1.e r15 = p1.AbstractC0715o.f6006a
            F0.n r15 = r15.b(r9)
            if (r15 == 0) goto L15f
            p1.n r9 = new p1.n
            java.util.List r10 = r15.l()
            L1.d r10 = (L1.d) r10
            java.lang.Object r10 = r10.get(r3)
            java.lang.String r10 = (java.lang.String) r10
            java.util.List r15 = r15.l()
            L1.d r15 = (L1.d) r15
            java.lang.Object r14 = r15.get(r14)
            java.lang.String r14 = (java.lang.String) r14
            r9.<init>(r10, r14)
            goto L1a5
        L15f:
            L1.e r15 = p1.AbstractC0715o.f6007b
            F0.n r15 = r15.b(r9)
            if (r15 == 0) goto L185
            p1.n r9 = new p1.n
            java.util.List r10 = r15.l()
            L1.d r10 = (L1.d) r10
            java.lang.Object r10 = r10.get(r3)
            java.lang.String r10 = (java.lang.String) r10
            java.util.List r15 = r15.l()
            L1.d r15 = (L1.d) r15
            java.lang.Object r14 = r15.get(r14)
            java.lang.String r14 = (java.lang.String) r14
            r9.<init>(r10, r14)
            goto L1a5
        L185:
            L1.e r14 = p1.AbstractC0715o.f6008c
            F0.n r14 = r14.b(r9)
            if (r14 == 0) goto L19f
            p1.n r9 = new p1.n
            java.util.List r14 = r14.l()
            L1.d r14 = (L1.d) r14
            java.lang.Object r14 = r14.get(r3)
            java.lang.String r14 = (java.lang.String) r14
            r9.<init>(r10, r14)
            goto L1a5
        L19f:
            p1.n r14 = new p1.n
            r14.<init>(r10, r9)
            r9 = r14
        L1a5:
            if (r9 == 0) goto L11a
            r7.add(r9)
            goto L11a
        L1ac:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r9 = r7.iterator()
        L1b5:
            boolean r15 = r9.hasNext()
            L1.e r2 = p1.AbstractC0715o.f6009d
            if (r15 == 0) goto L1e7
            java.lang.Object r15 = r9.next()
            p1.n r15 = (p1.C0714n) r15
            java.lang.String r15 = r15.f6005b
            F0.n r2 = r2.b(r15)
            if (r2 == 0) goto L1e0
            java.util.List r2 = r2.l()
            L1.d r2 = (L1.d) r2
            java.lang.Object r2 = r2.get(r3)
            java.lang.String r2 = (java.lang.String) r2
            int r2 = java.lang.Integer.parseInt(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L1e1
        L1e0:
            r2 = 0
        L1e1:
            if (r2 == 0) goto L1b5
            r8.add(r2)
            goto L1b5
        L1e7:
            int r9 = r8.size()
            boolean r15 = r8.isEmpty()
            if (r15 == 0) goto L1f5
            r21 = r2
            r1 = 0
            goto L204
        L1f5:
            double r18 = s1.l.N(r8)
            r21 = r2
            long r1 = java.lang.Math.round(r18)
            int r1 = (int) r1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
        L204:
            java.lang.Comparable r2 = s1.l.X(r8)
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.util.Iterator r8 = r8.iterator()
            boolean r18 = r8.hasNext()
            if (r18 != 0) goto L216
            r15 = 0
            goto L235
        L216:
            java.lang.Object r18 = r8.next()
            java.lang.Comparable r18 = (java.lang.Comparable) r18
            r15 = r18
        L21e:
            boolean r18 = r8.hasNext()
            if (r18 == 0) goto L235
            java.lang.Object r18 = r8.next()
            r14 = r18
            java.lang.Comparable r14 = (java.lang.Comparable) r14
            int r18 = r15.compareTo(r14)
            if (r18 >= 0) goto L233
            r15 = r14
        L233:
            r14 = 2
            goto L21e
        L235:
            r8 = r15
            java.lang.Integer r8 = (java.lang.Integer) r8
            java.util.LinkedHashMap r14 = new java.util.LinkedHashMap
            r14.<init>()
            java.util.Iterator r15 = r7.iterator()
            r33 = 0
        L243:
            boolean r18 = r15.hasNext()
            L1.e r3 = p1.AbstractC0715o.f6010e
            r34 = r13
            L1.e r13 = p1.AbstractC0715o.f6012g
            if (r18 == 0) goto L2bc
            java.lang.Object r18 = r15.next()
            r24 = r15
            r15 = r18
            p1.n r15 = (p1.C0714n) r15
            r18 = r12
            java.lang.String r12 = r15.f6005b
            F0.n r12 = r13.b(r12)
            if (r12 == 0) goto L27d
            java.util.List r12 = r12.l()
            L1.d r12 = (L1.d) r12
            r13 = 1
            java.lang.Object r12 = r12.get(r13)
            java.lang.String r12 = (java.lang.String) r12
            int r12 = java.lang.Integer.parseInt(r12)
            r13 = r33
            int r12 = java.lang.Math.max(r13, r12)
            r33 = r12
            goto L27f
        L27d:
            r13 = r33
        L27f:
            java.lang.String r12 = r15.f6005b
            F0.n r3 = r3.b(r12)
            if (r3 == 0) goto L2b4
            java.util.List r12 = r3.l()
            L1.d r12 = (L1.d) r12
            r13 = 2
            java.lang.Object r12 = r12.get(r13)
            java.lang.String r12 = (java.lang.String) r12
            java.lang.CharSequence r12 = L1.g.D0(r12)
            java.lang.String r12 = r12.toString()
            java.util.List r3 = r3.l()
            L1.d r3 = (L1.d) r3
            r13 = 1
            java.lang.Object r3 = r3.get(r13)
            java.lang.String r3 = (java.lang.String) r3
            int r3 = java.lang.Integer.parseInt(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r14.put(r12, r3)
        L2b4:
            r12 = r18
            r15 = r24
            r13 = r34
            r3 = 1
            goto L243
        L2bc:
            r18 = r12
            r12 = r33
            int r15 = r14.size()
            int r12 = java.lang.Math.max(r12, r6)
            int r12 = java.lang.Math.max(r15, r12)
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.util.HashSet r24 = new java.util.HashSet
            r24.<init>()
            java.util.HashSet r25 = new java.util.HashSet
            r25.<init>()
            r27 = r15
            D1.t r15 = new D1.t
            r15.<init>()
            r15.f943d = r10
            java.util.Iterator r7 = r7.iterator()
            r28 = 0
            r29 = 0
        L2ec:
            boolean r30 = r7.hasNext()
            if (r30 == 0) goto Lb90
            java.lang.Object r30 = r7.next()
            r31 = r7
            r7 = r30
            p1.n r7 = (p1.C0714n) r7
            r33 = r11
            java.lang.String r11 = r7.f6005b
            java.lang.CharSequence r11 = L1.g.D0(r11)
            java.lang.String r11 = r11.toString()
            int r30 = r11.length()
            if (r30 != 0) goto L327
            r44 = r2
            r30 = r4
            r32 = r5
            r46 = r8
            r47 = r9
            r43 = r10
        L31a:
            r48 = r12
            r45 = r21
            r10 = r27
            r21 = r1
            r27 = r3
        L324:
            r3 = 1
            goto Lb74
        L327:
            r30 = r4
            r32 = r5
            r4 = 0
        L32c:
            r5 = 4
            if (r4 >= r5) goto L35b
            L1.e r5 = p1.AbstractC0715o.f6022q
            r5.getClass()
            java.lang.String r0 = "input"
            D1.i.e(r11, r0)
            java.util.regex.Pattern r0 = r5.f1938d
            java.util.regex.Matcher r0 = r0.matcher(r11)
            java.lang.String r0 = r0.replaceFirst(r10)
            java.lang.String r5 = "replaceFirst(...)"
            D1.i.d(r0, r5)
            boolean r5 = r0.equals(r11)
            if (r5 != 0) goto L35b
            java.lang.CharSequence r0 = L1.g.D0(r0)
            java.lang.String r11 = r0.toString()
            r0 = 1
            int r4 = r4 + r0
            r0 = r49
            goto L32c
        L35b:
            java.lang.String r0 = "MR. OPPY"
            java.lang.String r4 = "Developer Suresh"
            java.lang.String r0 = L1.n.n0(r11, r0, r4)
            java.lang.String r5 = "Mr. OPPY"
            java.lang.String r0 = L1.n.n0(r0, r5, r4)
            java.lang.String r5 = "mr. oppy"
            java.lang.String r0 = L1.n.n0(r0, r5, r4)
            java.lang.String r5 = "OPPY"
            java.lang.String r0 = L1.n.n0(r0, r5, r4)
            java.lang.String r5 = "Oppy"
            java.lang.String r0 = L1.n.n0(r0, r5, r4)
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.String r5 = r0.toLowerCase(r4)
            java.lang.String r11 = "toLowerCase(...)"
            D1.i.d(r5, r11)
            r43 = r10
            java.lang.String r10 = "[equip] step"
            r35 = r11
            r11 = 0
            boolean r10 = L1.g.q0(r5, r10, r11)
            if (r10 != 0) goto Lb6c
            java.lang.String r10 = "starting automated equip"
            boolean r10 = L1.g.q0(r5, r10, r11)
            if (r10 == 0) goto L39d
            goto L40b
        L39d:
            java.lang.String r10 = "saved account"
            boolean r10 = L1.g.q0(r5, r10, r11)
            if (r10 != 0) goto Lb6c
            java.lang.String r10 = "join status:"
            boolean r10 = L1.g.q0(r5, r10, r11)
            if (r10 != 0) goto Lb6c
            java.lang.String r10 = "came online solo"
            boolean r10 = L1.g.q0(r5, r10, r11)
            if (r10 == 0) goto L3b7
            goto Lb6c
        L3b7:
            java.lang.String r10 = "came online & sent join"
            boolean r10 = L1.g.q0(r5, r10, r11)
            if (r10 != 0) goto Lb6c
            java.lang.String r10 = "join request"
            boolean r10 = L1.g.q0(r5, r10, r11)
            if (r10 == 0) goto L3c9
            goto Lb6c
        L3c9:
            java.lang.String r10 = "[party]"
            boolean r10 = L1.g.q0(r5, r10, r11)
            if (r10 != 0) goto Lb6c
            java.lang.String r10 = "[clan]"
            boolean r10 = L1.g.q0(r5, r10, r11)
            if (r10 != 0) goto Lb6c
            java.lang.String r10 = "[guild]"
            boolean r10 = L1.g.q0(r5, r10, r11)
            if (r10 != 0) goto Lb6c
            java.lang.String r10 = "[homer]"
            boolean r10 = L1.g.q0(r5, r10, r11)
            if (r10 == 0) goto L3eb
            goto Lb6c
        L3eb:
            java.lang.String r10 = "forming br "
            boolean r10 = L1.g.q0(r5, r10, r11)
            if (r10 != 0) goto Lb6c
            java.lang.String r10 = "squad assembled"
            boolean r10 = L1.g.q0(r5, r10, r11)
            if (r10 != 0) goto Lb6c
            java.lang.String r10 = "team code ready"
            boolean r10 = L1.g.q0(r5, r10, r11)
            if (r10 != 0) goto Lb6c
            java.lang.String r10 = "teammate ready"
            boolean r10 = L1.g.q0(r5, r10, r11)
            if (r10 == 0) goto L40d
        L40b:
            goto Lb6c
        L40d:
            java.lang.String r10 = "called checked jni"
            boolean r10 = L1.n.o0(r5, r10, r11)
            if (r10 != 0) goto Lb6c
            java.lang.String r10 = "lookup jni"
            boolean r5 = L1.n.o0(r5, r10, r11)
            r10 = r27
            if (r5 == 0) goto L420
            goto L44a
        L420:
            java.lang.String r5 = "Generation retry:"
            r11 = 1
            boolean r5 = L1.n.o0(r0, r5, r11)
            java.lang.String r11 = ":"
            if (r5 == 0) goto L45b
            java.lang.String r0 = L1.g.A0(r0, r11)
            java.lang.CharSequence r0 = L1.g.D0(r0)
            java.lang.String r41 = r0.toString()
            java.lang.String r0 = r7.f6004a
            r42 = 0
            java.lang.String r40 = "WARN"
            r35 = r15
            r36 = r25
            r37 = r24
            r38 = r10
            r39 = r0
            p1.AbstractC0715o.a(r35, r36, r37, r38, r39, r40, r41, r42)
        L44a:
            r44 = r2
            r27 = r3
            r46 = r8
            r47 = r9
            r48 = r12
            r45 = r21
            r3 = 1
            r21 = r1
            goto Lb74
        L45b:
            java.lang.String r5 = "Generation:"
            r27 = r4
            r4 = 1
            boolean r5 = L1.n.o0(r0, r5, r4)
            if (r5 == 0) goto L486
            java.lang.String r0 = L1.g.A0(r0, r11)
            java.lang.CharSequence r0 = L1.g.D0(r0)
            java.lang.String r41 = r0.toString()
            java.lang.String r0 = r7.f6004a
            r42 = 0
            java.lang.String r40 = "SYNC"
            r35 = r15
            r36 = r25
            r37 = r24
            r38 = r10
            r39 = r0
            p1.AbstractC0715o.a(r35, r36, r37, r38, r39, r40, r41, r42)
            goto L44a
        L486:
            L1.e r4 = p1.AbstractC0715o.f6020o
            r4.getClass()
            java.util.regex.Pattern r4 = r4.f1938d
            java.util.regex.Matcher r4 = r4.matcher(r0)
            boolean r4 = r4.find()
            if (r4 == 0) goto L4ad
            java.lang.String r0 = r7.f6004a
            java.lang.String r41 = "Game server rate-limited (HTTP 429) · retry in a few minutes"
            java.lang.String r42 = "rate_limited"
            java.lang.String r40 = "WARN"
            r35 = r15
            r36 = r25
            r37 = r24
            r38 = r10
            r39 = r0
            p1.AbstractC0715o.a(r35, r36, r37, r38, r39, r40, r41, r42)
            goto L44a
        L4ad:
            L1.e r4 = p1.AbstractC0715o.f6021p
            F0.n r4 = r4.b(r0)
            if (r4 == 0) goto L4e3
            java.util.List r0 = r4.l()
            L1.d r0 = (L1.d) r0
            r4 = 1
            java.lang.Object r0 = r0.get(r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Accounts ready · "
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r41 = r4.toString()
            java.lang.String r0 = r7.f6004a
            java.lang.String r40 = "SYNC"
            java.lang.String r42 = "accounts_ready"
            r35 = r15
            r36 = r25
            r37 = r24
            r38 = r10
            r39 = r0
            p1.AbstractC0715o.a(r35, r36, r37, r38, r39, r40, r41, r42)
            goto L44a
        L4e3:
            r4 = r21
            java.util.regex.Pattern r5 = r4.f1938d
            java.util.regex.Matcher r5 = r5.matcher(r0)
            boolean r5 = r5.matches()
            if (r5 == 0) goto L560
            if (r6 <= 0) goto L4f5
            if (r9 < r6) goto L54e
        L4f5:
            if (r28 != 0) goto L54e
            boolean r0 = D1.i.a(r2, r8)
            java.lang.String r5 = "Honor "
            if (r0 == 0) goto L50c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r5)
            r0.append(r1)
        L507:
            java.lang.String r0 = r0.toString()
            goto L51d
        L50c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r5)
            r0.append(r2)
            java.lang.String r5 = "–"
            r0.append(r5)
            r0.append(r8)
            goto L507
        L51d:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r9)
            java.lang.String r11 = " accounts loaded · "
            r5.append(r11)
            r5.append(r0)
            java.lang.String r0 = " · Avg "
            r5.append(r0)
            r5.append(r1)
            java.lang.String r41 = r5.toString()
            java.lang.String r0 = r7.f6004a
            r42 = 0
            java.lang.String r40 = "SYNC"
            r35 = r15
            r36 = r25
            r37 = r24
            r38 = r10
            r39 = r0
            p1.AbstractC0715o.a(r35, r36, r37, r38, r39, r40, r41, r42)
            r28 = 1
        L54e:
            r0 = r49
            r21 = r4
            r27 = r10
            r4 = r30
            r7 = r31
            r5 = r32
            r11 = r33
        L55c:
            r10 = r43
            goto L2ec
        L560:
            L1.e r5 = p1.AbstractC0715o.f6019n
            java.util.regex.Pattern r5 = r5.f1938d
            java.util.regex.Matcher r5 = r5.matcher(r0)
            boolean r5 = r5.matches()
            if (r5 == 0) goto L593
            java.lang.String r0 = r7.f6004a
            java.lang.String r41 = "Honor Score unavailable"
            java.lang.String r42 = "honor_unavailable"
            java.lang.String r40 = "WARN"
            r35 = r15
            r36 = r25
            r37 = r24
            r38 = r10
            r39 = r0
            p1.AbstractC0715o.a(r35, r36, r37, r38, r39, r40, r41, r42)
        L583:
            r21 = r1
            r44 = r2
        L587:
            r27 = r3
            r45 = r4
            r46 = r8
            r47 = r9
            r48 = r12
            goto L324
        L593:
            java.util.regex.Pattern r5 = r13.f1938d
            java.util.regex.Matcher r5 = r5.matcher(r0)
            boolean r5 = r5.matches()
            if (r5 != 0) goto L583
            F0.n r5 = r3.b(r0)
            if (r5 == 0) goto L5dd
            if (r29 != 0) goto L54e
            int r0 = r14.size()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r11 = "All groups connected · "
            r5.<init>(r11)
            r5.append(r0)
            java.lang.String r0 = "/"
            r5.append(r0)
            r5.append(r12)
            java.lang.String r0 = " players online"
            r5.append(r0)
            java.lang.String r41 = r5.toString()
            java.lang.String r0 = r7.f6004a
            r42 = 0
            java.lang.String r40 = "READY"
            r35 = r15
            r36 = r25
            r37 = r24
            r38 = r10
            r39 = r0
            p1.AbstractC0715o.a(r35, r36, r37, r38, r39, r40, r41, r42)
            r29 = 1
            goto L54e
        L5dd:
            L1.e r5 = p1.AbstractC0715o.f6011f
            F0.n r5 = r5.b(r0)
            r21 = r1
            java.lang.String r1 = " "
            r44 = r2
            java.lang.String r2 = "_"
            if (r5 == 0) goto L65f
            java.util.List r0 = r5.l()
            L1.d r0 = (L1.d) r0
            r11 = 1
            java.lang.Object r0 = r0.get(r11)
            java.lang.String r0 = (java.lang.String) r0
            r11 = r27
            java.lang.String r0 = r0.toUpperCase(r11)
            java.lang.String r11 = "toUpperCase(...)"
            D1.i.d(r0, r11)
            java.lang.String r0 = L1.n.n0(r0, r1, r2)
            java.lang.String r1 = "CLASSIC"
            r2 = 0
            boolean r1 = L1.g.q0(r0, r1, r2)
            if (r1 == 0) goto L615
            java.lang.String r1 = "BR Classic"
            goto L622
        L615:
            java.lang.String r1 = "CS"
            boolean r1 = L1.g.q0(r0, r1, r2)
            if (r1 == 0) goto L620
            java.lang.String r1 = "CS Rank"
            goto L622
        L620:
            java.lang.String r1 = "BR Ranked"
        L622:
            java.util.List r2 = r5.l()
            L1.d r2 = (L1.d) r2
            r5 = 2
            java.lang.Object r2 = r2.get(r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r1)
            java.lang.String r1 = " launched · "
            r5.append(r1)
            r5.append(r2)
            java.lang.String r1 = " groups · Unlimited"
            r5.append(r1)
            java.lang.String r41 = r5.toString()
            java.lang.String r1 = "run_"
            java.lang.String r42 = r1.concat(r0)
            java.lang.String r0 = r7.f6004a
            java.lang.String r40 = "RUN"
            r35 = r15
            r36 = r25
            r37 = r24
            r38 = r10
            r39 = r0
            p1.AbstractC0715o.a(r35, r36, r37, r38, r39, r40, r41, r42)
            goto L587
        L65f:
            r5 = r27
            r27 = r3
            L1.e r3 = p1.AbstractC0715o.f6013h
            F0.n r3 = r3.b(r0)
            r45 = r4
            java.lang.String r4 = "match_"
            r46 = r8
            java.lang.String r8 = " started"
            r47 = r9
            java.lang.String r9 = " · Match #"
            r48 = r12
            java.lang.String r12 = "Group "
            if (r3 == 0) goto L6e1
            java.util.List r0 = r3.l()
            L1.d r0 = (L1.d) r0
            r1 = 1
            java.lang.Object r0 = r0.get(r1)
            java.util.List r1 = r3.l()
            L1.d r1 = (L1.d) r1
            r5 = 2
            java.lang.Object r1 = r1.get(r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r12)
            r5.append(r0)
            r5.append(r9)
            r5.append(r1)
            r5.append(r8)
            java.lang.String r41 = r5.toString()
            java.util.List r0 = r3.l()
            L1.d r0 = (L1.d) r0
            r1 = 1
            java.lang.Object r0 = r0.get(r1)
            java.util.List r1 = r3.l()
            L1.d r1 = (L1.d) r1
            r3 = 2
            java.lang.Object r1 = r1.get(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r4)
            r3.append(r0)
            r3.append(r2)
            r3.append(r1)
            java.lang.String r42 = r3.toString()
            java.lang.String r0 = r7.f6004a
            java.lang.String r40 = "MATCH"
            r35 = r15
            r36 = r25
            r37 = r24
            r38 = r10
            r39 = r0
            p1.AbstractC0715o.a(r35, r36, r37, r38, r39, r40, r41, r42)
            goto L324
        L6e1:
            L1.e r3 = p1.AbstractC0715o.f6014i
            F0.n r3 = r3.b(r0)
            if (r3 == 0) goto L74f
            java.util.List r0 = r3.l()
            L1.d r0 = (L1.d) r0
            r1 = 1
            java.lang.Object r0 = r0.get(r1)
            java.util.List r1 = r3.l()
            L1.d r1 = (L1.d) r1
            r5 = 2
            java.lang.Object r1 = r1.get(r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r12)
            r5.append(r0)
            r5.append(r9)
            r5.append(r1)
            r5.append(r8)
            java.lang.String r41 = r5.toString()
            java.util.List r0 = r3.l()
            L1.d r0 = (L1.d) r0
            r1 = 1
            java.lang.Object r0 = r0.get(r1)
            java.util.List r1 = r3.l()
            L1.d r1 = (L1.d) r1
            r3 = 2
            java.lang.Object r1 = r1.get(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r4)
            r3.append(r0)
            r3.append(r2)
            r3.append(r1)
            java.lang.String r42 = r3.toString()
            java.lang.String r0 = r7.f6004a
            java.lang.String r40 = "MATCH"
            r35 = r15
            r36 = r25
            r37 = r24
            r38 = r10
            r39 = r0
            p1.AbstractC0715o.a(r35, r36, r37, r38, r39, r40, r41, r42)
            goto L324
        L74f:
            L1.e r3 = p1.AbstractC0715o.f6015j
            F0.n r3 = r3.b(r0)
            if (r3 == 0) goto L7af
            java.util.List r0 = r3.l()
            L1.d r0 = (L1.d) r0
            r1 = 1
            java.lang.Object r0 = r0.get(r1)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r12)
            r4.append(r0)
            java.lang.String r0 = " · Landed · Auto navigation on"
            r4.append(r0)
            java.lang.String r41 = r4.toString()
            java.util.List r0 = r3.l()
            L1.d r0 = (L1.d) r0
            java.lang.Object r0 = r0.get(r1)
            java.util.List r1 = r3.l()
            L1.d r1 = (L1.d) r1
            r3 = 2
            java.lang.Object r1 = r1.get(r3)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "landed_"
            r4.<init>(r5)
            r4.append(r0)
            r4.append(r2)
            r4.append(r1)
            java.lang.String r42 = r4.toString()
            java.lang.String r0 = r7.f6004a
            java.lang.String r40 = "INGAME"
            r35 = r15
            r36 = r25
            r37 = r24
            r38 = r10
            r39 = r0
            p1.AbstractC0715o.a(r35, r36, r37, r38, r39, r40, r41, r42)
            goto L324
        L7af:
            r3 = 2
            L1.e r2 = p1.AbstractC0715o.f6016k
            F0.n r2 = r2.b(r0)
            if (r2 == 0) goto L7ff
            java.util.List r0 = r2.l()
            L1.d r0 = (L1.d) r0
            r1 = 1
            java.lang.Object r0 = r0.get(r1)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r12)
            r4.append(r0)
            java.lang.String r0 = " · Finished"
            r4.append(r0)
            java.lang.String r41 = r4.toString()
            java.util.List r0 = r2.l()
            L1.d r0 = (L1.d) r0
            java.lang.Object r0 = r0.get(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "finished_"
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r42 = r1.toString()
            java.lang.String r0 = r7.f6004a
            java.lang.String r40 = "MATCH"
            r35 = r15
            r36 = r25
            r37 = r24
            r38 = r10
            r39 = r0
            p1.AbstractC0715o.a(r35, r36, r37, r38, r39, r40, r41, r42)
            goto L324
        L7ff:
            L1.e r2 = p1.AbstractC0715o.f6017l
            F0.n r2 = r2.b(r0)
            if (r2 == 0) goto L8e3
            L1.e r1 = new L1.e
            java.lang.String r4 = "sign-in failed\\s*\\((.*)\\)\\s*$"
            r1.<init>(r4)
            F0.n r0 = L1.e.a(r1, r0)
            if (r0 == 0) goto L82d
            java.util.List r0 = r0.l()
            L1.d r0 = (L1.d) r0
            r1 = 1
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L82d
            java.lang.String r0 = r0.toLowerCase(r5)
            r1 = r35
            D1.i.d(r0, r1)
            goto L82e
        L82d:
            r0 = 0
        L82e:
            if (r0 != 0) goto L832
            r0 = r43
        L832:
            L1.e r1 = new L1.e
            java.lang.String r4 = "http\\s*(\\d{3})"
            r1.<init>(r4)
            F0.n r1 = L1.e.a(r1, r0)
            if (r1 == 0) goto L84d
            java.util.List r1 = r1.l()
            L1.d r1 = (L1.d) r1
            r4 = 1
            java.lang.Object r1 = r1.get(r4)
            java.lang.String r1 = (java.lang.String) r1
            goto L84e
        L84d:
            r1 = 0
        L84e:
            if (r1 == 0) goto L864
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "Server rejected (HTTP "
            r0.<init>(r4)
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            goto L897
        L864:
            java.lang.String r1 = "banned"
            r4 = 0
            boolean r1 = L1.g.q0(r0, r1, r4)
            if (r1 != 0) goto L895
            java.lang.String r1 = "restricted"
            boolean r1 = L1.g.q0(r0, r1, r4)
            if (r1 == 0) goto L876
            goto L895
        L876:
            java.lang.String r1 = "network"
            boolean r1 = L1.g.q0(r0, r1, r4)
            if (r1 != 0) goto L892
            java.lang.String r1 = "builder error"
            boolean r1 = L1.g.q0(r0, r1, r4)
            if (r1 != 0) goto L892
            java.lang.String r1 = "timeout"
            boolean r0 = L1.g.q0(r0, r1, r4)
            if (r0 == 0) goto L88f
            goto L892
        L88f:
            java.lang.String r0 = "Sign-in rejected"
            goto L897
        L892:
            java.lang.String r0 = "Network issue"
            goto L897
        L895:
            java.lang.String r0 = "Account restricted"
        L897:
            java.util.List r1 = r2.l()
            L1.d r1 = (L1.d) r1
            r5 = 1
            java.lang.Object r1 = r1.get(r5)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Login failed · Group "
            r8.<init>(r9)
            r8.append(r1)
            java.lang.String r1 = " · "
            r8.append(r1)
            r8.append(r0)
            java.lang.String r41 = r8.toString()
            java.util.List r0 = r2.l()
            L1.d r0 = (L1.d) r0
            java.lang.Object r0 = r0.get(r5)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "login_failed_"
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r42 = r1.toString()
            java.lang.String r0 = r7.f6004a
            java.lang.String r40 = "ERROR"
            r35 = r15
            r36 = r25
            r37 = r24
            r38 = r10
            r39 = r0
            p1.AbstractC0715o.a(r35, r36, r37, r38, r39, r40, r41, r42)
            goto L324
        L8e3:
            L1.e r2 = p1.AbstractC0715o.f6018m
            F0.n r2 = r2.b(r0)
            if (r2 == 0) goto L932
            java.util.List r0 = r2.l()
            L1.d r0 = (L1.d) r0
            r1 = 1
            java.lang.Object r0 = r0.get(r1)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r12)
            r5.append(r0)
            java.lang.String r0 = " skipped · Login incomplete"
            r5.append(r0)
            java.lang.String r41 = r5.toString()
            java.util.List r0 = r2.l()
            L1.d r0 = (L1.d) r0
            java.lang.Object r0 = r0.get(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "skipped_"
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r42 = r1.toString()
            java.lang.String r0 = r7.f6004a
            java.lang.String r40 = "WARN"
            r35 = r15
            r36 = r25
            r37 = r24
            r38 = r10
            r39 = r0
            p1.AbstractC0715o.a(r35, r36, r37, r38, r39, r40, r41, r42)
            goto L324
        L932:
            java.lang.String r2 = "Developer Suresh is ready."
            boolean r2 = r0.equalsIgnoreCase(r2)
            if (r2 != 0) goto L942
            java.lang.String r2 = "MR. OPPY is ready."
            boolean r2 = r0.equalsIgnoreCase(r2)
            if (r2 == 0) goto L945
        L942:
            r3 = 1
            goto Lb56
        L945:
            java.lang.String r2 = "Auto-reconnect OK:"
            r5 = 1
            boolean r2 = L1.n.o0(r0, r2, r5)
            if (r2 == 0) goto L96f
            java.lang.String r0 = L1.g.A0(r0, r11)
            java.lang.CharSequence r0 = L1.g.D0(r0)
            java.lang.String r41 = r0.toString()
            java.lang.String r0 = r7.f6004a
            java.lang.String r40 = "SYNC"
            java.lang.String r42 = "auto_reconnect_ok"
            r35 = r15
            r36 = r25
            r37 = r24
            r38 = r10
            r39 = r0
            p1.AbstractC0715o.a(r35, r36, r37, r38, r39, r40, r41, r42)
            goto L324
        L96f:
            java.lang.String r2 = "Auto-reconnect:"
            r5 = 1
            boolean r2 = L1.n.o0(r0, r2, r5)
            if (r2 == 0) goto L999
            java.lang.String r0 = L1.g.A0(r0, r11)
            java.lang.CharSequence r0 = L1.g.D0(r0)
            java.lang.String r41 = r0.toString()
            java.lang.String r0 = r7.f6004a
            java.lang.String r40 = "WARN"
            java.lang.String r42 = "auto_reconnect_warn"
            r35 = r15
            r36 = r25
            r37 = r24
            r38 = r10
            r39 = r0
            p1.AbstractC0715o.a(r35, r36, r37, r38, r39, r40, r41, r42)
            goto L324
        L999:
            java.lang.String r2 = "Graceful stop: waiting for live match"
            r5 = 1
            boolean r2 = L1.n.o0(r0, r2, r5)
            if (r2 == 0) goto L9b9
            java.lang.String r0 = r7.f6004a
            java.lang.String r41 = "Stop requested · finishing live matches"
            java.lang.String r42 = "stop_requested"
            java.lang.String r40 = "RUN"
            r35 = r15
            r36 = r25
            r37 = r24
            r38 = r10
            r39 = r0
            p1.AbstractC0715o.a(r35, r36, r37, r38, r39, r40, r41, r42)
            goto L324
        L9b9:
            java.lang.String r2 = "Graceful stop: finishing live match..."
            boolean r2 = r0.equalsIgnoreCase(r2)
            if (r2 == 0) goto L9d8
            java.lang.String r0 = r7.f6004a
            r42 = 0
            java.lang.String r40 = "RUN"
            java.lang.String r41 = "Finishing live match"
            r35 = r15
            r36 = r25
            r37 = r24
            r38 = r10
            r39 = r0
            p1.AbstractC0715o.a(r35, r36, r37, r38, r39, r40, r41, r42)
            goto L324
        L9d8:
            java.lang.String r2 = "Force stopping"
            r5 = 1
            boolean r2 = L1.n.o0(r0, r2, r5)
            if (r2 != 0) goto L9e9
            java.lang.String r2 = "Stopping..."
            boolean r2 = r0.equalsIgnoreCase(r2)
            if (r2 == 0) goto L9ec
        L9e9:
            r3 = 1
            goto Lb40
        L9ec:
            java.lang.String r2 = "All equip tasks completed (8/8 accepted)."
            boolean r2 = r0.equalsIgnoreCase(r2)
            if (r2 == 0) goto La0b
            java.lang.String r0 = r7.f6004a
            java.lang.String r41 = "Account setup completed"
            java.lang.String r42 = "account_setup"
            java.lang.String r40 = "READY"
            r35 = r15
            r36 = r25
            r37 = r24
            r38 = r10
            r39 = r0
            p1.AbstractC0715o.a(r35, r36, r37, r38, r39, r40, r41, r42)
            goto L324
        La0b:
            java.lang.String r2 = "^\\d+ accounts Team \\d+ ready!$"
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            java.lang.String r5 = "compile(...)"
            D1.i.d(r2, r5)
            java.util.regex.Matcher r2 = r2.matcher(r0)
            boolean r2 = r2.matches()
            if (r2 != 0) goto La94
            java.lang.String r2 = "^\\d+ accounts ready!$"
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            D1.i.d(r2, r5)
            java.util.regex.Matcher r2 = r2.matcher(r0)
            boolean r2 = r2.matches()
            if (r2 == 0) goto La34
            goto La94
        La34:
            java.lang.String r2 = "accounts Team"
            r8 = 1
            boolean r2 = L1.g.q0(r0, r2, r8)
            if (r2 == 0) goto La5b
            java.lang.String r37 = "ready!"
            int r2 = r0.length()
            int r8 = r37.length()
            int r36 = r2 - r8
            int r39 = r37.length()
            r40 = 1
            r38 = 0
            r35 = r0
            boolean r2 = L1.n.l0(r35, r36, r37, r38, r39, r40)
            if (r2 == 0) goto La5b
            goto L324
        La5b:
            java.lang.String r2 = "\\s+"
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            D1.i.d(r2, r5)
            java.util.regex.Matcher r0 = r2.matcher(r0)
            java.lang.String r0 = r0.replaceAll(r1)
            java.lang.String r1 = "replaceAll(...)"
            D1.i.d(r0, r1)
            java.lang.CharSequence r0 = L1.g.D0(r0)
            java.lang.String r0 = r0.toString()
            r1 = 180(0xb4, float:2.52E-43)
            java.lang.String r41 = L1.g.C0(r0, r1)
            java.lang.String r0 = r7.f6004a
            r42 = 0
            java.lang.String r40 = "INFO"
            r35 = r15
            r36 = r25
            r37 = r24
            r38 = r10
            r39 = r0
            p1.AbstractC0715o.a(r35, r36, r37, r38, r39, r40, r41, r42)
            goto L324
        La94:
            r1 = 32
            r2 = 6
            r4 = 0
            int r1 = L1.g.u0(r0, r1, r4, r4, r2)
            r2 = -1
            if (r1 != r2) goto Laa2
        La9f:
            r1 = 10
            goto Laac
        Laa2:
            java.lang.String r0 = r0.substring(r4, r1)
            java.lang.String r1 = "substring(...)"
            D1.i.d(r0, r1)
            goto La9f
        Laac:
            i0.c.j(r1)
            int r1 = r0.length()
            if (r1 != 0) goto Lab9
        Lab5:
            r0 = 0
            r3 = 1
            goto Lb1a
        Lab9:
            char r2 = r0.charAt(r4)
            r5 = 48
            int r5 = D1.i.f(r2, r5)
            r8 = -2147483647(0xffffffff80000001, float:-1.4E-45)
            if (r5 >= 0) goto Ladf
            r5 = 1
            if (r1 != r5) goto Lace
            r3 = r5
            r0 = 0
            goto Lb1a
        Lace:
            r5 = 43
            if (r2 == r5) goto Ladd
            r5 = 45
            if (r2 == r5) goto Lad7
            goto Lab5
        Lad7:
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = 1
        Lada:
            r19 = 1
            goto Lae2
        Ladd:
            r2 = r4
            goto Lada
        Ladf:
            r2 = r4
            r19 = r2
        Lae2:
            r5 = -59652323(0xfffffffffc71c71d, float:-5.0215282E36)
            r11 = r4
            r12 = r5
            r9 = r19
        Lae9:
            if (r9 >= r1) goto Lb0d
            char r3 = r0.charAt(r9)
            r4 = 10
            int r3 = java.lang.Character.digit(r3, r4)
            if (r3 >= 0) goto Laf8
            goto Lab5
        Laf8:
            if (r11 >= r12) goto Lb01
            if (r12 != r5) goto Lab5
            int r12 = r8 / 10
            if (r11 >= r12) goto Lb01
            goto Lab5
        Lb01:
            int r11 = r11 * r4
            int r4 = r8 + r3
            if (r11 >= r4) goto Lb07
            goto Lab5
        Lb07:
            int r11 = r11 - r3
            r3 = 1
            int r9 = r9 + r3
            r3 = 2
            r4 = 0
            goto Lae9
        Lb0d:
            r3 = 1
            if (r2 == 0) goto Lb15
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)
            goto Lb1a
        Lb15:
            int r0 = -r11
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        Lb1a:
            if (r0 == 0) goto Lb21
            int r0 = r0.intValue()
            goto Lb22
        Lb21:
            r0 = 0
        Lb22:
            java.lang.String r1 = "Accounts generated · "
            java.lang.String r41 = A.AbstractC0016m.d(r1, r0)
            java.lang.String r1 = "accounts_generated_"
            java.lang.String r42 = A.AbstractC0016m.d(r1, r0)
            java.lang.String r0 = r7.f6004a
            java.lang.String r40 = "SYNC"
            r35 = r15
            r36 = r25
            r37 = r24
            r38 = r10
            r39 = r0
            p1.AbstractC0715o.a(r35, r36, r37, r38, r39, r40, r41, r42)
            goto Lb74
        Lb40:
            java.lang.String r0 = r7.f6004a
            java.lang.String r41 = "Stopping engine"
            java.lang.String r42 = "stopping_engine"
            java.lang.String r40 = "RUN"
            r35 = r15
            r36 = r25
            r37 = r24
            r38 = r10
            r39 = r0
            p1.AbstractC0715o.a(r35, r36, r37, r38, r39, r40, r41, r42)
            goto Lb74
        Lb56:
            java.lang.String r0 = r7.f6004a
            r42 = 0
            java.lang.String r40 = "BOOT"
            java.lang.String r41 = "Developer Suresh core online"
            r35 = r15
            r36 = r25
            r37 = r24
            r38 = r10
            r39 = r0
            p1.AbstractC0715o.a(r35, r36, r37, r38, r39, r40, r41, r42)
            goto Lb74
        Lb6c:
            r44 = r2
            r46 = r8
            r47 = r9
            goto L31a
        Lb74:
            r0 = r49
            r1 = r21
            r3 = r27
            r4 = r30
            r7 = r31
            r5 = r32
            r11 = r33
            r2 = r44
            r21 = r45
            r8 = r46
            r9 = r47
            r12 = r48
            r27 = r10
            goto L55c
        Lb90:
            r30 = r4
            r32 = r5
            r33 = r11
            r10 = r27
            r3 = 1
            r0 = 120(0x78, float:1.68E-43)
            java.util.List r35 = s1.l.b0(r0, r10)
            r0 = r49
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r1 = r0.f6372d
            java.lang.String r1 = r1.getLastError()
            if (r1 == 0) goto Lbb0
            boolean r2 = L1.g.v0(r1)
            if (r2 != 0) goto Lbb0
            goto Lbb1
        Lbb0:
            r1 = 0
        Lbb1:
            if (r1 != 0) goto Lbcb
            java.lang.String r1 = "last_error"
            r5 = r32
            java.lang.String r1 = r5.optString(r1)
            boolean r2 = L1.g.v0(r1)
            if (r2 == 0) goto Lbc2
            r1 = 0
        Lbc2:
            if (r1 != 0) goto Lbc8
            p1.u r1 = r0.f6371c
            java.lang.String r1 = r1.f6074d
        Lbc8:
            r21 = r1
            goto Lbce
        Lbcb:
            r5 = r32
            goto Lbc8
        Lbce:
            q1.i r10 = r49.h()
            p1.u r1 = r0.f6371c
            boolean r1 = r1.f6073c
            if (r1 == 0) goto Lbe2
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r1 = r0.f6372d
            boolean r1 = r1.getReady()
            if (r1 == 0) goto Lbe2
            r14 = r3
            goto Lbe3
        Lbe2:
            r14 = 0
        Lbe3:
            r1 = r30
            if (r30 == 0) goto Lbeb
            int r2 = r1.f5935f
            r15 = r2
            goto Lbec
        Lbeb:
            r15 = 0
        Lbec:
            if (r1 == 0) goto Lbf1
            int r2 = r1.f5936g
            goto Lbf2
        Lbf1:
            r2 = 0
        Lbf2:
            if (r1 == 0) goto Lbf9
            int r3 = r1.f5937h
            r17 = r3
            goto Lbfb
        Lbf9:
            r17 = 0
        Lbfb:
            if (r1 == 0) goto Lc00
            java.lang.Double r9 = r1.f5938i
            goto Lc01
        Lc00:
            r9 = 0
        Lc01:
            if (r1 == 0) goto Lc0e
            java.util.List r1 = r1.f5940k
            if (r1 == 0) goto Lc0e
            int r1 = r1.size()
            r19 = r1
            goto Lc10
        Lc0e:
            r19 = 0
        Lc10:
            java.lang.String r1 = "pending_count"
            int r25 = r5.optInt(r1)
            r38 = 0
            r39 = 0
            java.lang.String r36 = "\n"
            r37 = 0
            r40 = 62
            java.lang.String r22 = s1.l.U(r35, r36, r37, r38, r39, r40)
            r30 = 0
            r31 = 0
            r24 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r32 = 2039808(0x1f2000, float:2.85838E-39)
            r11 = r33
            r12 = r18
            r13 = r34
            r16 = r2
            r18 = r9
            r23 = r6
            q1.i r1 = q1.C0782i.a(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            r0.l(r1)
            return
    }

    public final void l(q1.C0782i r2) {
            r1 = this;
            G.j0 r0 = r1.f6376h
            r0.setValue(r2)
            return
    }
}
