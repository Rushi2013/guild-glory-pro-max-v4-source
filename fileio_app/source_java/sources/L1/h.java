package L1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class h extends F1.a {
    public static java.lang.String k0(java.lang.String r9) {
            java.lang.String r0 = "<this>"
            D1.i.e(r9, r0)
            java.util.List r1 = L1.g.w0(r9)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r3 = r1.iterator()
        L12:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L29
            java.lang.Object r4 = r3.next()
            r5 = r4
            java.lang.String r5 = (java.lang.String) r5
            boolean r5 = L1.g.v0(r5)
            if (r5 != 0) goto L12
            r2.add(r4)
            goto L12
        L29:
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = s1.n.K(r2)
            r3.<init>(r4)
            java.util.Iterator r2 = r2.iterator()
        L36:
            boolean r4 = r2.hasNext()
            r5 = 0
            if (r4 == 0) goto L67
            java.lang.Object r4 = r2.next()
            java.lang.String r4 = (java.lang.String) r4
            int r6 = r4.length()
        L47:
            r7 = -1
            if (r5 >= r6) goto L58
            char r8 = r4.charAt(r5)
            boolean r8 = i0.c.C(r8)
            if (r8 != 0) goto L55
            goto L59
        L55:
            int r5 = r5 + 1
            goto L47
        L58:
            r5 = r7
        L59:
            if (r5 != r7) goto L5f
            int r5 = r4.length()
        L5f:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            r3.add(r4)
            goto L36
        L67:
            java.lang.Comparable r2 = s1.l.X(r3)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L74
            int r2 = r2.intValue()
            goto L75
        L74:
            r2 = r5
        L75:
            int r9 = r9.length()
            r1.size()
            int r3 = s1.m.G(r1)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r1 = r1.iterator()
        L89:
            boolean r6 = r1.hasNext()
            r7 = 0
            if (r6 == 0) goto Le3
            java.lang.Object r6 = r1.next()
            int r8 = r5 + 1
            if (r5 < 0) goto Ldf
            java.lang.String r6 = (java.lang.String) r6
            if (r5 == 0) goto L9e
            if (r5 != r3) goto La5
        L9e:
            boolean r5 = L1.g.v0(r6)
            if (r5 == 0) goto La5
            goto Lbb
        La5:
            D1.i.e(r6, r0)
            if (r2 < 0) goto Lc2
            int r5 = r6.length()
            if (r2 <= r5) goto Lb1
            goto Lb2
        Lb1:
            r5 = r2
        Lb2:
            java.lang.String r7 = r6.substring(r5)
            java.lang.String r5 = "substring(...)"
            D1.i.d(r7, r5)
        Lbb:
            if (r7 == 0) goto Lc0
            r4.add(r7)
        Lc0:
            r5 = r8
            goto L89
        Lc2:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "Requested character count "
            r9.<init>(r0)
            r9.append(r2)
            java.lang.String r0 = " is less than zero."
            r9.append(r0)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r0.<init>(r9)
            throw r0
        Ldf:
            s1.m.J()
            throw r7
        Le3:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r9)
            r9 = 124(0x7c, float:1.74E-43)
            s1.l.T(r4, r0, r7, r9)
            java.lang.String r9 = r0.toString()
            java.lang.String r0 = "toString(...)"
            D1.i.d(r9, r0)
            return r9
    }
}
