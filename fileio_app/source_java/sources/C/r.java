package C;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class r extends android.view.ViewGroup {

    /* renamed from: d  reason: collision with root package name */
    public final int f400d;

    /* renamed from: e  reason: collision with root package name */
    public final java.util.ArrayList f401e;

    /* renamed from: f  reason: collision with root package name */
    public final java.util.ArrayList f402f;

    /* renamed from: g  reason: collision with root package name */
    public final y.s f403g;

    /* renamed from: h  reason: collision with root package name */
    public int f404h;

    public r(android.content.Context r5) {
            r4 = this;
            r4.<init>(r5)
            r0 = 5
            r4.f400d = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r4.f401e = r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r4.f402f = r1
            y.s r2 = new y.s
            r3 = 2
            r2.<init>(r3)
            r4.f403g = r2
            r2 = 0
            r4.setClipChildren(r2)
            C.u r2 = new C.u
            r2.<init>(r5)
            r4.addView(r2)
            r0.add(r2)
            r1.add(r2)
            r5 = 1
            r4.f404h = r5
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            r0 = 2131034161(0x7f050031, float:1.7678832E38)
            r4.setTag(r0, r5)
            return
    }

    public final C.u a(C.s r7) {
            r6 = this;
            y.s r0 = r6.f403g
            java.lang.Object r1 = r0.f7949e
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r1 = r1.get(r7)
            C.u r1 = (C.u) r1
            if (r1 == 0) goto Lf
            return r1
        Lf:
            java.util.ArrayList r1 = r6.f402f
            java.lang.String r2 = "<this>"
            D1.i.e(r1, r2)
            boolean r2 = r1.isEmpty()
            r3 = 0
            if (r2 == 0) goto L1f
            r1 = 0
            goto L23
        L1f:
            java.lang.Object r1 = r1.remove(r3)
        L23:
            C.u r1 = (C.u) r1
            java.lang.Object r2 = r0.f7949e
            java.util.LinkedHashMap r2 = (java.util.LinkedHashMap) r2
            java.lang.Object r0 = r0.f7950f
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            if (r1 != 0) goto L7f
            int r1 = r6.f404h
            java.util.ArrayList r4 = r6.f401e
            int r5 = s1.m.G(r4)
            if (r1 <= r5) goto L49
            C.u r1 = new C.u
            android.content.Context r5 = r6.getContext()
            r1.<init>(r5)
            r6.addView(r1)
            r4.add(r1)
            goto L70
        L49:
            int r1 = r6.f404h
            java.lang.Object r1 = r4.get(r1)
            C.u r1 = (C.u) r1
            java.lang.Object r4 = r0.get(r1)
            C.s r4 = (C.s) r4
            if (r4 == 0) goto L70
            r4.Q()
            java.lang.Object r5 = r2.get(r4)
            C.u r5 = (C.u) r5
            if (r5 == 0) goto L6a
            java.lang.Object r5 = r0.remove(r5)
            C.s r5 = (C.s) r5
        L6a:
            r2.remove(r4)
            r1.c()
        L70:
            int r4 = r6.f404h
            int r5 = r6.f400d
            int r5 = r5 + (-1)
            if (r4 >= r5) goto L7d
            int r4 = r4 + 1
            r6.f404h = r4
            goto L7f
        L7d:
            r6.f404h = r3
        L7f:
            r2.put(r7, r1)
            r0.put(r1, r7)
            return r1
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r1, int r2) {
            r0 = this;
            r1 = 0
            r0.setMeasuredDimension(r1, r1)
            return
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
            r0 = this;
            return
    }
}
