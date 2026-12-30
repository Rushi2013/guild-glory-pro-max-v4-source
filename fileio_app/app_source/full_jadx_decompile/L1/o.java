package L1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class o extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ java.util.List f1940e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f1941f;

    public o(java.util.List r1, boolean r2) {
            r0 = this;
            r0.f1940e = r1
            r0.f1941f = r2
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r13, java.lang.Object r14) {
            r12 = this;
            java.lang.CharSequence r13 = (java.lang.CharSequence) r13
            java.lang.Number r14 = (java.lang.Number) r14
            int r14 = r14.intValue()
            java.lang.String r0 = "$this$$receiver"
            D1.i.e(r13, r0)
            java.util.List r0 = r12.f1940e
            r1 = 0
            r2 = 0
            boolean r9 = r12.f1941f
            r3 = 1
            if (r9 != 0) goto L4e
            int r4 = r0.size()
            if (r4 != r3) goto L4e
            int r4 = r0.size()
            if (r4 == 0) goto L46
            if (r4 != r3) goto L3e
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r3 = 4
            int r13 = L1.g.t0(r14, r3, r13, r0, r1)
            if (r13 >= 0) goto L33
            goto Lcd
        L33:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            r1.g r14 = new r1.g
            r14.<init>(r13, r0)
            goto Lce
        L3e:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "List has more than one element."
            r13.<init>(r14)
            throw r13
        L46:
            java.util.NoSuchElementException r13 = new java.util.NoSuchElementException
            java.lang.String r14 = "List is empty."
            r13.<init>(r14)
            throw r13
        L4e:
            I1.d r4 = new I1.d
            if (r14 >= 0) goto L53
            r14 = r1
        L53:
            int r1 = r13.length()
            r4.<init>(r14, r1, r3)
            boolean r1 = r13 instanceof java.lang.String
            int r10 = r4.f1771e
            if (r1 == 0) goto L9a
            if (r14 <= r10) goto L64
            goto Lcd
        L64:
            java.util.Iterator r1 = r0.iterator()
        L68:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L86
            java.lang.Object r11 = r1.next()
            r3 = r11
            java.lang.String r3 = (java.lang.String) r3
            r5 = r13
            java.lang.String r5 = (java.lang.String) r5
            int r7 = r3.length()
            r4 = 0
            r6 = r14
            r8 = r9
            boolean r3 = L1.n.l0(r3, r4, r5, r6, r7, r8)
            if (r3 == 0) goto L68
            goto L87
        L86:
            r11 = r2
        L87:
            java.lang.String r11 = (java.lang.String) r11
            if (r11 == 0) goto L95
            java.lang.Integer r13 = java.lang.Integer.valueOf(r14)
            r1.g r14 = new r1.g
            r14.<init>(r13, r11)
            goto Lce
        L95:
            if (r14 == r10) goto Lcd
            int r14 = r14 + 1
            goto L64
        L9a:
            if (r14 <= r10) goto L9d
            goto Lcd
        L9d:
            java.util.Iterator r1 = r0.iterator()
        La1:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto Lb9
            java.lang.Object r3 = r1.next()
            r4 = r3
            java.lang.String r4 = (java.lang.String) r4
            int r5 = r4.length()
            boolean r4 = L1.g.y0(r14, r5, r13, r4, r9)
            if (r4 == 0) goto La1
            goto Lba
        Lb9:
            r3 = r2
        Lba:
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto Lc8
            java.lang.Integer r13 = java.lang.Integer.valueOf(r14)
            r1.g r14 = new r1.g
            r14.<init>(r13, r3)
            goto Lce
        Lc8:
            if (r14 == r10) goto Lcd
            int r14 = r14 + 1
            goto L9d
        Lcd:
            r14 = r2
        Lce:
            if (r14 == 0) goto Le3
            java.lang.Object r13 = r14.f7012e
            java.lang.String r13 = (java.lang.String) r13
            int r13 = r13.length()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            r1.g r2 = new r1.g
            java.lang.Object r14 = r14.f7011d
            r2.<init>(r14, r13)
        Le3:
            return r2
    }
}
