package androidx.compose.foundation;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    public static final G.T0 f3442a = null;

    static {
            n.L r0 = n.L.f4955f
            G.T0 r1 = new G.T0
            r1.<init>(r0)
            androidx.compose.foundation.d.f3442a = r1
            return
    }

    public static final S.q a(q.C0735i r4, n.J r5) {
            S.n r0 = S.n.f2860a
            if (r5 != 0) goto L5
            return r0
        L5:
            boolean r1 = r5 instanceof n.O
            if (r1 == 0) goto L11
            androidx.compose.foundation.IndicationModifierElement r0 = new androidx.compose.foundation.IndicationModifierElement
            n.O r5 = (n.O) r5
            r0.<init>(r4, r5)
            return r0
        L11:
            r0.n r1 = r0.C0834n.f6859k
            A.J r2 = new A.J
            r3 = 2
            r2.<init>(r5, r3, r4)
            S.q r4 = S.a.b(r0, r1, r2)
            return r4
    }
}
