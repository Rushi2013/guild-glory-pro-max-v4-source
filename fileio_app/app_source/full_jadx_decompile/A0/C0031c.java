package A0;
/* renamed from: A0.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0031c {

    /* renamed from: a  reason: collision with root package name */
    public static final A0.C0031c f261a = null;

    static {
            A0.c r0 = new A0.c
            r0.<init>()
            A0.C0031c.f261a = r0
            return
    }

    public final int[] a(A0.H r5, android.graphics.RectF r6, int r7, kotlin.jvm.functions.Function2<? super android.graphics.RectF, ? super android.graphics.RectF, java.lang.Boolean> r8) {
            r4 = this;
            r0 = 1
            if (r7 != r0) goto L1a
            B0.b r7 = B0.b.f292a
            y.s r0 = new y.s
            android.text.Layout r1 = r5.f246f
            java.lang.CharSequence r1 = r1.getText()
            B0.f r2 = r5.j()
            r3 = 1
            r0.<init>(r1, r3, r2)
            android.text.SegmentFinder r7 = r7.a(r0)
            goto L2d
        L1a:
            A0.AbstractC0029a.m()
            android.text.Layout r7 = r5.f246f
            java.lang.CharSequence r7 = r7.getText()
            android.text.TextPaint r0 = r5.f241a
            android.text.GraphemeClusterSegmentFinder r7 = A0.AbstractC0029a.e(r7, r0)
            android.text.SegmentFinder r7 = A0.AbstractC0029a.f(r7)
        L2d:
            android.text.Layout r5 = r5.f246f
            A0.b r0 = new A0.b
            r0.<init>(r8)
            int[] r5 = A0.AbstractC0029a.r(r5, r6, r7, r0)
            return r5
    }
}
