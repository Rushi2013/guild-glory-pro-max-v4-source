package q1;
/* renamed from: q1.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0776c extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ q1.C0779f f6364h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f6365i;

    public C0776c(java.util.ArrayList r1, q1.C0779f r2, v1.d r3) {
            r0 = this;
            r0.f6364h = r2
            r0.f6365i = r1
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            q1.c r3 = new q1.c
            java.util.ArrayList r0 = r2.f6365i
            q1.f r1 = r2.f6364h
            r3.<init>(r0, r1, r4)
            return r3
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r9) {
            r8 = this;
            Y.d.o0(r9)
            q1.f r9 = r8.f6364h
            p1.u r0 = r9.f6371c
            java.util.Set r1 = p1.AbstractC0702b.f5969a
            java.util.ArrayList r1 = r8.f6365i
            org.json.JSONArray r2 = new org.json.JSONArray
            r2.<init>()
            java.util.Iterator r3 = r1.iterator()
        L14:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L78
            java.lang.Object r4 = r3.next()
            p1.J r4 = (p1.C0700J) r4
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            java.lang.String r6 = r4.f5952a
            java.lang.String r7 = "uid"
            r5.put(r7, r6)
            java.lang.String r6 = r4.f5953b
            java.lang.String r7 = "password"
            r5.put(r7, r6)
            java.lang.String r6 = "name"
            java.lang.String r7 = r4.f5954c
            r5.put(r6, r7)
            java.lang.String r6 = "region"
            java.lang.String r7 = r4.f5955d
            r5.put(r6, r7)
            java.lang.Integer r6 = r4.f5956e
            if (r6 != 0) goto L47
            java.lang.Object r6 = org.json.JSONObject.NULL
        L47:
            java.lang.String r7 = "honor_score"
            r5.put(r7, r6)
            java.lang.Integer r6 = r4.f5957f
            if (r6 != 0) goto L52
            java.lang.Object r6 = org.json.JSONObject.NULL
        L52:
            java.lang.String r7 = "br_rank"
            r5.put(r7, r6)
            java.lang.Integer r6 = r4.f5958g
            if (r6 != 0) goto L5d
            java.lang.Object r6 = org.json.JSONObject.NULL
        L5d:
            java.lang.String r7 = "level"
            r5.put(r7, r6)
            java.lang.Long r6 = r4.f5959h
            if (r6 != 0) goto L68
            java.lang.Object r6 = org.json.JSONObject.NULL
        L68:
            java.lang.String r7 = "ingame_id"
            r5.put(r7, r6)
            java.lang.String r6 = "enabled"
            boolean r4 = r4.f5960i
            r5.put(r6, r4)
            r2.put(r5)
            goto L14
        L78:
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "toString(...)"
            D1.i.d(r2, r3)
            r0.getClass()
            boolean r3 = p1.AbstractC0718r.g()
            r4 = 0
            if (r3 == 0) goto L9f
            boolean r3 = p1.AbstractC0718r.j()
            if (r3 != 0) goto L92
            goto L9f
        L92:
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r5 = 15
            java.lang.String r3 = "import_accounts"
            java.lang.String r0 = r0.a(r3, r2, r5)
            goto La0
        L9f:
            r0 = r4
        La0:
            if (r0 == 0) goto Lfe
            boolean r2 = L1.g.v0(r0)
            if (r2 == 0) goto La9
            goto Lfe
        La9:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Laf
            r2.<init>(r0)     // Catch: java.lang.Throwable -> Laf
            goto Lb0
        Laf:
            r2 = r4
        Lb0:
            if (r2 != 0) goto Lb5
            java.lang.String r4 = "Import failed: invalid engine response"
            goto L100
        Lb5:
            java.lang.String r0 = "ok"
            r3 = 0
            boolean r0 = r2.optBoolean(r0, r3)
            if (r0 != 0) goto Ldb
            java.lang.String r9 = "error"
            java.lang.String r9 = r2.optString(r9)
            boolean r0 = L1.g.v0(r9)
            if (r0 == 0) goto Lcc
            java.lang.String r9 = "unknown error"
        Lcc:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Import failed: "
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r4 = r0.toString()
            goto L100
        Ldb:
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r9 = r9.f6372d
            java.lang.String r9 = r9.importAccounts(r1)
            if (r9 == 0) goto L100
            int r0 = r1.size()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Imported "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = " accounts, engine sync warning: "
            r1.append(r0)
            r1.append(r9)
            java.lang.String r4 = r1.toString()
            goto L100
        Lfe:
            java.lang.String r4 = "Import failed: engine unavailable"
        L100:
            return r4
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            q1.c r1 = (q1.C0776c) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
