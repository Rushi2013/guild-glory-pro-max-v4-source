package androidx.lifecycle;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class A extends androidx.lifecycle.AbstractC0248h {
    final /* synthetic */ androidx.lifecycle.B this$0;

    /* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
    public static final class a extends androidx.lifecycle.AbstractC0248h {
        final /* synthetic */ androidx.lifecycle.B this$0;

        public a(androidx.lifecycle.B r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(android.app.Activity r2) {
                r1 = this;
                java.lang.String r0 = "activity"
                D1.i.e(r2, r0)
                androidx.lifecycle.B r2 = r1.this$0
                r2.a()
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(android.app.Activity r3) {
                r2 = this;
                java.lang.String r0 = "activity"
                D1.i.e(r3, r0)
                androidx.lifecycle.B r3 = r2.this$0
                int r0 = r3.f3606d
                r1 = 1
                int r0 = r0 + r1
                r3.f3606d = r0
                if (r0 != r1) goto L1d
                boolean r0 = r3.f3609g
                if (r0 == 0) goto L1d
                androidx.lifecycle.w r0 = r3.f3611i
                androidx.lifecycle.n r1 = androidx.lifecycle.EnumC0254n.ON_START
                r0.e(r1)
                r0 = 0
                r3.f3609g = r0
            L1d:
                return
        }
    }

    public A(androidx.lifecycle.B r1) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.AbstractC0248h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(android.app.Activity r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r3 = "activity"
            D1.i.e(r2, r3)
            int r3 = android.os.Build.VERSION.SDK_INT
            r0 = 29
            if (r3 >= r0) goto L24
            int r3 = androidx.lifecycle.E.f3614e
            android.app.FragmentManager r2 = r2.getFragmentManager()
            java.lang.String r3 = "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag"
            android.app.Fragment r2 = r2.findFragmentByTag(r3)
            java.lang.String r3 = "null cannot be cast to non-null type androidx.lifecycle.ReportFragment"
            D1.i.c(r2, r3)
            androidx.lifecycle.E r2 = (androidx.lifecycle.E) r2
            androidx.lifecycle.B r3 = r1.this$0
            A.Z r3 = r3.f3613k
            r2.f3615d = r3
        L24:
            return
    }

    @Override // androidx.lifecycle.AbstractC0248h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(android.app.Activity r4) {
            r3 = this;
            java.lang.String r0 = "activity"
            D1.i.e(r4, r0)
            androidx.lifecycle.B r4 = r3.this$0
            int r0 = r4.f3607e
            int r0 = r0 + (-1)
            r4.f3607e = r0
            if (r0 != 0) goto L1b
            android.os.Handler r0 = r4.f3610h
            D1.i.b(r0)
            C.t r4 = r4.f3612j
            r1 = 700(0x2bc, double:3.46E-321)
            r0.postDelayed(r4, r1)
        L1b:
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(android.app.Activity r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r3 = "activity"
            D1.i.e(r2, r3)
            androidx.lifecycle.A$a r3 = new androidx.lifecycle.A$a
            androidx.lifecycle.B r0 = r1.this$0
            r3.<init>(r0)
            androidx.lifecycle.z.a(r2, r3)
            return
    }

    @Override // androidx.lifecycle.AbstractC0248h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(android.app.Activity r3) {
            r2 = this;
            java.lang.String r0 = "activity"
            D1.i.e(r3, r0)
            androidx.lifecycle.B r3 = r2.this$0
            int r0 = r3.f3606d
            int r0 = r0 + (-1)
            r3.f3606d = r0
            if (r0 != 0) goto L1d
            boolean r0 = r3.f3608f
            if (r0 == 0) goto L1d
            androidx.lifecycle.w r0 = r3.f3611i
            androidx.lifecycle.n r1 = androidx.lifecycle.EnumC0254n.ON_STOP
            r0.e(r1)
            r0 = 1
            r3.f3609g = r0
        L1d:
            return
    }
}
