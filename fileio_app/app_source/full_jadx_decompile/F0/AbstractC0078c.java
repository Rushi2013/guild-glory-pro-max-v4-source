package F0;
/* renamed from: F0.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0078c {
    public static final android.view.inputmethod.CursorAnchorInfo.Builder a(android.view.inputmethod.CursorAnchorInfo.Builder r6, z0.C1000D r7, Y.e r8) {
            boolean r0 = r8.e()
            if (r0 != 0) goto L30
            z0.m r0 = r7.f8096b
            float r1 = r8.f3098b
            int r0 = r0.c(r1)
            z0.m r1 = r7.f8096b
            float r8 = r8.f3100d
            int r8 = r1.c(r8)
            if (r0 > r8) goto L30
        L18:
            float r2 = r7.f(r0)
            float r3 = r1.d(r0)
            float r4 = r7.g(r0)
            float r5 = r1.b(r0)
            A0.AbstractC0029a.n(r6, r2, r3, r4, r5)
            if (r0 == r8) goto L30
            int r0 = r0 + 1
            goto L18
        L30:
            return r6
    }
}
