package r0;
/* renamed from: r0.l0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0831l0 extends r0.AbstractC0808a {

    /* renamed from: l  reason: collision with root package name */
    public final G.C0102j0 f6817l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f6818m;

    public C0831l0(com.guild.glory.updated.dbs3.MainActivity r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r1, r0)
            G.W r3 = G.W.f1429i
            G.j0 r3 = G.C0089d.J(r1, r3)
            r2.f6817l = r3
            return
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
            return
    }

    @Override // r0.AbstractC0808a
    public final void a(int r4, G.C0113p r5) {
            r3 = this;
            r0 = 420213850(0x190bf45a, float:7.235478E-24)
            r5.W(r0)
            r0 = r4 & 6
            r1 = 2
            if (r0 != 0) goto L16
            boolean r0 = r5.h(r3)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = r1
        L14:
            r0 = r0 | r4
            goto L17
        L16:
            r0 = r4
        L17:
            r0 = r0 & 3
            if (r0 != r1) goto L26
            boolean r0 = r5.B()
            if (r0 != 0) goto L22
            goto L26
        L22:
            r5.P()
            goto L49
        L26:
            G.j0 r0 = r3.f6817l
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = 0
            if (r0 != 0) goto L3b
            r0 = 358373017(0x155c5699, float:4.449696E-26)
            r5.U(r0)
        L37:
            r5.p(r1)
            goto L49
        L3b:
            r2 = 150107752(0x8f27668, float:1.4592682E-33)
            r5.U(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            r0.invoke(r5, r2)
            goto L37
        L49:
            G.s0 r5 = r5.t()
            if (r5 == 0) goto L57
            O0.u r0 = new O0.u
            r1 = 4
            r0.<init>(r4, r1, r3)
            r5.f1552d = r0
        L57:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public java.lang.CharSequence getAccessibilityClassName() {
            r1 = this;
            java.lang.Class<r0.l0> r0 = r0.C0831l0.class
            java.lang.String r0 = r0.getName()
            return r0
    }

    @Override // r0.AbstractC0808a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
            r1 = this;
            boolean r0 = r1.f6818m
            return r0
    }

    public final void setContent(kotlin.jvm.functions.Function2<? super G.C0113p, ? super java.lang.Integer, r1.C0871m> r2) {
            r1 = this;
            r0 = 1
            r1.f6818m = r0
            G.j0 r0 = r1.f6817l
            r0.setValue(r2)
            boolean r2 = r1.isAttachedToWindow()
            if (r2 == 0) goto L24
            G.r r2 = r1.f6751g
            if (r2 != 0) goto L21
            boolean r2 = r1.isAttachedToWindow()
            if (r2 == 0) goto L19
            goto L21
        L19:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference."
            r2.<init>(r0)
            throw r2
        L21:
            r1.c()
        L24:
            return
    }
}
