package j;
/* renamed from: j.f  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0379f extends j.H implements java.util.Map {

    /* renamed from: g  reason: collision with root package name */
    public j.C0374a f4263g;

    /* renamed from: h  reason: collision with root package name */
    public j.C0376c f4264h;

    /* renamed from: i  reason: collision with root package name */
    public j.C0378e f4265i;

    @Override // java.util.Map
    public final java.util.Set entrySet() {
            r1 = this;
            j.a r0 = r1.f4263g
            if (r0 != 0) goto Lb
            j.a r0 = new j.a
            r0.<init>(r1)
            r1.f4263g = r0
        Lb:
            return r0
    }

    public final boolean i(java.util.Collection r2) {
            r1 = this;
            java.util.Iterator r2 = r2.iterator()
        L4:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L16
            java.lang.Object r0 = r2.next()
            boolean r0 = super.containsKey(r0)
            if (r0 != 0) goto L4
            r2 = 0
            return r2
        L16:
            r2 = 1
            return r2
    }

    public final boolean j(java.util.Collection r3) {
            r2 = this;
            int r0 = r2.f4247f
            java.util.Iterator r3 = r3.iterator()
        L6:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L14
            java.lang.Object r1 = r3.next()
            super.remove(r1)
            goto L6
        L14:
            int r3 = r2.f4247f
            if (r0 == r3) goto L1a
            r3 = 1
            goto L1b
        L1a:
            r3 = 0
        L1b:
            return r3
    }

    @Override // java.util.Map
    public final java.util.Set keySet() {
            r1 = this;
            j.c r0 = r1.f4264h
            if (r0 != 0) goto Lb
            j.c r0 = new j.c
            r0.<init>(r1)
            r1.f4264h = r0
        Lb:
            return r0
    }

    @Override // java.util.Map
    public final void putAll(java.util.Map r5) {
            r4 = this;
            int r0 = r4.f4247f
            int r1 = r5.size()
            int r1 = r1 + r0
            int r0 = r4.f4247f
            int[] r2 = r4.f4245d
            int r3 = r2.length
            if (r3 >= r1) goto L26
            int[] r2 = java.util.Arrays.copyOf(r2, r1)
            java.lang.String r3 = "copyOf(this, newSize)"
            D1.i.d(r2, r3)
            r4.f4245d = r2
            java.lang.Object[] r2 = r4.f4246e
            int r1 = r1 * 2
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r2, r1)
            D1.i.d(r1, r3)
            r4.f4246e = r1
        L26:
            int r1 = r4.f4247f
            if (r1 != r0) goto L4b
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L32:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L4a
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            r4.put(r1, r0)
            goto L32
        L4a:
            return
        L4b:
            java.util.ConcurrentModificationException r5 = new java.util.ConcurrentModificationException
            r5.<init>()
            throw r5
    }

    @Override // java.util.Map
    public final java.util.Collection values() {
            r1 = this;
            j.e r0 = r1.f4265i
            if (r0 != 0) goto Lb
            j.e r0 = new j.e
            r0.<init>(r1)
            r1.f4265i = r0
        Lb:
            return r0
    }
}
