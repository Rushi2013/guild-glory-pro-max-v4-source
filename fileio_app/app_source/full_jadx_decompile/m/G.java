package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class G {

    /* renamed from: a  reason: collision with root package name */
    public final I.d f4665a;

    /* renamed from: b  reason: collision with root package name */
    public final G.C0102j0 f4666b;

    /* renamed from: c  reason: collision with root package name */
    public long f4667c;

    /* renamed from: d  reason: collision with root package name */
    public final G.C0102j0 f4668d;

    public G() {
            r4 = this;
            r4.<init>()
            I.d r0 = new I.d
            r1 = 16
            m.D[] r1 = new m.D[r1]
            r0.<init>(r1)
            r4.f4665a = r0
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            G.W r1 = G.W.f1429i
            G.j0 r0 = G.C0089d.J(r0, r1)
            r4.f4666b = r0
            r2 = -9223372036854775808
            r4.f4667c = r2
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            G.j0 r0 = G.C0089d.J(r0, r1)
            r4.f4668d = r0
            return
    }

    public final void a(int r7, G.C0113p r8) {
            r6 = this;
            r0 = -318043801(0xffffffffed0b0967, float:-2.6893614E27)
            r8.W(r0)
            r0 = r7 & 6
            r1 = 2
            if (r0 != 0) goto L16
            boolean r0 = r8.h(r6)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = r1
        L14:
            r0 = r0 | r7
            goto L17
        L16:
            r0 = r7
        L17:
            r0 = r0 & 3
            if (r0 != r1) goto L26
            boolean r0 = r8.B()
            if (r0 != 0) goto L22
            goto L26
        L22:
            r8.P()
            goto L84
        L26:
            java.lang.Object r0 = r8.K()
            G.W r1 = G.C0105l.f1474a
            r2 = 0
            if (r0 != r1) goto L38
            G.W r0 = G.W.f1429i
            G.j0 r0 = G.C0089d.J(r2, r0)
            r8.e0(r0)
        L38:
            G.c0 r0 = (G.InterfaceC0088c0) r0
            G.j0 r3 = r6.f4668d
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r4 = 0
            if (r3 != 0) goto L62
            G.j0 r3 = r6.f4666b
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L58
            goto L62
        L58:
            r0 = 1721436120(0x669b07d8, float:3.6605575E23)
            r8.U(r0)
            r8.p(r4)
            goto L84
        L62:
            r3 = 1719915818(0x6683d52a, float:3.112811E23)
            r8.U(r3)
            boolean r3 = r8.h(r6)
            java.lang.Object r5 = r8.K()
            if (r3 != 0) goto L74
            if (r5 != r1) goto L7c
        L74:
            m.F r5 = new m.F
            r5.<init>(r0, r6, r2)
            r8.e0(r5)
        L7c:
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            G.C0089d.e(r8, r6, r5)
            r8.p(r4)
        L84:
            G.s0 r8 = r8.t()
            if (r8 == 0) goto L92
            O0.u r0 = new O0.u
            r1 = 2
            r0.<init>(r7, r1, r6)
            r8.f1552d = r0
        L92:
            return
    }
}
