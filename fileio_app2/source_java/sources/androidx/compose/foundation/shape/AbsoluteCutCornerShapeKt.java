package androidx.compose.foundation.shape;
/* compiled from: AbsoluteCutCornerShape.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a8\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u000e\u001a.\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u000e2\b\b\u0002\u0010\t\u001a\u00020\u000e2\b\b\u0002\u0010\n\u001a\u00020\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\u000e\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0010\u001a.\u0010\u0000\u001a\u00020\u00012\b\b\u0003\u0010\u0011\u001a\u00020\u00102\b\b\u0003\u0010\u0012\u001a\u00020\u00102\b\b\u0003\u0010\u0013\u001a\u00020\u00102\b\b\u0003\u0010\u0014\u001a\u00020\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, d2 = {"AbsoluteCutCornerShape", "Landroidx/compose/foundation/shape/AbsoluteCutCornerShape;", "corner", "Landroidx/compose/foundation/shape/CornerSize;", "size", "Landroidx/compose/ui/unit/Dp;", "AbsoluteCutCornerShape-0680j_4", "(F)Landroidx/compose/foundation/shape/AbsoluteCutCornerShape;", "topLeft", "topRight", "bottomRight", "bottomLeft", "AbsoluteCutCornerShape-a9UjIt4", "(FFFF)Landroidx/compose/foundation/shape/AbsoluteCutCornerShape;", "", "percent", "", "topLeftPercent", "topRightPercent", "bottomRightPercent", "bottomLeftPercent", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AbsoluteCutCornerShapeKt {
    public static final androidx.compose.foundation.shape.AbsoluteCutCornerShape AbsoluteCutCornerShape(float r0) {
            androidx.compose.foundation.shape.CornerSize r0 = androidx.compose.foundation.shape.CornerSizeKt.CornerSize(r0)
            androidx.compose.foundation.shape.AbsoluteCutCornerShape r0 = AbsoluteCutCornerShape(r0)
            return r0
    }

    public static final androidx.compose.foundation.shape.AbsoluteCutCornerShape AbsoluteCutCornerShape(float r1, float r2, float r3, float r4) {
            androidx.compose.foundation.shape.AbsoluteCutCornerShape r0 = new androidx.compose.foundation.shape.AbsoluteCutCornerShape
            androidx.compose.foundation.shape.CornerSize r1 = androidx.compose.foundation.shape.CornerSizeKt.CornerSize(r1)
            androidx.compose.foundation.shape.CornerSize r2 = androidx.compose.foundation.shape.CornerSizeKt.CornerSize(r2)
            androidx.compose.foundation.shape.CornerSize r3 = androidx.compose.foundation.shape.CornerSizeKt.CornerSize(r3)
            androidx.compose.foundation.shape.CornerSize r4 = androidx.compose.foundation.shape.CornerSizeKt.CornerSize(r4)
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static final androidx.compose.foundation.shape.AbsoluteCutCornerShape AbsoluteCutCornerShape(int r0) {
            androidx.compose.foundation.shape.CornerSize r0 = androidx.compose.foundation.shape.CornerSizeKt.CornerSize(r0)
            androidx.compose.foundation.shape.AbsoluteCutCornerShape r0 = AbsoluteCutCornerShape(r0)
            return r0
    }

    public static final androidx.compose.foundation.shape.AbsoluteCutCornerShape AbsoluteCutCornerShape(int r1, int r2, int r3, int r4) {
            androidx.compose.foundation.shape.AbsoluteCutCornerShape r0 = new androidx.compose.foundation.shape.AbsoluteCutCornerShape
            androidx.compose.foundation.shape.CornerSize r1 = androidx.compose.foundation.shape.CornerSizeKt.CornerSize(r1)
            androidx.compose.foundation.shape.CornerSize r2 = androidx.compose.foundation.shape.CornerSizeKt.CornerSize(r2)
            androidx.compose.foundation.shape.CornerSize r3 = androidx.compose.foundation.shape.CornerSizeKt.CornerSize(r3)
            androidx.compose.foundation.shape.CornerSize r4 = androidx.compose.foundation.shape.CornerSizeKt.CornerSize(r4)
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static final androidx.compose.foundation.shape.AbsoluteCutCornerShape AbsoluteCutCornerShape(androidx.compose.foundation.shape.CornerSize r1) {
            androidx.compose.foundation.shape.AbsoluteCutCornerShape r0 = new androidx.compose.foundation.shape.AbsoluteCutCornerShape
            r0.<init>(r1, r1, r1, r1)
            return r0
    }

    public static /* synthetic */ androidx.compose.foundation.shape.AbsoluteCutCornerShape AbsoluteCutCornerShape$default(float r1, float r2, float r3, float r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto L6
            r1 = r0
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lb
            r2 = r0
        Lb:
            r6 = r5 & 4
            if (r6 == 0) goto L10
            r3 = r0
        L10:
            r5 = r5 & 8
            if (r5 == 0) goto L15
            r4 = r0
        L15:
            androidx.compose.foundation.shape.AbsoluteCutCornerShape r1 = AbsoluteCutCornerShape(r1, r2, r3, r4)
            return r1
    }

    public static /* synthetic */ androidx.compose.foundation.shape.AbsoluteCutCornerShape AbsoluteCutCornerShape$default(int r1, int r2, int r3, int r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto L6
            r1 = r0
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lb
            r2 = r0
        Lb:
            r6 = r5 & 4
            if (r6 == 0) goto L10
            r3 = r0
        L10:
            r5 = r5 & 8
            if (r5 == 0) goto L15
            r4 = r0
        L15:
            androidx.compose.foundation.shape.AbsoluteCutCornerShape r1 = AbsoluteCutCornerShape(r1, r2, r3, r4)
            return r1
    }

    /* renamed from: AbsoluteCutCornerShape-0680j_4  reason: not valid java name */
    public static final androidx.compose.foundation.shape.AbsoluteCutCornerShape m948AbsoluteCutCornerShape0680j_4(float r0) {
            androidx.compose.foundation.shape.CornerSize r0 = androidx.compose.foundation.shape.CornerSizeKt.m956CornerSize0680j_4(r0)
            androidx.compose.foundation.shape.AbsoluteCutCornerShape r0 = AbsoluteCutCornerShape(r0)
            return r0
    }

    /* renamed from: AbsoluteCutCornerShape-a9UjIt4  reason: not valid java name */
    public static final androidx.compose.foundation.shape.AbsoluteCutCornerShape m949AbsoluteCutCornerShapea9UjIt4(float r1, float r2, float r3, float r4) {
            androidx.compose.foundation.shape.AbsoluteCutCornerShape r0 = new androidx.compose.foundation.shape.AbsoluteCutCornerShape
            androidx.compose.foundation.shape.CornerSize r1 = androidx.compose.foundation.shape.CornerSizeKt.m956CornerSize0680j_4(r1)
            androidx.compose.foundation.shape.CornerSize r2 = androidx.compose.foundation.shape.CornerSizeKt.m956CornerSize0680j_4(r2)
            androidx.compose.foundation.shape.CornerSize r3 = androidx.compose.foundation.shape.CornerSizeKt.m956CornerSize0680j_4(r3)
            androidx.compose.foundation.shape.CornerSize r4 = androidx.compose.foundation.shape.CornerSizeKt.m956CornerSize0680j_4(r4)
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    /* renamed from: AbsoluteCutCornerShape-a9UjIt4$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.shape.AbsoluteCutCornerShape m950AbsoluteCutCornerShapea9UjIt4$default(float r1, float r2, float r3, float r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto La
            float r1 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
        La:
            r6 = r5 & 2
            if (r6 == 0) goto L13
            float r2 = (float) r0
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
        L13:
            r6 = r5 & 4
            if (r6 == 0) goto L1c
            float r3 = (float) r0
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
        L1c:
            r5 = r5 & 8
            if (r5 == 0) goto L25
            float r4 = (float) r0
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r4)
        L25:
            androidx.compose.foundation.shape.AbsoluteCutCornerShape r1 = m949AbsoluteCutCornerShapea9UjIt4(r1, r2, r3, r4)
            return r1
    }
}
