package androidx.lifecycle;
/* renamed from: androidx.lifecycle.l  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0252l {
    public static androidx.lifecycle.EnumC0254n a(androidx.lifecycle.EnumC0255o r1) {
            java.lang.String r0 = "state"
            D1.i.e(r1, r0)
            int r1 = r1.ordinal()
            r0 = 2
            if (r1 == r0) goto L1a
            r0 = 3
            if (r1 == r0) goto L17
            r0 = 4
            if (r1 == r0) goto L14
            r1 = 0
            goto L1c
        L14:
            androidx.lifecycle.n r1 = androidx.lifecycle.EnumC0254n.ON_PAUSE
            goto L1c
        L17:
            androidx.lifecycle.n r1 = androidx.lifecycle.EnumC0254n.ON_STOP
            goto L1c
        L1a:
            androidx.lifecycle.n r1 = androidx.lifecycle.EnumC0254n.ON_DESTROY
        L1c:
            return r1
    }

    public static androidx.lifecycle.EnumC0254n b(androidx.lifecycle.EnumC0255o r1) {
            java.lang.String r0 = "state"
            D1.i.e(r1, r0)
            int r1 = r1.ordinal()
            r0 = 1
            if (r1 == r0) goto L1a
            r0 = 2
            if (r1 == r0) goto L17
            r0 = 3
            if (r1 == r0) goto L14
            r1 = 0
            goto L1c
        L14:
            androidx.lifecycle.n r1 = androidx.lifecycle.EnumC0254n.ON_RESUME
            goto L1c
        L17:
            androidx.lifecycle.n r1 = androidx.lifecycle.EnumC0254n.ON_START
            goto L1c
        L1a:
            androidx.lifecycle.n r1 = androidx.lifecycle.EnumC0254n.ON_CREATE
        L1c:
            return r1
    }
}
