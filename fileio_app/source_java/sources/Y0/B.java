package Y0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class B extends android.view.WindowInsetsAnimation$Callback {

    /* renamed from: a  reason: collision with root package name */
    public final r.RunnableC0784B f3115a;

    /* renamed from: b  reason: collision with root package name */
    public java.util.ArrayList f3116b;

    /* renamed from: c  reason: collision with root package name */
    public final java.util.HashMap f3117c;

    public B(r.RunnableC0784B r2) {
            r1 = this;
            int r0 = r2.f6422e
            r1.<init>(r0)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f3117c = r0
            r1.f3115a = r2
            return
    }

    public final Y0.E a(android.view.WindowInsetsAnimation r6) {
            r5 = this;
            java.util.HashMap r0 = r5.f3117c
            java.lang.Object r0 = r0.get(r6)
            Y0.E r0 = (Y0.E) r0
            if (r0 != 0) goto L25
            Y0.E r0 = new Y0.E
            r1 = 0
            r2 = 0
            r3 = 0
            r0.<init>(r1, r2, r3)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r1 < r2) goto L20
            Y0.C r1 = new Y0.C
            r1.<init>(r6)
            r0.f3122a = r1
        L20:
            java.util.HashMap r1 = r5.f3117c
            r1.put(r6, r0)
        L25:
            return r0
    }

    public final void onEnd(android.view.WindowInsetsAnimation r3) {
            r2 = this;
            r.B r0 = r2.f3115a
            Y0.E r1 = r2.a(r3)
            r0.b(r1)
            java.util.HashMap r0 = r2.f3117c
            r0.remove(r3)
            return
    }

    public final void onPrepare(android.view.WindowInsetsAnimation r2) {
            r1 = this;
            r.B r0 = r1.f3115a
            r1.a(r2)
            r2 = 1
            r0.f6424g = r2
            r0.f6425h = r2
            return
    }

    public final android.view.WindowInsets onProgress(android.view.WindowInsets r5, java.util.List r6) {
            r4 = this;
            java.util.ArrayList r0 = r4.f3116b
            if (r0 != 0) goto L13
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r6.size()
            r0.<init>(r1)
            r4.f3116b = r0
            java.util.Collections.unmodifiableList(r0)
            goto L16
        L13:
            r0.clear()
        L16:
            int r0 = r6.size()
            int r0 = r0 + (-1)
        L1c:
            if (r0 < 0) goto L3b
            java.lang.Object r1 = r6.get(r0)
            android.view.WindowInsetsAnimation r1 = A0.l.i(r1)
            Y0.E r2 = r4.a(r1)
            float r1 = A0.l.u(r1)
            Y0.D r3 = r2.f3122a
            r3.c(r1)
            java.util.ArrayList r1 = r4.f3116b
            r1.add(r2)
            int r0 = r0 + (-1)
            goto L1c
        L3b:
            r.B r6 = r4.f3115a
            r0 = 0
            Y0.S r5 = Y0.S.b(r0, r5)
            r.U r6 = r6.f6423f
            r.U.a(r6, r5)
            boolean r6 = r6.f6484r
            if (r6 == 0) goto L4d
            Y0.S r5 = Y0.S.f3148b
        L4d:
            android.view.WindowInsets r5 = r5.a()
            return r5
    }

    public final android.view.WindowInsetsAnimation.Bounds onStart(android.view.WindowInsetsAnimation r3, android.view.WindowInsetsAnimation.Bounds r4) {
            r2 = this;
            r.B r0 = r2.f3115a
            r2.a(r3)
            android.graphics.Insets r3 = A0.l.x(r4)
            T0.a r3 = T0.a.c(r3)
            android.graphics.Insets r4 = A0.l.e(r4)
            T0.a r4 = T0.a.c(r4)
            r1 = 0
            r0.f6424g = r1
            A0.l.k()
            android.graphics.Insets r3 = r3.d()
            android.graphics.Insets r4 = r4.d()
            android.view.WindowInsetsAnimation$Bounds r3 = A0.l.g(r3, r4)
            return r3
    }
}
