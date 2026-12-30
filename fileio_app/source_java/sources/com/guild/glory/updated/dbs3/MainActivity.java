package com.guild.glory.updated.dbs3;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class MainActivity extends b.p {
    public static final int $stable = 0;

    public MainActivity() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // b.p, Q0.b, android.app.Activity
    public void onCreate(android.os.Bundle r9) {
            r8 = this;
            super.onCreate(r9)
            b.I r1 = new b.I
            r1.<init>()
            b.I r2 = new b.I
            r2.<init>()
            int r9 = b.q.f3738a
            android.view.Window r9 = r8.getWindow()
            android.view.View r4 = r9.getDecorView()
            java.lang.String r9 = "window.decorView"
            D1.i.d(r4, r9)
            android.content.res.Resources r9 = r4.getResources()
            java.lang.String r0 = "view.resources"
            D1.i.d(r9, r0)
            android.content.res.Resources r9 = r4.getResources()
            D1.i.d(r9, r0)
            int r9 = android.os.Build.VERSION.SDK_INT
            r0 = 30
            if (r9 < r0) goto L38
            b.v r9 = new b.v
            r9.<init>()
            goto L5b
        L38:
            r0 = 29
            if (r9 < r0) goto L42
            b.u r9 = new b.u
            r9.<init>()
            goto L5b
        L42:
            r0 = 28
            if (r9 < r0) goto L4c
            b.t r9 = new b.t
            r9.<init>()
            goto L5b
        L4c:
            r0 = 26
            if (r9 < r0) goto L56
            b.s r9 = new b.s
            r9.<init>()
            goto L5b
        L56:
            b.r r9 = new b.r
            r9.<init>()
        L5b:
            android.view.Window r3 = r8.getWindow()
            java.lang.String r7 = "window"
            D1.i.d(r3, r7)
            r5 = 0
            r6 = 0
            r0 = r9
            r0.B(r1, r2, r3, r4, r5, r6)
            android.view.Window r0 = r8.getWindow()
            D1.i.d(r0, r7)
            r9.i(r0)
            O.o r9 = o1.AbstractC0594c.f5418b
            android.view.ViewGroup$LayoutParams r0 = c.AbstractC0284f.f3777a
            android.view.Window r0 = r8.getWindow()
            android.view.View r0 = r0.getDecorView()
            r1 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r0 = r0.findViewById(r1)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r1 = 0
            android.view.View r0 = r0.getChildAt(r1)
            boolean r1 = r0 instanceof r0.C0831l0
            r2 = 0
            if (r1 == 0) goto L96
            r0.l0 r0 = (r0.C0831l0) r0
            goto L97
        L96:
            r0 = r2
        L97:
            if (r0 == 0) goto La0
            r0.setParentCompositionContext(r2)
            r0.setContent(r9)
            goto Ld9
        La0:
            r0.l0 r0 = new r0.l0
            r0.<init>(r8)
            r0.setParentCompositionContext(r2)
            r0.setContent(r9)
            android.view.Window r9 = r8.getWindow()
            android.view.View r9 = r9.getDecorView()
            androidx.lifecycle.u r1 = androidx.lifecycle.J.d(r9)
            if (r1 != 0) goto Lbc
            androidx.lifecycle.J.h(r9, r8)
        Lbc:
            androidx.lifecycle.U r1 = androidx.lifecycle.J.e(r9)
            if (r1 != 0) goto Lc8
            r1 = 2131034198(0x7f050056, float:1.7678907E38)
            r9.setTag(r1, r8)
        Lc8:
            k1.g r1 = Y.h.t(r9)
            if (r1 != 0) goto Ld4
            r1 = 2131034197(0x7f050055, float:1.7678905E38)
            r9.setTag(r1, r8)
        Ld4:
            android.view.ViewGroup$LayoutParams r9 = c.AbstractC0284f.f3777a
            r8.setContentView(r0, r9)
        Ld9:
            return
    }
}
