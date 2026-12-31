package androidx.compose.foundation.shape;
/* compiled from: AbsoluteRoundedCornerShape.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J(\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0016JB\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0096\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0019\u0010\u001e\u001a\u00020\u001f*\u00020\u0011H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b \u0010!\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\""}, d2 = {"Landroidx/compose/foundation/shape/AbsoluteRoundedCornerShape;", "Landroidx/compose/foundation/shape/CornerBasedShape;", "topLeft", "Landroidx/compose/foundation/shape/CornerSize;", "topRight", "bottomRight", "bottomLeft", "(Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;)V", "copy", "topStart", "topEnd", "bottomEnd", "bottomStart", "createOutline", "Landroidx/compose/ui/graphics/Outline;", "size", "Landroidx/compose/ui/geometry/Size;", "", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "createOutline-LjSzlW0", "(JFFFFLandroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/graphics/Outline;", "equals", "", "other", "", "hashCode", "", "toString", "", "toRadius", "Landroidx/compose/ui/geometry/CornerRadius;", "toRadius-Bz7bX_o", "(F)J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AbsoluteRoundedCornerShape extends androidx.compose.foundation.shape.CornerBasedShape {
    public static final int $stable = 0;

    static {
            return
    }

    public AbsoluteRoundedCornerShape(androidx.compose.foundation.shape.CornerSize r1, androidx.compose.foundation.shape.CornerSize r2, androidx.compose.foundation.shape.CornerSize r3, androidx.compose.foundation.shape.CornerSize r4) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    /* renamed from: toRadius-Bz7bX_o  reason: not valid java name */
    private final long m951toRadiusBz7bX_o(float r4) {
            r3 = this;
            r0 = 2
            r1 = 0
            r2 = 0
            long r0 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius$default(r4, r2, r0, r1)
            return r0
    }

    @Override // androidx.compose.foundation.shape.CornerBasedShape
    public androidx.compose.foundation.shape.AbsoluteRoundedCornerShape copy(androidx.compose.foundation.shape.CornerSize r2, androidx.compose.foundation.shape.CornerSize r3, androidx.compose.foundation.shape.CornerSize r4, androidx.compose.foundation.shape.CornerSize r5) {
            r1 = this;
            androidx.compose.foundation.shape.AbsoluteRoundedCornerShape r0 = new androidx.compose.foundation.shape.AbsoluteRoundedCornerShape
            r0.<init>(r2, r3, r4, r5)
            return r0
    }

    @Override // androidx.compose.foundation.shape.CornerBasedShape
    public /* bridge */ /* synthetic */ androidx.compose.foundation.shape.CornerBasedShape copy(androidx.compose.foundation.shape.CornerSize r1, androidx.compose.foundation.shape.CornerSize r2, androidx.compose.foundation.shape.CornerSize r3, androidx.compose.foundation.shape.CornerSize r4) {
            r0 = this;
            androidx.compose.foundation.shape.AbsoluteRoundedCornerShape r1 = r0.copy(r1, r2, r3, r4)
            androidx.compose.foundation.shape.CornerBasedShape r1 = (androidx.compose.foundation.shape.CornerBasedShape) r1
            return r1
    }

    @Override // androidx.compose.foundation.shape.CornerBasedShape
    /* renamed from: createOutline-LjSzlW0 */
    public androidx.compose.ui.graphics.Outline mo947createOutlineLjSzlW0(long r16, float r18, float r19, float r20, float r21, androidx.compose.ui.unit.LayoutDirection r22) {
            r15 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            float r4 = r0 + r1
            float r4 = r4 + r2
            float r4 = r4 + r3
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L1d
            androidx.compose.ui.graphics.Outline$Rectangle r0 = new androidx.compose.ui.graphics.Outline$Rectangle
            androidx.compose.ui.geometry.Rect r1 = androidx.compose.ui.geometry.SizeKt.m3689toRectuvyYCjk(r16)
            r0.<init>(r1)
            androidx.compose.ui.graphics.Outline r0 = (androidx.compose.ui.graphics.Outline) r0
            goto L41
        L1d:
            androidx.compose.ui.graphics.Outline$Rounded r4 = new androidx.compose.ui.graphics.Outline$Rounded
            androidx.compose.ui.geometry.Rect r6 = androidx.compose.ui.geometry.SizeKt.m3689toRectuvyYCjk(r16)
            r7 = 2
            r8 = 0
            long r9 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius$default(r0, r5, r7, r8)
            long r0 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius$default(r1, r5, r7, r8)
            long r11 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius$default(r2, r5, r7, r8)
            long r13 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius$default(r3, r5, r7, r8)
            r7 = r9
            r9 = r0
            androidx.compose.ui.geometry.RoundRect r0 = androidx.compose.ui.geometry.RoundRectKt.m3651RoundRectZAM2FJo(r6, r7, r9, r11, r13)
            r4.<init>(r0)
            r0 = r4
            androidx.compose.ui.graphics.Outline r0 = (androidx.compose.ui.graphics.Outline) r0
        L41:
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.shape.AbsoluteRoundedCornerShape
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.shape.CornerSize r1 = r4.getTopStart()
            androidx.compose.foundation.shape.AbsoluteRoundedCornerShape r5 = (androidx.compose.foundation.shape.AbsoluteRoundedCornerShape) r5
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
            java.lang.String r1 = "AbsoluteRoundedCornerShape(topLeft = "
            r0.<init>(r1)
            androidx.compose.foundation.shape.CornerSize r1 = r2.getTopStart()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", topRight = "
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.shape.CornerSize r1 = r2.getTopEnd()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", bottomRight = "
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.shape.CornerSize r1 = r2.getBottomEnd()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", bottomLeft = "
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.shape.CornerSize r1 = r2.getBottomStart()
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
