package p1;
/* renamed from: p1.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0702b {

    /* renamed from: a  reason: collision with root package name */
    public static final java.util.Set f5969a = null;

    static {
            java.lang.String r8 = "BR"
            java.lang.String r9 = "NA"
            java.lang.String r0 = "IND"
            java.lang.String r1 = "BD"
            java.lang.String r2 = "SG"
            java.lang.String r3 = "ID"
            java.lang.String r4 = "PK"
            java.lang.String r5 = "VN"
            java.lang.String r6 = "TH"
            java.lang.String r7 = "ME"
            java.lang.String r10 = "SAC"
            java.lang.String r11 = "US"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11}
            java.util.Set r0 = Y.d.l0(r0)
            p1.AbstractC0702b.f5969a = r0
            return
    }

    public static java.lang.String a(org.json.JSONObject r5, java.lang.String... r6) {
            int r0 = r6.length
            r1 = 0
        L2:
            java.lang.String r2 = ""
            if (r1 >= r0) goto L2f
            r3 = r6[r1]
            boolean r4 = r5.has(r3)
            if (r4 == 0) goto L2c
            boolean r4 = r5.isNull(r3)
            if (r4 != 0) goto L2c
            java.lang.String r2 = r5.optString(r3, r2)
            java.lang.String r3 = "optString(...)"
            D1.i.d(r2, r3)
            java.lang.CharSequence r2 = L1.g.D0(r2)
            java.lang.String r2 = r2.toString()
            int r3 = r2.length()
            if (r3 <= 0) goto L2c
            return r2
        L2c:
            int r1 = r1 + 1
            goto L2
        L2f:
            return r2
    }

    public static java.lang.String b(java.lang.String r3) {
            r0 = 0
            if (r3 == 0) goto L19
            java.lang.CharSequence r3 = L1.g.D0(r3)
            java.lang.String r3 = r3.toString()
            if (r3 == 0) goto L19
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r3 = r3.toUpperCase(r1)
            java.lang.String r1 = "toUpperCase(...)"
            D1.i.d(r3, r1)
            goto L1a
        L19:
            r3 = r0
        L1a:
            if (r3 != 0) goto L1e
            java.lang.String r3 = ""
        L1e:
            int r1 = r3.hashCode()
            java.lang.String r2 = "IND"
            switch(r1) {
                case -2038320860: goto Lbd;
                case -1749830744: goto Lb1;
                case -463756385: goto La5;
                case -47123807: goto L99;
                case 2341: goto L90;
                case 69808407: goto L87;
                case 849184571: goto L7b;
                case 1172135704: goto L6e;
                case 1282241284: goto L61;
                case 1761229277: goto L53;
                case 1773576583: goto L45;
                case 1967277932: goto L37;
                case 2015998403: goto L29;
                default: goto L27;
            }
        L27:
            goto Lc5
        L29:
            java.lang.String r1 = "BANGLADESH"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L33
            goto Lc5
        L33:
            java.lang.String r2 = "BD"
            goto Ld5
        L37:
            java.lang.String r1 = "BRAZIL"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L41
            goto Lc5
        L41:
            java.lang.String r2 = "BR"
            goto Ld5
        L45:
            java.lang.String r1 = "THAILAND"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L4f
            goto Lc5
        L4f:
            java.lang.String r2 = "TH"
            goto Ld5
        L53:
            java.lang.String r1 = "PAKISTAN"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L5d
            goto Lc5
        L5d:
            java.lang.String r2 = "PK"
            goto Ld5
        L61:
            java.lang.String r1 = "SINGAPORE"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L6a
            goto Lc5
        L6a:
            java.lang.String r2 = "SG"
            goto Ld5
        L6e:
            java.lang.String r1 = "VIETNAM"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L77
            goto Lc5
        L77:
            java.lang.String r2 = "VN"
            goto Ld5
        L7b:
            java.lang.String r1 = "MALAYSIA"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L84
            goto Lc5
        L84:
            java.lang.String r2 = "MY"
            goto Ld5
        L87:
            java.lang.String r1 = "INDIA"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto Lc5
            goto Ld5
        L90:
            java.lang.String r1 = "IN"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto Ld5
            goto Lc5
        L99:
            java.lang.String r1 = "PHILIPPINES"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto La2
            goto Lc5
        La2:
            java.lang.String r2 = "PH"
            goto Ld5
        La5:
            java.lang.String r1 = "UNITED STATES"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto Lae
            goto Lc5
        Lae:
            java.lang.String r2 = "US"
            goto Ld5
        Lb1:
            java.lang.String r1 = "MIDDLE EAST"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto Lba
            goto Lc5
        Lba:
            java.lang.String r2 = "ME"
            goto Ld5
        Lbd:
            java.lang.String r1 = "INDONESIA"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto Ld3
        Lc5:
            java.util.Set r1 = p1.AbstractC0702b.f5969a
            boolean r1 = r1.contains(r3)
            if (r1 == 0) goto Lce
            r0 = r3
        Lce:
            if (r0 != 0) goto Ld1
            goto Ld5
        Ld1:
            r2 = r0
            goto Ld5
        Ld3:
            java.lang.String r2 = "ID"
        Ld5:
            return r2
    }

    public static java.lang.Integer c(org.json.JSONObject r4, java.lang.String... r5) {
            int r0 = r5.length
            r1 = 0
        L2:
            if (r1 >= r0) goto L21
            r2 = r5[r1]
            boolean r3 = r4.has(r2)
            if (r3 == 0) goto L1e
            boolean r3 = r4.isNull(r2)
            if (r3 != 0) goto L1e
            r3 = -1
            int r2 = r4.optInt(r2, r3)
            if (r2 < 0) goto L1e
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            return r4
        L1e:
            int r1 = r1 + 1
            goto L2
        L21:
            r4 = 0
            return r4
    }

    public static p1.C0716p d(java.lang.String r27) {
            java.lang.CharSequence r0 = L1.g.D0(r27)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "<this>"
            D1.i.e(r0, r1)
            java.lang.String r1 = "\ufeff"
            r2 = 0
            boolean r1 = L1.n.o0(r0, r1, r2)
            r3 = 1
            if (r1 == 0) goto L20
            java.lang.String r0 = r0.substring(r3)
            java.lang.String r1 = "substring(...)"
            D1.i.d(r0, r1)
        L20:
            java.lang.CharSequence r0 = L1.g.D0(r0)
            java.lang.String r0 = r0.toString()
            int r1 = r0.length()
            if (r1 == 0) goto L3af
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.lang.String r5 = "{"
            boolean r6 = L1.n.o0(r0, r5, r2)
            java.lang.String r7 = "Invalid JSON format"
            java.lang.String r8 = "accountId"
            java.lang.String r9 = "account_id"
            java.lang.String r10 = "uid"
            if (r6 == 0) goto L98
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L92
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L92
            java.lang.String r0 = "accounts"
            org.json.JSONArray r0 = r6.optJSONArray(r0)
            if (r0 != 0) goto L5b
            java.lang.String r0 = "data"
            org.json.JSONArray r0 = r6.optJSONArray(r0)
        L5b:
            if (r0 == 0) goto L73
            int r6 = r0.length()
            r7 = r2
        L62:
            if (r7 >= r6) goto L70
            org.json.JSONObject r11 = r0.optJSONObject(r7)
            if (r11 == 0) goto L6d
            r1.add(r11)
        L6d:
            int r7 = r7 + 1
            goto L62
        L70:
            r6 = r3
            goto L15f
        L73:
            boolean r0 = r6.has(r10)
            if (r0 != 0) goto L8e
            boolean r0 = r6.has(r9)
            if (r0 != 0) goto L8e
            boolean r0 = r6.has(r8)
            if (r0 == 0) goto L86
            goto L8e
        L86:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "No accounts found in JSON"
            r0.<init>(r1)
            throw r0
        L8e:
            r1.add(r6)
            goto L70
        L92:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r7)
            throw r0
        L98:
            java.lang.String r6 = "["
            boolean r6 = L1.n.o0(r0, r6, r2)
            if (r6 == 0) goto Lbe
            org.json.JSONArray r6 = new org.json.JSONArray     // Catch: java.lang.Throwable -> Lb8
            r6.<init>(r0)     // Catch: java.lang.Throwable -> Lb8
            int r0 = r6.length()
            r7 = r2
        Laa:
            if (r7 >= r0) goto L70
            org.json.JSONObject r11 = r6.optJSONObject(r7)
            if (r11 == 0) goto Lb5
            r1.add(r11)
        Lb5:
            int r7 = r7 + 1
            goto Laa
        Lb8:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r7)
            throw r0
        Lbe:
            java.util.List r0 = L1.g.w0(r0)
            java.util.ArrayList r6 = new java.util.ArrayList
            int r7 = s1.n.K(r0)
            r6.<init>(r7)
            java.util.Iterator r0 = r0.iterator()
        Lcf:
            boolean r7 = r0.hasNext()
            if (r7 == 0) goto Le7
            java.lang.Object r7 = r0.next()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.CharSequence r7 = L1.g.D0(r7)
            java.lang.String r7 = r7.toString()
            r6.add(r7)
            goto Lcf
        Le7:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r6 = r6.iterator()
        Lf0:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L10f
            java.lang.Object r7 = r6.next()
            r11 = r7
            java.lang.String r11 = (java.lang.String) r11
            int r12 = r11.length()
            if (r12 <= 0) goto Lf0
            java.lang.String r12 = "#"
            boolean r11 = L1.n.o0(r11, r12, r2)
            if (r11 != 0) goto Lf0
            r0.add(r7)
            goto Lf0
        L10f:
            boolean r6 = r0.isEmpty()
            if (r6 != 0) goto L159
            boolean r6 = r0.isEmpty()
            if (r6 == 0) goto L11c
            goto L13b
        L11c:
            java.util.Iterator r6 = r0.iterator()
        L120:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L13b
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            boolean r11 = L1.n.o0(r7, r5, r2)
            if (r11 == 0) goto L159
            java.lang.String r11 = "}"
            boolean r7 = r7.endsWith(r11)
            if (r7 == 0) goto L159
            goto L120
        L13b:
            java.util.Iterator r6 = r0.iterator()     // Catch: java.lang.Throwable -> L156
        L13f:
            boolean r7 = r6.hasNext()     // Catch: java.lang.Throwable -> L156
            if (r7 == 0) goto L154
            java.lang.Object r7 = r6.next()     // Catch: java.lang.Throwable -> L156
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L156
            org.json.JSONObject r11 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L156
            r11.<init>(r7)     // Catch: java.lang.Throwable -> L156
            r1.add(r11)     // Catch: java.lang.Throwable -> L156
            goto L13f
        L154:
            r6 = r3
            goto L15a
        L156:
            r1.clear()
        L159:
            r6 = r2
        L15a:
            if (r6 != 0) goto L15f
            r4.addAll(r0)
        L15f:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.HashSet r7 = new java.util.HashSet
            r7.<init>()
            r13 = 3
            r14 = 128(0x80, float:1.8E-43)
            r15 = 64
            if (r6 == 0) goto L273
            java.util.Iterator r1 = r1.iterator()
            r4 = r2
            r5 = r4
        L176:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L39b
            java.lang.Object r6 = r1.next()
            org.json.JSONObject r6 = (org.json.JSONObject) r6
            java.lang.String r11 = "user_id"
            java.lang.String r2 = "userId"
            java.lang.String[] r2 = new java.lang.String[]{r10, r9, r8, r11, r2}
            java.lang.String r2 = a(r6, r2)
            java.lang.String r18 = L1.g.C0(r2, r15)
            java.lang.String r2 = "password"
            java.lang.String r11 = "pass"
            java.lang.String r12 = "pwd"
            java.lang.String[] r2 = new java.lang.String[]{r2, r11, r12}
            java.lang.String r2 = a(r6, r2)
            java.lang.String r19 = L1.g.C0(r2, r14)
            boolean r2 = L1.g.v0(r18)
            if (r2 != 0) goto L24d
            boolean r2 = L1.g.v0(r19)
            if (r2 == 0) goto L1b2
            goto L24d
        L1b2:
            java.lang.String r2 = "player_name"
            java.lang.String r11 = "playerName"
            java.lang.String r12 = "name"
            java.lang.String r14 = "nickname"
            java.lang.String[] r2 = new java.lang.String[]{r12, r14, r2, r11}
            java.lang.String r2 = a(r6, r2)
            java.lang.String r20 = L1.g.C0(r2, r15)
            java.lang.String r2 = "region"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            java.lang.String r2 = a(r6, r2)
            java.lang.String r21 = b(r2)
            java.lang.String r2 = "honor_score"
            java.lang.String r11 = "honorScore"
            java.lang.String r12 = "honor"
            java.lang.String[] r2 = new java.lang.String[]{r2, r11, r12}
            java.lang.Integer r22 = c(r6, r2)
            java.lang.String r2 = "br_rank"
            java.lang.String r11 = "brRank"
            java.lang.String r12 = "rank"
            java.lang.String[] r2 = new java.lang.String[]{r2, r11, r12}
            java.lang.Integer r23 = c(r6, r2)
            java.lang.String r2 = "level"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            java.lang.Integer r24 = c(r6, r2)
            java.lang.String r2 = "ingame_id"
            java.lang.String r11 = "ingameId"
            java.lang.String r12 = "ingame"
            java.lang.String[] r2 = new java.lang.String[]{r2, r11, r12}
            r11 = 0
        L205:
            if (r11 >= r13) goto L22c
            r12 = r2[r11]
            boolean r14 = r6.has(r12)
            if (r14 == 0) goto L228
            boolean r14 = r6.isNull(r12)
            if (r14 != 0) goto L228
            r13 = -1
            long r12 = r6.optLong(r12, r13)
            r25 = 0
            int r14 = (r12 > r25 ? 1 : (r12 == r25 ? 0 : -1))
            if (r14 <= 0) goto L228
            java.lang.Long r2 = java.lang.Long.valueOf(r12)
            r25 = r2
            goto L22e
        L228:
            int r11 = r11 + 1
            r13 = 3
            goto L205
        L22c:
            r25 = 0
        L22e:
            java.lang.String r2 = "enabled"
            boolean r11 = r6.has(r2)
            if (r11 == 0) goto L243
            boolean r11 = r6.isNull(r2)
            if (r11 != 0) goto L243
            boolean r2 = r6.optBoolean(r2, r3)
            r26 = r2
            goto L245
        L243:
            r26 = r3
        L245:
            p1.J r2 = new p1.J
            r17 = r2
            r17.<init>(r18, r19, r20, r21, r22, r23, r24, r25, r26)
            goto L24e
        L24d:
            r2 = 0
        L24e:
            if (r2 != 0) goto L253
        L250:
            int r4 = r4 + 1
            goto L26d
        L253:
            java.lang.String r6 = r2.f5952a
            boolean r11 = r7.contains(r6)
            if (r11 == 0) goto L25c
            goto L250
        L25c:
            int r11 = r0.size()
            r12 = 40
            if (r11 < r12) goto L267
            int r5 = r5 + 1
            goto L26d
        L267:
            r7.add(r6)
            r0.add(r2)
        L26d:
            r2 = 0
            r13 = 3
            r14 = 128(0x80, float:1.8E-43)
            goto L176
        L273:
            java.util.Iterator r1 = r4.iterator()
            r2 = 0
            r4 = 0
        L279:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L39a
            java.lang.Object r6 = r1.next()
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r8 = "|"
            r9 = 0
            boolean r10 = L1.g.q0(r6, r8, r9)
            java.lang.String r11 = ":"
            if (r10 == 0) goto L291
            goto L2a7
        L291:
            java.lang.String r8 = "\t"
            boolean r10 = L1.g.q0(r6, r8, r9)
            if (r10 == 0) goto L29a
            goto L2a7
        L29a:
            boolean r8 = L1.g.q0(r6, r11, r9)
            if (r8 == 0) goto L373
            boolean r8 = L1.n.o0(r6, r5, r9)
            if (r8 != 0) goto L36e
            r8 = r11
        L2a7:
            boolean r9 = r8.equals(r11)
            r10 = 2
            if (r9 == 0) goto L2db
            java.lang.String[] r8 = new java.lang.String[]{r11}
            java.util.List r6 = L1.g.z0(r6, r8, r10, r10)
            java.util.ArrayList r8 = new java.util.ArrayList
            int r9 = s1.n.K(r6)
            r8.<init>(r9)
            java.util.Iterator r6 = r6.iterator()
        L2c3:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L30a
            java.lang.Object r9 = r6.next()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.CharSequence r9 = L1.g.D0(r9)
            java.lang.String r9 = r9.toString()
            r8.add(r9)
            goto L2c3
        L2db:
            java.lang.String[] r8 = new java.lang.String[]{r8}
            r9 = 6
            r11 = 0
            java.util.List r6 = L1.g.z0(r6, r8, r11, r9)
            java.util.ArrayList r8 = new java.util.ArrayList
            int r9 = s1.n.K(r6)
            r8.<init>(r9)
            java.util.Iterator r6 = r6.iterator()
        L2f2:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L30a
            java.lang.Object r9 = r6.next()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.CharSequence r9 = L1.g.D0(r9)
            java.lang.String r9 = r9.toString()
            r8.add(r9)
            goto L2f2
        L30a:
            int r6 = r8.size()
            if (r6 >= r10) goto L316
            r6 = 0
            r8 = 0
            r9 = 3
            r11 = 128(0x80, float:1.8E-43)
            goto L375
        L316:
            r6 = 0
            java.lang.Object r9 = r8.get(r6)
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r17 = L1.g.C0(r9, r15)
            java.lang.Object r9 = r8.get(r3)
            java.lang.String r9 = (java.lang.String) r9
            r11 = 128(0x80, float:1.8E-43)
            java.lang.String r18 = L1.g.C0(r9, r11)
            boolean r9 = L1.g.v0(r17)
            if (r9 != 0) goto L339
            boolean r9 = L1.g.v0(r18)
            if (r9 == 0) goto L33b
        L339:
            r9 = 3
            goto L36c
        L33b:
            java.lang.Object r9 = s1.l.R(r10, r8)
            java.lang.String r9 = (java.lang.String) r9
            if (r9 == 0) goto L348
            java.lang.String r9 = L1.g.C0(r9, r15)
            goto L349
        L348:
            r9 = 0
        L349:
            if (r9 != 0) goto L34d
            java.lang.String r9 = ""
        L34d:
            r19 = r9
            r9 = 3
            java.lang.Object r8 = s1.l.R(r9, r8)
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r20 = b(r8)
            p1.J r8 = new p1.J
            r22 = 0
            r25 = 1
            r21 = 0
            r23 = 0
            r24 = 0
            r16 = r8
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25)
            goto L375
        L36c:
            r8 = 0
            goto L375
        L36e:
            r6 = 0
        L36f:
            r9 = 3
            r11 = 128(0x80, float:1.8E-43)
            goto L36c
        L373:
            r6 = r9
            goto L36f
        L375:
            if (r8 != 0) goto L37d
        L377:
            int r4 = r4 + 1
            r13 = 40
            goto L279
        L37d:
            java.lang.String r10 = r8.f5952a
            boolean r12 = r7.contains(r10)
            if (r12 == 0) goto L386
            goto L377
        L386:
            int r12 = r0.size()
            r13 = 40
            if (r12 < r13) goto L392
            int r2 = r2 + 1
            goto L279
        L392:
            r7.add(r10)
            r0.add(r8)
            goto L279
        L39a:
            r5 = r2
        L39b:
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L3a7
            p1.p r1 = new p1.p
            r1.<init>(r0, r4, r5)
            return r1
        L3a7:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "No valid accounts found in file"
            r0.<init>(r1)
            throw r0
        L3af:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "File is empty"
            r0.<init>(r1)
            throw r0
    }
}
