package androidx.lifecycle;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class C {
    public static void a(android.app.Activity r1, androidx.lifecycle.EnumC0254n r2) {
            java.lang.String r0 = "activity"
            D1.i.e(r1, r0)
            java.lang.String r0 = "event"
            D1.i.e(r2, r0)
            boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC0260u
            if (r0 == 0) goto L1d
            androidx.lifecycle.u r1 = (androidx.lifecycle.InterfaceC0260u) r1
            androidx.lifecycle.p r1 = r1.getLifecycle()
            boolean r0 = r1 instanceof androidx.lifecycle.w
            if (r0 == 0) goto L1d
            androidx.lifecycle.w r1 = (androidx.lifecycle.w) r1
            r1.e(r2)
        L1d:
            return
    }

    public static void b(android.app.Activity r3) {
            java.lang.String r0 = "activity"
            D1.i.e(r3, r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto L18
            androidx.lifecycle.D r0 = androidx.lifecycle.E.a.Companion
            r0.getClass()
            androidx.lifecycle.E$a r0 = new androidx.lifecycle.E$a
            r0.<init>()
            Z.r.c(r3, r0)
        L18:
            android.app.FragmentManager r3 = r3.getFragmentManager()
            java.lang.String r0 = "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag"
            android.app.Fragment r1 = r3.findFragmentByTag(r0)
            if (r1 != 0) goto L37
            android.app.FragmentTransaction r1 = r3.beginTransaction()
            androidx.lifecycle.E r2 = new androidx.lifecycle.E
            r2.<init>()
            android.app.FragmentTransaction r0 = r1.add(r2, r0)
            r0.commit()
            r3.executePendingTransactions()
        L37:
            return
    }
}
