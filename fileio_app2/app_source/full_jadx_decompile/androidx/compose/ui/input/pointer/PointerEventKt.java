package androidx.compose.ui.input.pointer;
/* compiled from: PointerEvent.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0007\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0002\u001a\f\u0010\u0007\u001a\u00020\b*\u00020\u0002H\u0007\u001a\f\u0010\t\u001a\u00020\b*\u00020\u0002H\u0007\u001a\f\u0010\n\u001a\u00020\b*\u00020\u0002H\u0007\u001a\u001e\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\f\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a$\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u000f\u0010\u0014\u001a\u00020\u0015*\u00020\u0002¢\u0006\u0002\u0010\u0016\u001a\f\u0010\u0017\u001a\u00020\u0001*\u00020\u0002H\u0007\u001a\u000f\u0010\u0018\u001a\u00020\u0015*\u00020\u0002¢\u0006\u0002\u0010\u0016\u001a\u001b\u0010\u0019\u001a\u00020\u0015*\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010\u001b\u001a\n\u0010\u001c\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u001d\u001a\u00020\u0001*\u00020\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, d2 = {"anyChangeConsumed", "", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "changedToDown", "changedToDownIgnoreConsumed", "changedToUp", "changedToUpIgnoreConsumed", "consumeAllChanges", "", "consumeDownChange", "consumePositionChange", "isOutOfBounds", "size", "Landroidx/compose/ui/unit/IntSize;", "isOutOfBounds-O0kMr_c", "(Landroidx/compose/ui/input/pointer/PointerInputChange;J)Z", "extendedTouchPadding", "Landroidx/compose/ui/geometry/Size;", "isOutOfBounds-jwHxaWs", "(Landroidx/compose/ui/input/pointer/PointerInputChange;JJ)Z", "positionChange", "Landroidx/compose/ui/geometry/Offset;", "(Landroidx/compose/ui/input/pointer/PointerInputChange;)J", "positionChangeConsumed", "positionChangeIgnoreConsumed", "positionChangeInternal", "ignoreConsumed", "(Landroidx/compose/ui/input/pointer/PointerInputChange;Z)J", "positionChanged", "positionChangedIgnoreConsumed", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PointerEventKt {
    @kotlin.Deprecated(message = "Partial consumption has been deprecated. Use isConsumed instead", replaceWith = @kotlin.ReplaceWith(expression = "isConsumed", imports = {}))
    public static final boolean anyChangeConsumed(androidx.compose.ui.input.pointer.PointerInputChange r0) {
            boolean r0 = r0.isConsumed()
            return r0
    }

    public static final boolean changedToDown(androidx.compose.ui.input.pointer.PointerInputChange r1) {
            boolean r0 = r1.isConsumed()
            if (r0 != 0) goto L14
            boolean r0 = r1.getPreviousPressed()
            if (r0 != 0) goto L14
            boolean r1 = r1.getPressed()
            if (r1 == 0) goto L14
            r1 = 1
            goto L15
        L14:
            r1 = 0
        L15:
            return r1
    }

    public static final boolean changedToDownIgnoreConsumed(androidx.compose.ui.input.pointer.PointerInputChange r1) {
            boolean r0 = r1.getPreviousPressed()
            if (r0 != 0) goto Le
            boolean r1 = r1.getPressed()
            if (r1 == 0) goto Le
            r1 = 1
            goto Lf
        Le:
            r1 = 0
        Lf:
            return r1
    }

    public static final boolean changedToUp(androidx.compose.ui.input.pointer.PointerInputChange r1) {
            boolean r0 = r1.isConsumed()
            if (r0 != 0) goto L14
            boolean r0 = r1.getPreviousPressed()
            if (r0 == 0) goto L14
            boolean r1 = r1.getPressed()
            if (r1 != 0) goto L14
            r1 = 1
            goto L15
        L14:
            r1 = 0
        L15:
            return r1
    }

    public static final boolean changedToUpIgnoreConsumed(androidx.compose.ui.input.pointer.PointerInputChange r1) {
            boolean r0 = r1.getPreviousPressed()
            if (r0 == 0) goto Le
            boolean r1 = r1.getPressed()
            if (r1 != 0) goto Le
            r1 = 1
            goto Lf
        Le:
            r1 = 0
        Lf:
            return r1
    }

    @kotlin.Deprecated(message = "Use consume() instead", replaceWith = @kotlin.ReplaceWith(expression = "consume()", imports = {}))
    public static final void consumeAllChanges(androidx.compose.ui.input.pointer.PointerInputChange r0) {
            r0.consume()
            return
    }

    @kotlin.Deprecated(message = "Partial consumption has been deprecated. Use consume() instead.", replaceWith = @kotlin.ReplaceWith(expression = "if (pressed != previousPressed) consume()", imports = {}))
    public static final void consumeDownChange(androidx.compose.ui.input.pointer.PointerInputChange r2) {
            boolean r0 = r2.getPressed()
            boolean r1 = r2.getPreviousPressed()
            if (r0 == r1) goto Ld
            r2.consume()
        Ld:
            return
    }

    @kotlin.Deprecated(message = "Partial consumption has been deprecated. Use consume() instead.", replaceWith = @kotlin.ReplaceWith(expression = "if (positionChange() != Offset.Zero) consume()", imports = {}))
    public static final void consumePositionChange(androidx.compose.ui.input.pointer.PointerInputChange r4) {
            long r0 = positionChange(r4)
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r2.m3615getZeroF1C5BW0()
            boolean r0 = androidx.compose.ui.geometry.Offset.m3596equalsimpl0(r0, r2)
            if (r0 != 0) goto L13
            r4.consume()
        L13:
            return
    }

    @kotlin.Deprecated(message = "Use isOutOfBounds() that supports minimum touch target", replaceWith = @kotlin.ReplaceWith(expression = "this.isOutOfBounds(size, extendedTouchPadding)", imports = {}))
    /* renamed from: isOutOfBounds-O0kMr_c  reason: not valid java name */
    public static final boolean m4990isOutOfBoundsO0kMr_c(androidx.compose.ui.input.pointer.PointerInputChange r3, long r4) {
            long r0 = r3.m5046getPositionF1C5BW0()
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
            int r1 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r4)
            int r4 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r4)
            r5 = 0
            int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r2 < 0) goto L2a
            float r1 = (float) r1
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 > 0) goto L2a
            int r3 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r3 < 0) goto L2a
            float r3 = (float) r4
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 <= 0) goto L28
            goto L2a
        L28:
            r3 = 0
            goto L2b
        L2a:
            r3 = 1
        L2b:
            return r3
    }

    /* renamed from: isOutOfBounds-jwHxaWs  reason: not valid java name */
    public static final boolean m4991isOutOfBoundsjwHxaWs(androidx.compose.ui.input.pointer.PointerInputChange r4, long r5, long r7) {
            int r0 = r4.m5049getTypeT8wyACA()
            androidx.compose.ui.input.pointer.PointerType$Companion r1 = androidx.compose.ui.input.pointer.PointerType.Companion
            int r1 = r1.m5125getTouchT8wyACA()
            boolean r0 = androidx.compose.ui.input.pointer.PointerType.m5118equalsimpl0(r0, r1)
            if (r0 != 0) goto L15
            boolean r4 = m4990isOutOfBoundsO0kMr_c(r4, r5)
            return r4
        L15:
            long r0 = r4.m5046getPositionF1C5BW0()
            float r4 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
            float r1 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r7)
            float r1 = -r1
            int r2 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r5)
            float r2 = (float) r2
            float r3 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r7)
            float r2 = r2 + r3
            float r3 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r7)
            float r3 = -r3
            int r5 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r5)
            float r5 = (float) r5
            float r6 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r7)
            float r5 = r5 + r6
            int r6 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r6 < 0) goto L52
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 > 0) goto L52
            int r4 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r4 < 0) goto L52
            int r4 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r4 <= 0) goto L50
            goto L52
        L50:
            r4 = 0
            goto L53
        L52:
            r4 = 1
        L53:
            return r4
    }

    public static final long positionChange(androidx.compose.ui.input.pointer.PointerInputChange r2) {
            r0 = 0
            long r0 = positionChangeInternal(r2, r0)
            return r0
    }

    @kotlin.Deprecated(message = "Partial consumption has been deprecated. Use isConsumed instead", replaceWith = @kotlin.ReplaceWith(expression = "isConsumed", imports = {}))
    public static final boolean positionChangeConsumed(androidx.compose.ui.input.pointer.PointerInputChange r0) {
            boolean r0 = r0.isConsumed()
            return r0
    }

    public static final long positionChangeIgnoreConsumed(androidx.compose.ui.input.pointer.PointerInputChange r2) {
            r0 = 1
            long r0 = positionChangeInternal(r2, r0)
            return r0
    }

    private static final long positionChangeInternal(androidx.compose.ui.input.pointer.PointerInputChange r4, boolean r5) {
            long r0 = r4.m5047getPreviousPositionF1C5BW0()
            long r2 = r4.m5046getPositionF1C5BW0()
            long r0 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r2, r0)
            if (r5 != 0) goto L1a
            boolean r4 = r4.isConsumed()
            if (r4 == 0) goto L1a
            androidx.compose.ui.geometry.Offset$Companion r4 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r4.m3615getZeroF1C5BW0()
        L1a:
            return r0
    }

    static /* synthetic */ long positionChangeInternal$default(androidx.compose.ui.input.pointer.PointerInputChange r0, boolean r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            long r0 = positionChangeInternal(r0, r1)
            return r0
    }

    public static final boolean positionChanged(androidx.compose.ui.input.pointer.PointerInputChange r4) {
            r0 = 0
            long r0 = positionChangeInternal(r4, r0)
            androidx.compose.ui.geometry.Offset$Companion r4 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r4.m3615getZeroF1C5BW0()
            boolean r4 = androidx.compose.ui.geometry.Offset.m3596equalsimpl0(r0, r2)
            r4 = r4 ^ 1
            return r4
    }

    public static final boolean positionChangedIgnoreConsumed(androidx.compose.ui.input.pointer.PointerInputChange r5) {
            r0 = 1
            long r1 = positionChangeInternal(r5, r0)
            androidx.compose.ui.geometry.Offset$Companion r5 = androidx.compose.ui.geometry.Offset.Companion
            long r3 = r5.m3615getZeroF1C5BW0()
            boolean r5 = androidx.compose.ui.geometry.Offset.m3596equalsimpl0(r1, r3)
            r5 = r5 ^ r0
            return r5
    }
}
