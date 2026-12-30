package C;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class C {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f323a = false;

    static {
            java.lang.String r0 = android.os.Build.DEVICE
            java.lang.String r1 = "layoutlib"
            boolean r0 = D1.i.a(r0, r1)
            C.C.f323a = r0
            return
    }

    public static final C.r a(android.view.ViewGroup r4) {
            int r0 = r4.getChildCount()
            r1 = 0
        L5:
            if (r1 >= r0) goto L15
            android.view.View r2 = r4.getChildAt(r1)
            boolean r3 = r2 instanceof C.r
            if (r3 == 0) goto L12
            C.r r2 = (C.r) r2
            goto L21
        L12:
            int r1 = r1 + 1
            goto L5
        L15:
            C.r r2 = new C.r
            android.content.Context r0 = r4.getContext()
            r2.<init>(r0)
            r4.addView(r2)
        L21:
            return r2
    }

    public static final android.view.ViewGroup b(android.view.View r2) {
        L0:
            boolean r0 = r2 instanceof android.view.ViewGroup
            if (r0 != 0) goto L2e
            r0 = r2
            android.view.View r0 = (android.view.View) r0
            android.view.ViewParent r0 = r0.getParent()
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L11
            r2 = r0
            goto L0
        L11:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Couldn't find a valid parent for "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L2e:
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            return r2
    }
}
