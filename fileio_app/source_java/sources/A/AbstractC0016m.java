package A;
/* renamed from: A.m  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract /* synthetic */ class AbstractC0016m {
    public static int a(float r0, int r1, int r2) {
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 + r1
            int r0 = r0 * r2
            return r0
    }

    public static int b(int r0, int r1, long r2) {
            int r2 = java.lang.Long.hashCode(r2)
            int r2 = r2 + r0
            int r2 = r2 * r1
            return r2
    }

    public static int c(int r0, int r1, boolean r2) {
            int r2 = java.lang.Boolean.hashCode(r2)
            int r2 = r2 + r0
            int r2 = r2 * r1
            return r2
    }

    public static java.lang.String d(java.lang.String r1, int r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public static java.lang.String e(java.lang.String r1, int r2, java.lang.String r3, int r4) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r2)
            r0.append(r3)
            r0.append(r4)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public static java.lang.String f(java.lang.StringBuilder r0, float r1, char r2) {
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
    }

    public static java.lang.String g(java.lang.StringBuilder r0, int r1, char r2) {
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
    }

    public static java.lang.StringBuilder h(java.lang.String r1, int r2, java.lang.String r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r2)
            r0.append(r3)
            return r0
    }

    public static java.lang.StringBuilder i(java.lang.String r0, java.lang.String r1) {
            D1.i.d(r0, r1)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            return r0
    }

    public static void j(int r0, int r1, int r2, int r3, int r4) {
            Y.d.u(r0)
            Y.d.u(r1)
            Y.d.u(r2)
            Y.d.u(r3)
            Y.d.u(r4)
            return
    }

    public static void k(int r0, G.C0113p r1, int r2, q0.C0756h r3) {
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.e0(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1.b(r0, r3)
            return
    }

    public static void l(long r0, java.lang.StringBuilder r2, java.lang.String r3) {
            java.lang.String r0 = Z.C0218t.i(r0)
            r2.append(r0)
            r2.append(r3)
            return
    }

    public static /* synthetic */ void m(java.lang.Object r0) {
            if (r0 != 0) goto L3
            return
        L3:
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
    }

    public static void n(java.lang.StringBuilder r0, int r1, java.lang.String r2, java.lang.String r3, java.lang.String r4) {
            r0.append(r1)
            r0.append(r2)
            r0.append(r3)
            r0.append(r4)
            return
    }

    public static void o(java.lang.StringBuilder r0, int r1, java.lang.String r2, java.lang.String r3, java.lang.String r4) {
            r0.append(r1)
            r0.append(r2)
            r0.append(r3)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            G.C0089d.S(r0)
            r0 = 0
            throw r0
    }

    public static /* synthetic */ java.lang.String p(int r1) {
            r0 = 1
            if (r1 == r0) goto L12
            r0 = 2
            if (r1 == r0) goto Lf
            r0 = 3
            if (r1 == r0) goto Lc
            java.lang.String r1 = "null"
            return r1
        Lc:
            java.lang.String r1 = "DROP_LATEST"
            return r1
        Lf:
            java.lang.String r1 = "DROP_OLDEST"
            return r1
        L12:
            java.lang.String r1 = "SUSPEND"
            return r1
    }

    public static /* synthetic */ java.lang.String q(int r1) {
            r0 = 1
            if (r1 == r0) goto L1e
            r0 = 2
            if (r1 == r0) goto L1b
            r0 = 3
            if (r1 == r0) goto L18
            r0 = 4
            if (r1 == r0) goto L15
            r0 = 5
            if (r1 == r0) goto L12
            java.lang.String r1 = "null"
            return r1
        L12:
            java.lang.String r1 = "Idle"
            return r1
        L15:
            java.lang.String r1 = "LookaheadLayingOut"
            return r1
        L18:
            java.lang.String r1 = "LayingOut"
            return r1
        L1b:
            java.lang.String r1 = "LookaheadMeasuring"
            return r1
        L1e:
            java.lang.String r1 = "Measuring"
            return r1
    }
}
