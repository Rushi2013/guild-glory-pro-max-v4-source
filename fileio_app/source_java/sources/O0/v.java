package O0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class v extends r0.AbstractC0808a {

    /* renamed from: l  reason: collision with root package name */
    public final android.view.Window f2362l;

    /* renamed from: m  reason: collision with root package name */
    public final G.C0102j0 f2363m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f2364n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f2365o;

    public v(android.content.Context r1, android.view.Window r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f2362l = r2
            O.o r1 = O0.s.f2357a
            G.W r2 = G.W.f1429i
            G.j0 r1 = G.C0089d.J(r1, r2)
            r0.f2363m = r1
            return
    }

    @Override // r0.AbstractC0808a
    public final void a(int r3, G.C0113p r4) {
            r2 = this;
            r0 = 1735448596(0x6770d814, float:1.1373539E24)
            r4.W(r0)
            r0 = r3 & 6
            r1 = 2
            if (r0 != 0) goto L16
            boolean r0 = r4.h(r2)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = r1
        L14:
            r0 = r0 | r3
            goto L17
        L16:
            r0 = r3
        L17:
            r0 = r0 & 3
            if (r0 != r1) goto L26
            boolean r0 = r4.B()
            if (r0 != 0) goto L22
            goto L26
        L22:
            r4.P()
            goto L36
        L26:
            G.j0 r0 = r2.f2363m
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.invoke(r4, r1)
        L36:
            G.s0 r4 = r4.t()
            if (r4 == 0) goto L44
            O0.u r0 = new O0.u
            r1 = 0
            r0.<init>(r3, r1, r2)
            r4.f1552d = r0
        L44:
            return
    }

    @Override // r0.AbstractC0808a
    public final void d(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            super.d(r1, r2, r3, r4, r5)
            boolean r1 = r0.f2364n
            if (r1 != 0) goto L1c
            r1 = 0
            android.view.View r1 = r0.getChildAt(r1)
            if (r1 != 0) goto Lf
            return
        Lf:
            int r2 = r1.getMeasuredWidth()
            int r1 = r1.getMeasuredHeight()
            android.view.Window r3 = r0.f2362l
            r3.setLayout(r2, r1)
        L1c:
            return
    }

    @Override // r0.AbstractC0808a
    public final void e(int r3, int r4) {
            r2 = this;
            boolean r0 = r2.f2364n
            if (r0 == 0) goto L8
            super.e(r3, r4)
            goto L59
        L8:
            android.content.Context r3 = r2.getContext()
            android.content.res.Resources r3 = r3.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            float r3 = r3.density
            android.content.Context r4 = r2.getContext()
            android.content.res.Resources r4 = r4.getResources()
            android.content.res.Configuration r4 = r4.getConfiguration()
            int r4 = r4.screenWidthDp
            float r4 = (float) r4
            float r4 = r4 * r3
            int r3 = java.lang.Math.round(r4)
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r4)
            android.content.Context r0 = r2.getContext()
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            android.content.Context r1 = r2.getContext()
            android.content.res.Resources r1 = r1.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            int r1 = r1.screenHeightDp
            float r1 = (float) r1
            float r1 = r1 * r0
            int r0 = java.lang.Math.round(r1)
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r4)
            super.e(r3, r4)
        L59:
            return
    }

    @Override // r0.AbstractC0808a
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
            r1 = this;
            boolean r0 = r1.f2365o
            return r0
    }
}
