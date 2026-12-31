package androidx.compose.foundation.shape;
/* compiled from: CutCornerShape.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J(\u0010\b\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0016JB\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001a"}, d2 = {"Landroidx/compose/foundation/shape/CutCornerShape;", "Landroidx/compose/foundation/shape/CornerBasedShape;", "topStart", "Landroidx/compose/foundation/shape/CornerSize;", "topEnd", "bottomEnd", "bottomStart", "(Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;)V", "copy", "createOutline", "Landroidx/compose/ui/graphics/Outline;", "size", "Landroidx/compose/ui/geometry/Size;", "", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "createOutline-LjSzlW0", "(JFFFFLandroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/graphics/Outline;", "equals", "", "other", "", "hashCode", "", "toString", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CutCornerShape extends androidx.compose.foundation.shape.CornerBasedShape {
    public static final int $stable = 0;

    static {
            return
    }

    public CutCornerShape(androidx.compose.foundation.shape.CornerSize r1, androidx.compose.foundation.shape.CornerSize r2, androidx.compose.foundation.shape.CornerSize r3, androidx.compose.foundation.shape.CornerSize r4) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    @Override // androidx.compose.foundation.shape.CornerBasedShape
    public /* bridge */ /* synthetic */ androidx.compose.foundation.shape.CornerBasedShape copy(androidx.compose.foundation.shape.CornerSize r1, androidx.compose.foundation.shape.CornerSize r2, androidx.compose.foundation.shape.CornerSize r3, androidx.compose.foundation.shape.CornerSize r4) {
            r0 = this;
            androidx.compose.foundation.shape.CutCornerShape r1 = r0.copy(r1, r2, r3, r4)
            androidx.compose.foundation.shape.CornerBasedShape r1 = (androidx.compose.foundation.shape.CornerBasedShape) r1
            return r1
    }

    @Override // androidx.compose.foundation.shape.CornerBasedShape
    public androidx.compose.foundation.shape.CutCornerShape copy(androidx.compose.foundation.shape.CornerSize r2, androidx.compose.foundation.shape.CornerSize r3, androidx.compose.foundation.shape.CornerSize r4, androidx.compose.foundation.shape.CornerSize r5) {
            r1 = this;
            androidx.compose.foundation.shape.CutCornerShape r0 = new androidx.compose.foundation.shape.CutCornerShape
            r0.<init>(r2, r3, r4, r5)
            return r0
    }

    @Override // androidx.compose.foundation.shape.CornerBasedShape
    /* renamed from: createOutline-LjSzlW0 */
    public androidx.compose.ui.graphics.Outline mo947createOutlineLjSzlW0(long r4, float r6, float r7, float r8, float r9, androidx.compose.ui.unit.LayoutDirection r10) {
            r3 = this;
            float r0 = r6 + r7
            float r0 = r0 + r9
            float r0 = r0 + r8
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L15
            androidx.compose.ui.graphics.Outline$Rectangle r6 = new androidx.compose.ui.graphics.Outline$Rectangle
            androidx.compose.ui.geometry.Rect r4 = androidx.compose.ui.geometry.SizeKt.m3689toRectuvyYCjk(r4)
            r6.<init>(r4)
            androidx.compose.ui.graphics.Outline r6 = (androidx.compose.ui.graphics.Outline) r6
            goto L78
        L15:
            androidx.compose.ui.graphics.Path r0 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
            androidx.compose.ui.unit.LayoutDirection r2 = androidx.compose.ui.unit.LayoutDirection.Ltr
            if (r10 != r2) goto L1f
            r2 = r6
            goto L20
        L1f:
            r2 = r7
        L20:
            r0.moveTo(r1, r2)
            r0.lineTo(r2, r1)
            androidx.compose.ui.unit.LayoutDirection r2 = androidx.compose.ui.unit.LayoutDirection.Ltr
            if (r10 != r2) goto L2b
            r6 = r7
        L2b:
            float r7 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r4)
            float r7 = r7 - r6
            r0.lineTo(r7, r1)
            float r7 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r4)
            r0.lineTo(r7, r6)
            androidx.compose.ui.unit.LayoutDirection r6 = androidx.compose.ui.unit.LayoutDirection.Ltr
            if (r10 != r6) goto L40
            r6 = r8
            goto L41
        L40:
            r6 = r9
        L41:
            float r7 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r4)
            float r2 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r4)
            float r2 = r2 - r6
            r0.lineTo(r7, r2)
            float r7 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r4)
            float r7 = r7 - r6
            float r6 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r4)
            r0.lineTo(r7, r6)
            androidx.compose.ui.unit.LayoutDirection r6 = androidx.compose.ui.unit.LayoutDirection.Ltr
            if (r10 != r6) goto L5e
            r8 = r9
        L5e:
            float r6 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r4)
            r0.lineTo(r8, r6)
            float r4 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r4)
            float r4 = r4 - r8
            r0.lineTo(r1, r4)
            r0.close()
            androidx.compose.ui.graphics.Outline$Generic r4 = new androidx.compose.ui.graphics.Outline$Generic
            r4.<init>(r0)
            r6 = r4
            androidx.compose.ui.graphics.Outline r6 = (androidx.compose.ui.graphics.Outline) r6
        L78:
            return r6
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.shape.CutCornerShape
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.shape.CornerSize r1 = r4.getTopStart()
            androidx.compose.foundation.shape.CutCornerShape r5 = (androidx.compose.foundation.shape.CutCornerShape) r5
            androidx.compose.foundation.shape.CornerSize r3 = r5.getTopStart()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L1b
            return r2
        L1b:
            androidx.compose.foundation.shape.CornerSize r1 = r4.getTopEnd()
            androidx.compose.foundation.shape.CornerSize r3 = r5.getTopEnd()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L2a
            return r2
        L2a:
            androidx.compose.foundation.shape.CornerSize r1 = r4.getBottomEnd()
            androidx.compose.foundation.shape.CornerSize r3 = r5.getBottomEnd()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L39
            return r2
        L39:
            androidx.compose.foundation.shape.CornerSize r1 = r4.getBottomStart()
            androidx.compose.foundation.shape.CornerSize r5 = r5.getBottomStart()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L48
            return r2
        L48:
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.foundation.shape.CornerSize r0 = r2.getTopStart()
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.foundation.shape.CornerSize r1 = r2.getTopEnd()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.shape.CornerSize r1 = r2.getBottomEnd()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.shape.CornerSize r1 = r2.getBottomStart()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CutCornerShape(topStart = "
            r0.<init>(r1)
            androidx.compose.foundation.shape.CornerSize r1 = r2.getTopStart()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", topEnd = "
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.shape.CornerSize r1 = r2.getTopEnd()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", bottomEnd = "
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.shape.CornerSize r1 = r2.getBottomEnd()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", bottomStart = "
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.shape.CornerSize r1 = r2.getBottomStart()
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
