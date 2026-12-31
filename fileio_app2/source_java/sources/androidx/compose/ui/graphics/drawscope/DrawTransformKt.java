package androidx.compose.ui.graphics.drawscope;
/* compiled from: DrawTransform.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0000\u001a\u00020\u0003H\u0086\b\u001a!\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0086\b\u001a)\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tH\u0086\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a)\u0010\f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tH\u0086\bø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000e"}, d2 = {"inset", "", "Landroidx/compose/ui/graphics/drawscope/DrawTransform;", "", "horizontal", "vertical", "rotateRad", "radians", "pivot", "Landroidx/compose/ui/geometry/Offset;", "rotateRad-0AR0LA0", "(Landroidx/compose/ui/graphics/drawscope/DrawTransform;FJ)V", "scale", "scale-0AR0LA0", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DrawTransformKt {
    public static final void inset(androidx.compose.ui.graphics.drawscope.DrawTransform r0, float r1) {
            r0.inset(r1, r1, r1, r1)
            return
    }

    public static final void inset(androidx.compose.ui.graphics.drawscope.DrawTransform r0, float r1, float r2) {
            r0.inset(r1, r2, r1, r2)
            return
    }

    public static /* synthetic */ void inset$default(androidx.compose.ui.graphics.drawscope.DrawTransform r1, float r2, float r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto L6
            r2 = r0
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lb
            r3 = r0
        Lb:
            r1.inset(r2, r3, r2, r3)
            return
    }

    /* renamed from: rotateRad-0AR0LA0  reason: not valid java name */
    public static final void m4461rotateRad0AR0LA0(androidx.compose.ui.graphics.drawscope.DrawTransform r0, float r1, long r2) {
            float r1 = androidx.compose.ui.graphics.DegreesKt.degrees(r1)
            r0.mo4323rotateUv8p0NA(r1, r2)
            return
    }

    /* renamed from: rotateRad-0AR0LA0$default  reason: not valid java name */
    public static /* synthetic */ void m4462rotateRad0AR0LA0$default(androidx.compose.ui.graphics.drawscope.DrawTransform r0, float r1, long r2, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L8
            long r2 = r0.mo4321getCenterF1C5BW0()
        L8:
            float r1 = androidx.compose.ui.graphics.DegreesKt.degrees(r1)
            r0.mo4323rotateUv8p0NA(r1, r2)
            return
    }

    /* renamed from: scale-0AR0LA0  reason: not valid java name */
    public static final void m4463scale0AR0LA0(androidx.compose.ui.graphics.drawscope.DrawTransform r0, float r1, long r2) {
            r0.mo4324scale0AR0LA0(r1, r1, r2)
            return
    }

    /* renamed from: scale-0AR0LA0$default  reason: not valid java name */
    public static /* synthetic */ void m4464scale0AR0LA0$default(androidx.compose.ui.graphics.drawscope.DrawTransform r0, float r1, long r2, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L8
            long r2 = r0.mo4321getCenterF1C5BW0()
        L8:
            r0.mo4324scale0AR0LA0(r1, r1, r2)
            return
    }
}
