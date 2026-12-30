package androidx.compose.foundation.text.handwriting;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final float f3500a = 0.0f;

    /* renamed from: b  reason: collision with root package name */
    public static final float f3501b = 0.0f;

    static {
            r0 = 40
            float r0 = (float) r0
            androidx.compose.foundation.text.handwriting.a.f3500a = r0
            r0 = 10
            float r0 = (float) r0
            androidx.compose.foundation.text.handwriting.a.f3501b = r0
            return
    }

    public static final S.q a(kotlin.jvm.functions.Function0 r1, boolean r2) {
            S.n r0 = S.n.f2860a
            if (r2 == 0) goto L15
            boolean r2 = x.AbstractC0971d.f7784a
            if (r2 == 0) goto L15
            androidx.compose.foundation.text.handwriting.StylusHandwritingElementWithNegativePadding r2 = new androidx.compose.foundation.text.handwriting.StylusHandwritingElementWithNegativePadding
            r2.<init>(r1)
            float r1 = androidx.compose.foundation.text.handwriting.a.f3501b
            float r0 = androidx.compose.foundation.text.handwriting.a.f3500a
            S.q r0 = androidx.compose.foundation.layout.b.j(r2, r1, r0)
        L15:
            return r0
    }
}
