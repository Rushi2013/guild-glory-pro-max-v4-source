package Y0;
/* renamed from: Y0.t  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0196t {

    /* renamed from: d  reason: collision with root package name */
    public static final java.util.ArrayList f3176d = null;

    /* renamed from: a  reason: collision with root package name */
    public java.util.WeakHashMap f3177a;

    /* renamed from: b  reason: collision with root package name */
    public android.util.SparseArray f3178b;

    /* renamed from: c  reason: collision with root package name */
    public java.lang.ref.WeakReference f3179c;

    static {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            Y0.C0196t.f3176d = r0
            return
    }

    public final android.view.View a(android.view.View r5) {
            r4 = this;
            java.util.WeakHashMap r0 = r4.f3177a
            r1 = 0
            if (r0 == 0) goto L4a
            boolean r0 = r0.containsKey(r5)
            if (r0 != 0) goto Lc
            goto L4a
        Lc:
            boolean r0 = r5 instanceof android.view.ViewGroup
            if (r0 == 0) goto L29
            r0 = r5
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            int r2 = r0.getChildCount()
            int r2 = r2 + (-1)
        L19:
            if (r2 < 0) goto L29
            android.view.View r3 = r0.getChildAt(r2)
            android.view.View r3 = r4.a(r3)
            if (r3 == 0) goto L26
            return r3
        L26:
            int r2 = r2 + (-1)
            goto L19
        L29:
            r0 = 2131034189(0x7f05004d, float:1.7678889E38)
            java.lang.Object r5 = r5.getTag(r0)
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            if (r5 == 0) goto L4a
            int r0 = r5.size()
            int r0 = r0 + (-1)
            if (r0 >= 0) goto L3d
            goto L4a
        L3d:
            java.lang.Object r5 = r5.get(r0)
            r5.getClass()
            java.lang.ClassCastException r5 = new java.lang.ClassCastException
            r5.<init>()
            throw r5
        L4a:
            return r1
    }
}
