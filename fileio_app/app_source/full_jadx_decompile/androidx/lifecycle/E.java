package androidx.lifecycle;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class E extends android.app.Fragment {

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ int f3614e = 0;

    /* renamed from: d  reason: collision with root package name */
    public A.Z f3615d;

    /* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
    public static final class a implements android.app.Application.ActivityLifecycleCallbacks {
        public static final androidx.lifecycle.D Companion = null;

        static {
                androidx.lifecycle.D r0 = new androidx.lifecycle.D
                r0.<init>()
                androidx.lifecycle.E.a.Companion = r0
                return
        }

        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        public static final void registerIn(android.app.Activity r1) {
                androidx.lifecycle.D r0 = androidx.lifecycle.E.a.Companion
                r0.getClass()
                java.lang.String r0 = "activity"
                D1.i.e(r1, r0)
                androidx.lifecycle.E$a r0 = new androidx.lifecycle.E$a
                r0.<init>()
                Z.r.c(r1, r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(android.app.Activity r1, android.os.Bundle r2) {
                r0 = this;
                java.lang.String r2 = "activity"
                D1.i.e(r1, r2)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(android.app.Activity r2) {
                r1 = this;
                java.lang.String r0 = "activity"
                D1.i.e(r2, r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(android.app.Activity r2) {
                r1 = this;
                java.lang.String r0 = "activity"
                D1.i.e(r2, r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(android.app.Activity r1, android.os.Bundle r2) {
                r0 = this;
                java.lang.String r2 = "activity"
                D1.i.e(r1, r2)
                int r2 = androidx.lifecycle.E.f3614e
                androidx.lifecycle.n r2 = androidx.lifecycle.EnumC0254n.ON_CREATE
                androidx.lifecycle.C.a(r1, r2)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(android.app.Activity r2) {
                r1 = this;
                java.lang.String r0 = "activity"
                D1.i.e(r2, r0)
                int r0 = androidx.lifecycle.E.f3614e
                androidx.lifecycle.n r0 = androidx.lifecycle.EnumC0254n.ON_RESUME
                androidx.lifecycle.C.a(r2, r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(android.app.Activity r2) {
                r1 = this;
                java.lang.String r0 = "activity"
                D1.i.e(r2, r0)
                int r0 = androidx.lifecycle.E.f3614e
                androidx.lifecycle.n r0 = androidx.lifecycle.EnumC0254n.ON_START
                androidx.lifecycle.C.a(r2, r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(android.app.Activity r2) {
                r1 = this;
                java.lang.String r0 = "activity"
                D1.i.e(r2, r0)
                int r0 = androidx.lifecycle.E.f3614e
                androidx.lifecycle.n r0 = androidx.lifecycle.EnumC0254n.ON_DESTROY
                androidx.lifecycle.C.a(r2, r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(android.app.Activity r2) {
                r1 = this;
                java.lang.String r0 = "activity"
                D1.i.e(r2, r0)
                int r0 = androidx.lifecycle.E.f3614e
                androidx.lifecycle.n r0 = androidx.lifecycle.EnumC0254n.ON_PAUSE
                androidx.lifecycle.C.a(r2, r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(android.app.Activity r2) {
                r1 = this;
                java.lang.String r0 = "activity"
                D1.i.e(r2, r0)
                int r0 = androidx.lifecycle.E.f3614e
                androidx.lifecycle.n r0 = androidx.lifecycle.EnumC0254n.ON_STOP
                androidx.lifecycle.C.a(r2, r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(android.app.Activity r2) {
                r1 = this;
                java.lang.String r0 = "activity"
                D1.i.e(r2, r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(android.app.Activity r2, android.os.Bundle r3) {
                r1 = this;
                java.lang.String r0 = "activity"
                D1.i.e(r2, r0)
                java.lang.String r2 = "bundle"
                D1.i.e(r3, r2)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(android.app.Activity r2) {
                r1 = this;
                java.lang.String r0 = "activity"
                D1.i.e(r2, r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(android.app.Activity r2) {
                r1 = this;
                java.lang.String r0 = "activity"
                D1.i.e(r2, r0)
                return
        }
    }

    public E() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void a(androidx.lifecycle.EnumC0254n r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 >= r1) goto L12
            android.app.Activity r0 = r2.getActivity()
            java.lang.String r1 = "activity"
            D1.i.d(r0, r1)
            androidx.lifecycle.C.a(r0, r3)
        L12:
            return
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(android.os.Bundle r1) {
            r0 = this;
            super.onActivityCreated(r1)
            androidx.lifecycle.n r1 = androidx.lifecycle.EnumC0254n.ON_CREATE
            r0.a(r1)
            return
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
            r1 = this;
            super.onDestroy()
            androidx.lifecycle.n r0 = androidx.lifecycle.EnumC0254n.ON_DESTROY
            r1.a(r0)
            r0 = 0
            r1.f3615d = r0
            return
    }

    @Override // android.app.Fragment
    public final void onPause() {
            r1 = this;
            super.onPause()
            androidx.lifecycle.n r0 = androidx.lifecycle.EnumC0254n.ON_PAUSE
            r1.a(r0)
            return
    }

    @Override // android.app.Fragment
    public final void onResume() {
            r1 = this;
            super.onResume()
            A.Z r0 = r1.f3615d
            if (r0 == 0) goto Le
            java.lang.Object r0 = r0.f81e
            androidx.lifecycle.B r0 = (androidx.lifecycle.B) r0
            r0.a()
        Le:
            androidx.lifecycle.n r0 = androidx.lifecycle.EnumC0254n.ON_RESUME
            r1.a(r0)
            return
    }

    @Override // android.app.Fragment
    public final void onStart() {
            r3 = this;
            super.onStart()
            A.Z r0 = r3.f3615d
            if (r0 == 0) goto L21
            java.lang.Object r0 = r0.f81e
            androidx.lifecycle.B r0 = (androidx.lifecycle.B) r0
            int r1 = r0.f3606d
            r2 = 1
            int r1 = r1 + r2
            r0.f3606d = r1
            if (r1 != r2) goto L21
            boolean r1 = r0.f3609g
            if (r1 == 0) goto L21
            androidx.lifecycle.w r1 = r0.f3611i
            androidx.lifecycle.n r2 = androidx.lifecycle.EnumC0254n.ON_START
            r1.e(r2)
            r1 = 0
            r0.f3609g = r1
        L21:
            androidx.lifecycle.n r0 = androidx.lifecycle.EnumC0254n.ON_START
            r3.a(r0)
            return
    }

    @Override // android.app.Fragment
    public final void onStop() {
            r1 = this;
            super.onStop()
            androidx.lifecycle.n r0 = androidx.lifecycle.EnumC0254n.ON_STOP
            r1.a(r0)
            return
    }
}
