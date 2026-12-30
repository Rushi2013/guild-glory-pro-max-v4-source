package A0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class v implements java.util.Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f289a;

    public /* synthetic */ v(int r1) {
            r0 = this;
            r0.f289a = r1
            r0.<init>()
            return
    }

    @Override // java.util.Comparator
    public final int compare(java.lang.Object r5, java.lang.Object r6) {
            r4 = this;
            int r0 = r4.f289a
            switch(r0) {
                case 0: goto L64;
                case 1: goto L57;
                case 2: goto L38;
                case 3: goto L12;
                default: goto L5;
            }
        L5:
            r0.H r0 = r0.H.f6596f
            java.lang.Object r5 = r0.invoke(r5, r6)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            return r5
        L12:
            q0.D r5 = (q0.C0743D) r5
            q0.D r6 = (q0.C0743D) r6
            q0.K r0 = r5.f6121z
            q0.J r0 = r0.f6196r
            float r0 = r0.f6154A
            q0.K r1 = r6.f6121z
            q0.J r1 = r1.f6196r
            float r1 = r1.f6154A
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 != 0) goto L33
            int r5 = r5.t()
            int r6 = r6.t()
            int r5 = D1.i.f(r5, r6)
            goto L37
        L33:
            int r5 = java.lang.Float.compare(r0, r1)
        L37:
            return r5
        L38:
            byte[] r5 = (byte[]) r5
            byte[] r6 = (byte[]) r6
            int r0 = r5.length
            int r1 = r6.length
            if (r0 == r1) goto L44
            int r5 = r5.length
            int r6 = r6.length
            int r5 = r5 - r6
            goto L56
        L44:
            r0 = 0
            r1 = r0
        L46:
            int r2 = r5.length
            if (r1 >= r2) goto L55
            r2 = r5[r1]
            r3 = r6[r1]
            if (r2 == r3) goto L52
            int r5 = r2 - r3
            goto L56
        L52:
            int r1 = r1 + 1
            goto L46
        L55:
            r5 = r0
        L56:
            return r5
        L57:
            G.O r5 = (G.O) r5
            G.O r6 = (G.O) r6
            int r5 = r5.f1391b
            int r6 = r6.f1391b
            int r5 = D1.i.f(r5, r6)
            return r5
        L64:
            r1.g r5 = (r1.C0865g) r5
            r1.g r6 = (r1.C0865g) r6
            java.lang.Object r0 = r5.f7012e
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            java.lang.Object r5 = r5.f7011d
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            int r0 = r0 - r5
            java.lang.Object r5 = r6.f7012e
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            java.lang.Object r6 = r6.f7011d
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            int r5 = r5 - r6
            int r0 = r0 - r5
            return r0
    }
}
