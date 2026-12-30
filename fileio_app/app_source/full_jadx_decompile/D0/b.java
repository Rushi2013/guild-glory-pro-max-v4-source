package D0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f909a;

    /* renamed from: b  reason: collision with root package name */
    public int f910b;

    /* renamed from: c  reason: collision with root package name */
    public int f911c;

    /* renamed from: d  reason: collision with root package name */
    public int f912d;

    /* renamed from: e  reason: collision with root package name */
    public final java.lang.Object f913e;

    /* renamed from: f  reason: collision with root package name */
    public java.lang.Object f914f;

    /* renamed from: g  reason: collision with root package name */
    public java.lang.Object f915g;

    public b() {
            r3 = this;
            r0 = 0
            r3.f909a = r0
            r3.<init>()
            E0.a r0 = new E0.a
            r1 = 4
            r0.<init>(r1)
            r3.f913e = r0
            java.util.HashMap r0 = new java.util.HashMap
            r1 = 0
            r2 = 1061158912(0x3f400000, float:0.75)
            r0.<init>(r1, r2)
            r3.f914f = r0
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r3.f915g = r0
            return
    }

    public b(c1.s r2) {
            r1 = this;
            r0 = 1
            r1.f909a = r0
            r1.<init>()
            r0 = 1
            r1.f910b = r0
            r1.f913e = r2
            r1.f914f = r2
            return
    }

    public java.lang.Object a(java.lang.Object r4) {
            r3 = this;
            java.lang.Object r0 = r3.f913e
            E0.a r0 = (E0.a) r0
            monitor-enter(r0)
            java.lang.Object r1 = r3.f914f     // Catch: java.lang.Throwable -> L25
            java.util.HashMap r1 = (java.util.HashMap) r1     // Catch: java.lang.Throwable -> L25
            java.lang.Object r1 = r1.get(r4)     // Catch: java.lang.Throwable -> L25
            if (r1 == 0) goto L27
            java.lang.Object r2 = r3.f915g     // Catch: java.lang.Throwable -> L25
            java.util.LinkedHashSet r2 = (java.util.LinkedHashSet) r2     // Catch: java.lang.Throwable -> L25
            r2.remove(r4)     // Catch: java.lang.Throwable -> L25
            java.lang.Object r2 = r3.f915g     // Catch: java.lang.Throwable -> L25
            java.util.LinkedHashSet r2 = (java.util.LinkedHashSet) r2     // Catch: java.lang.Throwable -> L25
            r2.add(r4)     // Catch: java.lang.Throwable -> L25
            int r4 = r3.f911c     // Catch: java.lang.Throwable -> L25
            int r4 = r4 + 1
            r3.f911c = r4     // Catch: java.lang.Throwable -> L25
            monitor-exit(r0)
            return r1
        L25:
            r4 = move-exception
            goto L30
        L27:
            int r4 = r3.f912d     // Catch: java.lang.Throwable -> L25
            int r4 = r4 + 1
            r3.f912d = r4     // Catch: java.lang.Throwable -> L25
            monitor-exit(r0)
            r4 = 0
            return r4
        L30:
            monitor-exit(r0)
            throw r4
    }

    public java.lang.Object b(java.lang.Object r5, java.lang.Object r6) {
            r4 = this;
            r0 = 0
            if (r5 == 0) goto Lfd
            if (r6 == 0) goto Lfd
            java.lang.Object r1 = r4.f913e
            E0.a r1 = (E0.a) r1
            monitor-enter(r1)
            int r2 = r4.e()     // Catch: java.lang.Throwable -> L25
            int r2 = r2 + 1
            r4.f910b = r2     // Catch: java.lang.Throwable -> L25
            java.lang.Object r2 = r4.f914f     // Catch: java.lang.Throwable -> L25
            java.util.HashMap r2 = (java.util.HashMap) r2     // Catch: java.lang.Throwable -> L25
            java.lang.Object r6 = r2.put(r5, r6)     // Catch: java.lang.Throwable -> L25
            if (r6 == 0) goto L28
            int r2 = r4.e()     // Catch: java.lang.Throwable -> L25
            int r2 = r2 + (-1)
            r4.f910b = r2     // Catch: java.lang.Throwable -> L25
            goto L28
        L25:
            r5 = move-exception
            goto Lfb
        L28:
            java.lang.Object r2 = r4.f915g     // Catch: java.lang.Throwable -> L25
            java.util.LinkedHashSet r2 = (java.util.LinkedHashSet) r2     // Catch: java.lang.Throwable -> L25
            boolean r2 = r2.contains(r5)     // Catch: java.lang.Throwable -> L25
            if (r2 == 0) goto L39
            java.lang.Object r2 = r4.f915g     // Catch: java.lang.Throwable -> L25
            java.util.LinkedHashSet r2 = (java.util.LinkedHashSet) r2     // Catch: java.lang.Throwable -> L25
            r2.remove(r5)     // Catch: java.lang.Throwable -> L25
        L39:
            java.lang.Object r2 = r4.f915g     // Catch: java.lang.Throwable -> L25
            java.util.LinkedHashSet r2 = (java.util.LinkedHashSet) r2     // Catch: java.lang.Throwable -> L25
            r2.add(r5)     // Catch: java.lang.Throwable -> L25
            monitor-exit(r1)
        L41:
            java.lang.Object r5 = r4.f913e
            E0.a r5 = (E0.a) r5
            monitor-enter(r5)
            int r1 = r4.e()     // Catch: java.lang.Throwable -> L5d
            if (r1 < 0) goto Lf1
            java.lang.Object r1 = r4.f914f     // Catch: java.lang.Throwable -> L5d
            java.util.HashMap r1 = (java.util.HashMap) r1     // Catch: java.lang.Throwable -> L5d
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L5d
            if (r1 == 0) goto L60
            int r1 = r4.e()     // Catch: java.lang.Throwable -> L5d
            if (r1 != 0) goto Lf1
            goto L60
        L5d:
            r6 = move-exception
            goto Lf9
        L60:
            java.lang.Object r1 = r4.f914f     // Catch: java.lang.Throwable -> L5d
            java.util.HashMap r1 = (java.util.HashMap) r1     // Catch: java.lang.Throwable -> L5d
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L5d
            java.lang.Object r2 = r4.f915g     // Catch: java.lang.Throwable -> L5d
            java.util.LinkedHashSet r2 = (java.util.LinkedHashSet) r2     // Catch: java.lang.Throwable -> L5d
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L5d
            if (r1 != r2) goto Lf1
            int r1 = r4.e()     // Catch: java.lang.Throwable -> L5d
            r2 = 16
            if (r1 <= r2) goto Le1
            java.lang.Object r1 = r4.f914f     // Catch: java.lang.Throwable -> L5d
            java.util.HashMap r1 = (java.util.HashMap) r1     // Catch: java.lang.Throwable -> L5d
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L5d
            if (r1 != 0) goto Le1
            java.lang.Object r1 = r4.f915g     // Catch: java.lang.Throwable -> L5d
            java.util.LinkedHashSet r1 = (java.util.LinkedHashSet) r1     // Catch: java.lang.Throwable -> L5d
            java.lang.String r2 = "<this>"
            D1.i.e(r1, r2)     // Catch: java.lang.Throwable -> L5d
            boolean r2 = r1 instanceof java.util.List     // Catch: java.lang.Throwable -> L5d
            if (r2 == 0) goto L98
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L5d
            java.lang.Object r1 = s1.l.P(r1)     // Catch: java.lang.Throwable -> L5d
            goto La6
        L98:
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L5d
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L5d
            if (r2 == 0) goto Ld9
            java.lang.Object r1 = r1.next()     // Catch: java.lang.Throwable -> L5d
        La6:
            java.lang.Object r2 = r4.f914f     // Catch: java.lang.Throwable -> L5d
            java.util.HashMap r2 = (java.util.HashMap) r2     // Catch: java.lang.Throwable -> L5d
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Throwable -> L5d
            if (r2 == 0) goto Ld1
            java.lang.Object r3 = r4.f914f     // Catch: java.lang.Throwable -> L5d
            java.util.HashMap r3 = (java.util.HashMap) r3     // Catch: java.lang.Throwable -> L5d
            java.util.Map r3 = D1.w.c(r3)     // Catch: java.lang.Throwable -> L5d
            r3.remove(r1)     // Catch: java.lang.Throwable -> L5d
            java.lang.Object r3 = r4.f915g     // Catch: java.lang.Throwable -> L5d
            java.util.LinkedHashSet r3 = (java.util.LinkedHashSet) r3     // Catch: java.lang.Throwable -> L5d
            D1.w.a(r3)     // Catch: java.lang.Throwable -> L5d
            r3.remove(r1)     // Catch: java.lang.Throwable -> L5d
            int r3 = r4.e()     // Catch: java.lang.Throwable -> L5d
            D1.i.b(r1)     // Catch: java.lang.Throwable -> L5d
            int r3 = r3 + (-1)
            r4.f910b = r3     // Catch: java.lang.Throwable -> L5d
            goto Le3
        Ld1:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L5d
            java.lang.String r0 = "inconsistent state"
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L5d
            throw r6     // Catch: java.lang.Throwable -> L5d
        Ld9:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException     // Catch: java.lang.Throwable -> L5d
            java.lang.String r0 = "Collection is empty."
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L5d
            throw r6     // Catch: java.lang.Throwable -> L5d
        Le1:
            r1 = r0
            r2 = r1
        Le3:
            monitor-exit(r5)
            if (r1 != 0) goto Le9
            if (r2 != 0) goto Le9
            return r6
        Le9:
            D1.i.b(r1)
            D1.i.b(r2)
            goto L41
        Lf1:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L5d
            java.lang.String r0 = "map/keySet size inconsistency"
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L5d
            throw r6     // Catch: java.lang.Throwable -> L5d
        Lf9:
            monitor-exit(r5)
            throw r6
        Lfb:
            monitor-exit(r1)
            throw r5
        Lfd:
            throw r0
    }

    public void c() {
            r1 = this;
            r0 = 1
            r1.f910b = r0
            java.lang.Object r0 = r1.f913e
            c1.s r0 = (c1.s) r0
            r1.f914f = r0
            r0 = 0
            r1.f912d = r0
            return
    }

    public boolean d() {
            r4 = this;
            java.lang.Object r0 = r4.f914f
            c1.s r0 = (c1.s) r0
            c1.u r0 = r0.f3943b
            d1.a r0 = r0.c()
            r1 = 6
            int r1 = r0.a(r1)
            r2 = 1
            if (r1 == 0) goto L1e
            java.nio.ByteBuffer r3 = r0.f3972b
            int r0 = r0.f3971a
            int r1 = r1 + r0
            byte r0 = r3.get(r1)
            if (r0 == 0) goto L1e
            return r2
        L1e:
            int r0 = r4.f911c
            r1 = 65039(0xfe0f, float:9.1139E-41)
            if (r0 != r1) goto L26
            return r2
        L26:
            r0 = 0
            return r0
    }

    public int e() {
            r2 = this;
            java.lang.Object r0 = r2.f913e
            E0.a r0 = (E0.a) r0
            monitor-enter(r0)
            int r1 = r2.f910b     // Catch: java.lang.Throwable -> L9
            monitor-exit(r0)
            return r1
        L9:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public java.lang.String toString() {
            r4 = this;
            int r0 = r4.f909a
            switch(r0) {
                case 0: goto La;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = super.toString()
            return r0
        La:
            java.lang.String r0 = "LruCache[maxSize=16,hits="
            java.lang.Object r1 = r4.f913e
            E0.a r1 = (E0.a) r1
            monitor-enter(r1)
            int r2 = r4.f911c     // Catch: java.lang.Throwable -> L1c
            int r3 = r4.f912d     // Catch: java.lang.Throwable -> L1c
            int r3 = r3 + r2
            if (r3 == 0) goto L1e
            int r2 = r2 * 100
            int r2 = r2 / r3
            goto L1f
        L1c:
            r0 = move-exception
            goto L46
        L1e:
            r2 = 0
        L1f:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1c
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L1c
            int r0 = r4.f911c     // Catch: java.lang.Throwable -> L1c
            r3.append(r0)     // Catch: java.lang.Throwable -> L1c
            java.lang.String r0 = ",misses="
            r3.append(r0)     // Catch: java.lang.Throwable -> L1c
            int r0 = r4.f912d     // Catch: java.lang.Throwable -> L1c
            r3.append(r0)     // Catch: java.lang.Throwable -> L1c
            java.lang.String r0 = ",hitRate="
            r3.append(r0)     // Catch: java.lang.Throwable -> L1c
            r3.append(r2)     // Catch: java.lang.Throwable -> L1c
            java.lang.String r0 = "%]"
            r3.append(r0)     // Catch: java.lang.Throwable -> L1c
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r1)
            return r0
        L46:
            monitor-exit(r1)
            throw r0
    }
}
