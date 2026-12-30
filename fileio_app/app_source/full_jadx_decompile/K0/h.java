package K0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class h {

    /* renamed from: b  reason: collision with root package name */
    public static final K0.h f1830b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final K0.h f1831c = null;

    /* renamed from: d  reason: collision with root package name */
    public static final K0.h f1832d = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f1833a;

    static {
            K0.h r0 = new K0.h
            r1 = 0
            r0.<init>(r1)
            K0.h.f1830b = r0
            K0.h r0 = new K0.h
            r1 = 1
            r0.<init>(r1)
            K0.h.f1831c = r0
            K0.h r0 = new K0.h
            r1 = 2
            r0.<init>(r1)
            K0.h.f1832d = r0
            return
    }

    public h(int r1) {
            r0 = this;
            r0.<init>()
            r0.f1833a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof K0.h
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            K0.h r4 = (K0.h) r4
            int r4 = r4.f1833a
            int r1 = r3.f1833a
            if (r1 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f1833a
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            int r0 = r3.f1833a
            if (r0 != 0) goto L7
            java.lang.String r0 = "TextDecoration.None"
            return r0
        L7:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = r0 & 1
            if (r2 == 0) goto L15
            java.lang.String r2 = "Underline"
            r1.add(r2)
        L15:
            r0 = r0 & 2
            if (r0 == 0) goto L1e
            java.lang.String r0 = "LineThrough"
            r1.add(r0)
        L1e:
            int r0 = r1.size()
            r2 = 1
            if (r0 != r2) goto L3b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "TextDecoration."
            r0.<init>(r2)
            r2 = 0
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        L3b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "TextDecoration["
            r0.<init>(r2)
            java.lang.String r2 = ", "
            java.lang.String r1 = i0.c.q(r2, r1)
            r0.append(r1)
            r1 = 93
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
