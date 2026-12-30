package A;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class T implements o0.InterfaceC0529E {

    /* renamed from: a  reason: collision with root package name */
    public static final A.T f58a = null;

    static {
            A.T r0 = new A.T
            r0.<init>()
            A.T.f58a = r0
            return
    }

    @Override // o0.InterfaceC0529E
    public final o0.InterfaceC0530F c(o0.InterfaceC0531G r7, java.util.List r8, long r9) {
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r8.size()
            r0.<init>(r1)
            int r1 = r8.size()
            r2 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r4 = r2
        L13:
            if (r4 >= r1) goto L25
            java.lang.Object r5 = r8.get(r4)
            o0.D r5 = (o0.InterfaceC0528D) r5
            o0.M r5 = r5.a(r9)
            r0.add(r5)
            int r4 = r4 + 1
            goto L13
        L25:
            int r8 = r0.size()
            r9 = r2
            r10 = r3
        L2b:
            if (r9 >= r8) goto L44
            java.lang.Object r1 = r0.get(r9)
            o0.M r1 = (o0.AbstractC0537M) r1
            int r10 = r10.intValue()
            int r1 = r1.f5239d
            int r10 = java.lang.Math.max(r10, r1)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            int r9 = r9 + 1
            goto L2b
        L44:
            int r8 = r10.intValue()
            int r9 = r0.size()
        L4c:
            if (r2 >= r9) goto L65
            java.lang.Object r10 = r0.get(r2)
            o0.M r10 = (o0.AbstractC0537M) r10
            int r1 = r3.intValue()
            int r10 = r10.f5240e
            int r10 = java.lang.Math.max(r1, r10)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r10)
            int r2 = r2 + 1
            goto L4c
        L65:
            int r9 = r3.intValue()
            A.S r10 = new A.S
            r1 = 0
            r10.<init>(r1, r0)
            s1.u r0 = s1.u.f7170d
            o0.F r7 = r7.s(r8, r9, r0, r10)
            return r7
    }
}
