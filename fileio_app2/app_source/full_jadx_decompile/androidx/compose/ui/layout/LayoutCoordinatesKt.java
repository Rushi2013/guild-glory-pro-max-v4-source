package androidx.compose.ui.layout;
/* compiled from: LayoutCoordinates.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0005\u001a\u00020\u0002*\u00020\u0002\u001a\u000f\u0010\u0006\u001a\u00020\u0007*\u00020\u0002¢\u0006\u0002\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0007*\u00020\u0002¢\u0006\u0002\u0010\b\u001a\u000f\u0010\n\u001a\u00020\u0007*\u00020\u0002¢\u0006\u0002\u0010\b\u001a\u000f\u0010\u000b\u001a\u00020\u0007*\u00020\u0002¢\u0006\u0002\u0010\b¨\u0006\f"}, d2 = {"boundsInParent", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "boundsInRoot", "boundsInWindow", "findRootCoordinates", "positionInParent", "Landroidx/compose/ui/geometry/Offset;", "(Landroidx/compose/ui/layout/LayoutCoordinates;)J", "positionInRoot", "positionInWindow", "positionOnScreen", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LayoutCoordinatesKt {
    public static final androidx.compose.ui.geometry.Rect boundsInParent(androidx.compose.ui.layout.LayoutCoordinates r4) {
            androidx.compose.ui.layout.LayoutCoordinates r0 = r4.getParentLayoutCoordinates()
            if (r0 == 0) goto Lf
            r1 = 2
            r2 = 0
            r3 = 0
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.layout.LayoutCoordinates.localBoundingBoxOf$default(r0, r4, r3, r1, r2)
            if (r0 != 0) goto L27
        Lf:
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            long r1 = r4.mo5183getSizeYbymL2g()
            int r1 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r1)
            float r1 = (float) r1
            long r2 = r4.mo5183getSizeYbymL2g()
            int r4 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r2)
            float r4 = (float) r4
            r2 = 0
            r0.<init>(r2, r2, r1, r4)
        L27:
            return r0
    }

    public static final androidx.compose.ui.geometry.Rect boundsInRoot(androidx.compose.ui.layout.LayoutCoordinates r4) {
            androidx.compose.ui.layout.LayoutCoordinates r0 = findRootCoordinates(r4)
            r1 = 2
            r2 = 0
            r3 = 0
            androidx.compose.ui.geometry.Rect r4 = androidx.compose.ui.layout.LayoutCoordinates.localBoundingBoxOf$default(r0, r4, r3, r1, r2)
            return r4
    }

    public static final androidx.compose.ui.geometry.Rect boundsInWindow(androidx.compose.ui.layout.LayoutCoordinates r12) {
            androidx.compose.ui.layout.LayoutCoordinates r0 = findRootCoordinates(r12)
            long r1 = r0.mo5183getSizeYbymL2g()
            int r1 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r1)
            float r1 = (float) r1
            long r2 = r0.mo5183getSizeYbymL2g()
            int r2 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r2)
            float r2 = (float) r2
            androidx.compose.ui.geometry.Rect r12 = boundsInRoot(r12)
            float r3 = r12.getLeft()
            r4 = 0
            int r5 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r5 >= 0) goto L24
            r3 = r4
        L24:
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 <= 0) goto L29
            r3 = r1
        L29:
            float r5 = r12.getTop()
            int r6 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r6 >= 0) goto L32
            r5 = r4
        L32:
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 <= 0) goto L37
            r5 = r2
        L37:
            float r6 = r12.getRight()
            int r7 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r7 >= 0) goto L40
            r6 = r4
        L40:
            int r7 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r7 <= 0) goto L45
            goto L46
        L45:
            r1 = r6
        L46:
            float r12 = r12.getBottom()
            int r6 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r6 >= 0) goto L4f
            goto L50
        L4f:
            r4 = r12
        L50:
            int r12 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r12 <= 0) goto L55
            goto L56
        L55:
            r2 = r4
        L56:
            int r12 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r12 != 0) goto L5b
            goto L5f
        L5b:
            int r12 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r12 != 0) goto L66
        L5f:
            androidx.compose.ui.geometry.Rect$Companion r12 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r12 = r12.getZero()
            return r12
        L66:
            long r6 = androidx.compose.ui.geometry.OffsetKt.Offset(r3, r5)
            long r6 = r0.mo5188localToWindowMKHz9U(r6)
            long r4 = androidx.compose.ui.geometry.OffsetKt.Offset(r1, r5)
            long r4 = r0.mo5188localToWindowMKHz9U(r4)
            long r8 = androidx.compose.ui.geometry.OffsetKt.Offset(r1, r2)
            long r8 = r0.mo5188localToWindowMKHz9U(r8)
            long r1 = androidx.compose.ui.geometry.OffsetKt.Offset(r3, r2)
            long r0 = r0.mo5188localToWindowMKHz9U(r1)
            float r12 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r6)
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            float r10 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r8)
            float r11 = java.lang.Math.min(r3, r10)
            float r11 = java.lang.Math.min(r2, r11)
            float r11 = java.lang.Math.min(r12, r11)
            float r3 = java.lang.Math.max(r3, r10)
            float r2 = java.lang.Math.max(r2, r3)
            float r12 = java.lang.Math.max(r12, r2)
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r6)
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r8)
            float r4 = java.lang.Math.min(r0, r1)
            float r4 = java.lang.Math.min(r3, r4)
            float r4 = java.lang.Math.min(r2, r4)
            float r0 = java.lang.Math.max(r0, r1)
            float r0 = java.lang.Math.max(r3, r0)
            float r0 = java.lang.Math.max(r2, r0)
            androidx.compose.ui.geometry.Rect r1 = new androidx.compose.ui.geometry.Rect
            r1.<init>(r11, r4, r12, r0)
            return r1
    }

    public static final androidx.compose.ui.layout.LayoutCoordinates findRootCoordinates(androidx.compose.ui.layout.LayoutCoordinates r2) {
            androidx.compose.ui.layout.LayoutCoordinates r0 = r2.getParentLayoutCoordinates()
        L4:
            r1 = r0
            r0 = r2
            r2 = r1
            if (r2 == 0) goto Le
            androidx.compose.ui.layout.LayoutCoordinates r0 = r2.getParentLayoutCoordinates()
            goto L4
        Le:
            boolean r2 = r0 instanceof androidx.compose.ui.node.NodeCoordinator
            if (r2 == 0) goto L16
            r2 = r0
            androidx.compose.ui.node.NodeCoordinator r2 = (androidx.compose.ui.node.NodeCoordinator) r2
            goto L17
        L16:
            r2 = 0
        L17:
            if (r2 != 0) goto L1a
            return r0
        L1a:
            androidx.compose.ui.node.NodeCoordinator r0 = r2.getWrappedBy$ui_release()
        L1e:
            r1 = r0
            r0 = r2
            r2 = r1
            if (r2 == 0) goto L28
            androidx.compose.ui.node.NodeCoordinator r0 = r2.getWrappedBy$ui_release()
            goto L1e
        L28:
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            return r0
    }

    public static final long positionInParent(androidx.compose.ui.layout.LayoutCoordinates r3) {
            androidx.compose.ui.layout.LayoutCoordinates r0 = r3.getParentLayoutCoordinates()
            if (r0 == 0) goto L11
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3615getZeroF1C5BW0()
            long r0 = r0.mo5184localPositionOfR5De75A(r3, r1)
            goto L17
        L11:
            androidx.compose.ui.geometry.Offset$Companion r3 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r3.m3615getZeroF1C5BW0()
        L17:
            return r0
    }

    public static final long positionInRoot(androidx.compose.ui.layout.LayoutCoordinates r2) {
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
            long r0 = r2.mo5186localToRootMKHz9U(r0)
            return r0
    }

    public static final long positionInWindow(androidx.compose.ui.layout.LayoutCoordinates r2) {
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
            long r0 = r2.mo5188localToWindowMKHz9U(r0)
            return r0
    }

    public static final long positionOnScreen(androidx.compose.ui.layout.LayoutCoordinates r2) {
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
            long r0 = r2.mo5187localToScreenMKHz9U(r0)
            return r0
    }
}
