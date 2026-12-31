package androidx.compose.ui.node;
/* compiled from: NodeCoordinator.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0000J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\u00020\u000bX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\r\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/node/LayerPositionalProperties;", "", "()V", "cameraDistance", "", "rotationX", "rotationY", "rotationZ", "scaleX", "scaleY", "transformOrigin", "Landroidx/compose/ui/graphics/TransformOrigin;", "J", "translationX", "translationY", "copyFrom", "", "scope", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "other", "hasSameValuesAs", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class LayerPositionalProperties {
    private float cameraDistance;
    private float rotationX;
    private float rotationY;
    private float rotationZ;
    private float scaleX;
    private float scaleY;
    private long transformOrigin;
    private float translationX;
    private float translationY;

    public LayerPositionalProperties() {
            r2 = this;
            r2.<init>()
            r0 = 1065353216(0x3f800000, float:1.0)
            r2.scaleX = r0
            r2.scaleY = r0
            r0 = 1090519040(0x41000000, float:8.0)
            r2.cameraDistance = r0
            androidx.compose.ui.graphics.TransformOrigin$Companion r0 = androidx.compose.ui.graphics.TransformOrigin.Companion
            long r0 = r0.m4231getCenterSzJe1aQ()
            r2.transformOrigin = r0
            return
    }

    public final void copyFrom(androidx.compose.ui.graphics.GraphicsLayerScope r3) {
            r2 = this;
            float r0 = r3.getScaleX()
            r2.scaleX = r0
            float r0 = r3.getScaleY()
            r2.scaleY = r0
            float r0 = r3.getTranslationX()
            r2.translationX = r0
            float r0 = r3.getTranslationY()
            r2.translationY = r0
            float r0 = r3.getRotationX()
            r2.rotationX = r0
            float r0 = r3.getRotationY()
            r2.rotationY = r0
            float r0 = r3.getRotationZ()
            r2.rotationZ = r0
            float r0 = r3.getCameraDistance()
            r2.cameraDistance = r0
            long r0 = r3.mo4029getTransformOriginSzJe1aQ()
            r2.transformOrigin = r0
            return
    }

    public final void copyFrom(androidx.compose.ui.node.LayerPositionalProperties r3) {
            r2 = this;
            float r0 = r3.scaleX
            r2.scaleX = r0
            float r0 = r3.scaleY
            r2.scaleY = r0
            float r0 = r3.translationX
            r2.translationX = r0
            float r0 = r3.translationY
            r2.translationY = r0
            float r0 = r3.rotationX
            r2.rotationX = r0
            float r0 = r3.rotationY
            r2.rotationY = r0
            float r0 = r3.rotationZ
            r2.rotationZ = r0
            float r0 = r3.cameraDistance
            r2.cameraDistance = r0
            long r0 = r3.transformOrigin
            r2.transformOrigin = r0
            return
    }

    public final boolean hasSameValuesAs(androidx.compose.ui.node.LayerPositionalProperties r5) {
            r4 = this;
            float r0 = r4.scaleX
            float r1 = r5.scaleX
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L4c
            float r0 = r4.scaleY
            float r1 = r5.scaleY
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L4c
            float r0 = r4.translationX
            float r1 = r5.translationX
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L4c
            float r0 = r4.translationY
            float r1 = r5.translationY
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L4c
            float r0 = r4.rotationX
            float r1 = r5.rotationX
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L4c
            float r0 = r4.rotationY
            float r1 = r5.rotationY
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L4c
            float r0 = r4.rotationZ
            float r1 = r5.rotationZ
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L4c
            float r0 = r4.cameraDistance
            float r1 = r5.cameraDistance
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L4c
            long r0 = r4.transformOrigin
            long r2 = r5.transformOrigin
            boolean r5 = androidx.compose.ui.graphics.TransformOrigin.m4225equalsimpl0(r0, r2)
            if (r5 == 0) goto L4c
            r5 = 1
            goto L4d
        L4c:
            r5 = 0
        L4d:
            return r5
    }
}
