package j;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    public final int f4281a;

    /* renamed from: b  reason: collision with root package name */
    public final A.Z f4282b;

    /* renamed from: c  reason: collision with root package name */
    public final E0.a f4283c;

    /* renamed from: d  reason: collision with root package name */
    public int f4284d;

    /* renamed from: e  reason: collision with root package name */
    public int f4285e;

    /* renamed from: f  reason: collision with root package name */
    public int f4286f;

    public o(int r2) {
            r1 = this;
            r1.<init>()
            r1.f4281a = r2
            if (r2 <= 0) goto L1a
            A.Z r2 = new A.Z
            r0 = 22
            r2.<init>(r0)
            r1.f4282b = r2
            E0.a r2 = new E0.a
            r0 = 24
            r2.<init>(r0)
            r1.f4283c = r2
            return
        L1a:
            java.lang.String r2 = "maxSize <= 0"
            k.AbstractC0389a.c(r2)
            r2 = 0
            throw r2
    }

    public final java.lang.Object a(java.lang.Object r3) {
            r2 = this;
            java.lang.String r0 = "key"
            D1.i.e(r3, r0)
            E0.a r0 = r2.f4283c
            monitor-enter(r0)
            A.Z r1 = r2.f4282b     // Catch: java.lang.Throwable -> L1f
            r1.getClass()     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r1 = r1.f81e     // Catch: java.lang.Throwable -> L1f
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r3 = r1.get(r3)     // Catch: java.lang.Throwable -> L1f
            if (r3 == 0) goto L21
            int r1 = r2.f4285e     // Catch: java.lang.Throwable -> L1f
            int r1 = r1 + 1
            r2.f4285e = r1     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r0)
            return r3
        L1f:
            r3 = move-exception
            goto L2a
        L21:
            int r3 = r2.f4286f     // Catch: java.lang.Throwable -> L1f
            int r3 = r3 + 1
            r2.f4286f = r3     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r0)
            r3 = 0
            return r3
        L2a:
            monitor-exit(r0)
            throw r3
    }

    public final void b(java.lang.Object r5, java.lang.Object r6) {
            r4 = this;
            java.lang.String r0 = "key"
            D1.i.e(r5, r0)
            E0.a r0 = r4.f4283c
            monitor-enter(r0)
            int r1 = r4.f4284d     // Catch: java.lang.Throwable -> L24
            int r1 = r1 + 1
            r4.f4284d = r1     // Catch: java.lang.Throwable -> L24
            A.Z r1 = r4.f4282b     // Catch: java.lang.Throwable -> L24
            r1.getClass()     // Catch: java.lang.Throwable -> L24
            java.lang.Object r1 = r1.f81e     // Catch: java.lang.Throwable -> L24
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1     // Catch: java.lang.Throwable -> L24
            java.lang.Object r5 = r1.put(r5, r6)     // Catch: java.lang.Throwable -> L24
            if (r5 == 0) goto L27
            int r5 = r4.f4284d     // Catch: java.lang.Throwable -> L24
            int r5 = r5 + (-1)
            r4.f4284d = r5     // Catch: java.lang.Throwable -> L24
            goto L27
        L24:
            r5 = move-exception
            goto Lc3
        L27:
            monitor-exit(r0)
            int r5 = r4.f4281a
        L2a:
            E0.a r6 = r4.f4283c
            monitor-enter(r6)
            int r0 = r4.f4284d     // Catch: java.lang.Throwable -> L42
            if (r0 < 0) goto Lb9
            A.Z r0 = r4.f4282b     // Catch: java.lang.Throwable -> L42
            java.lang.Object r0 = r0.f81e     // Catch: java.lang.Throwable -> L42
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0     // Catch: java.lang.Throwable -> L42
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L45
            int r0 = r4.f4284d     // Catch: java.lang.Throwable -> L42
            if (r0 != 0) goto Lb9
            goto L45
        L42:
            r5 = move-exception
            goto Lc1
        L45:
            int r0 = r4.f4284d     // Catch: java.lang.Throwable -> L42
            if (r0 <= r5) goto Lb7
            A.Z r0 = r4.f4282b     // Catch: java.lang.Throwable -> L42
            java.lang.Object r0 = r0.f81e     // Catch: java.lang.Throwable -> L42
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0     // Catch: java.lang.Throwable -> L42
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L56
            goto Lb7
        L56:
            A.Z r0 = r4.f4282b     // Catch: java.lang.Throwable -> L42
            java.lang.Object r0 = r0.f81e     // Catch: java.lang.Throwable -> L42
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0     // Catch: java.lang.Throwable -> L42
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = "map.entries"
            D1.i.d(r0, r1)     // Catch: java.lang.Throwable -> L42
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Throwable -> L42
            boolean r1 = r0 instanceof java.util.List     // Catch: java.lang.Throwable -> L42
            r2 = 0
            if (r1 == 0) goto L7b
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L42
            boolean r1 = r0.isEmpty()     // Catch: java.lang.Throwable -> L42
            if (r1 == 0) goto L75
            goto L8a
        L75:
            r1 = 0
            java.lang.Object r2 = r0.get(r1)     // Catch: java.lang.Throwable -> L42
            goto L8a
        L7b:
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L42
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L42
            if (r1 != 0) goto L86
            goto L8a
        L86:
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L42
        L8a:
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> L42
            if (r2 != 0) goto L90
            monitor-exit(r6)
            goto Lb8
        L90:
            java.lang.Object r0 = r2.getKey()     // Catch: java.lang.Throwable -> L42
            java.lang.Object r1 = r2.getValue()     // Catch: java.lang.Throwable -> L42
            A.Z r2 = r4.f4282b     // Catch: java.lang.Throwable -> L42
            r2.getClass()     // Catch: java.lang.Throwable -> L42
            java.lang.String r3 = "key"
            D1.i.e(r0, r3)     // Catch: java.lang.Throwable -> L42
            java.lang.Object r2 = r2.f81e     // Catch: java.lang.Throwable -> L42
            java.util.LinkedHashMap r2 = (java.util.LinkedHashMap) r2     // Catch: java.lang.Throwable -> L42
            r2.remove(r0)     // Catch: java.lang.Throwable -> L42
            int r0 = r4.f4284d     // Catch: java.lang.Throwable -> L42
            java.lang.String r2 = "value"
            D1.i.e(r1, r2)     // Catch: java.lang.Throwable -> L42
            int r0 = r0 + (-1)
            r4.f4284d = r0     // Catch: java.lang.Throwable -> L42
            monitor-exit(r6)
            goto L2a
        Lb7:
            monitor-exit(r6)
        Lb8:
            return
        Lb9:
            java.lang.String r5 = "LruCache.sizeOf() is reporting inconsistent results!"
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L42
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L42
            throw r0     // Catch: java.lang.Throwable -> L42
        Lc1:
            monitor-exit(r6)
            throw r5
        Lc3:
            monitor-exit(r0)
            throw r5
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.String r0 = "LruCache[maxSize="
            E0.a r1 = r4.f4283c
            monitor-enter(r1)
            int r2 = r4.f4285e     // Catch: java.lang.Throwable -> L10
            int r3 = r4.f4286f     // Catch: java.lang.Throwable -> L10
            int r3 = r3 + r2
            if (r3 == 0) goto L12
            int r2 = r2 * 100
            int r2 = r2 / r3
            goto L13
        L10:
            r0 = move-exception
            goto L44
        L12:
            r2 = 0
        L13:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L10
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L10
            int r0 = r4.f4281a     // Catch: java.lang.Throwable -> L10
            r3.append(r0)     // Catch: java.lang.Throwable -> L10
            java.lang.String r0 = ",hits="
            r3.append(r0)     // Catch: java.lang.Throwable -> L10
            int r0 = r4.f4285e     // Catch: java.lang.Throwable -> L10
            r3.append(r0)     // Catch: java.lang.Throwable -> L10
            java.lang.String r0 = ",misses="
            r3.append(r0)     // Catch: java.lang.Throwable -> L10
            int r0 = r4.f4286f     // Catch: java.lang.Throwable -> L10
            r3.append(r0)     // Catch: java.lang.Throwable -> L10
            java.lang.String r0 = ",hitRate="
            r3.append(r0)     // Catch: java.lang.Throwable -> L10
            r3.append(r2)     // Catch: java.lang.Throwable -> L10
            java.lang.String r0 = "%]"
            r3.append(r0)     // Catch: java.lang.Throwable -> L10
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)
            return r0
        L44:
            monitor-exit(r1)
            throw r0
    }
}
