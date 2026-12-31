package androidx.compose.foundation.gestures;
/* compiled from: TransformGestureDetector.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0005\u001a\u00020\u0002*\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\t\u001a\u0014\u0010\n\u001a\u00020\u0001*\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b\u001a\u000f\u0010\u000b\u001a\u00020\u0002*\u00020\u0006¢\u0006\u0002\u0010\f\u001a\n\u0010\r\u001a\u00020\u0001*\u00020\u0006\u001a\n\u0010\u000e\u001a\u00020\u0001*\u00020\u0006\u001a~\u0010\u000f\u001a\u00020\u0010*\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\b2`\u0010\u0013\u001a\\\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00100\u0014H\u0086@¢\u0006\u0002\u0010\u001b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, d2 = {"angle", "", "Landroidx/compose/ui/geometry/Offset;", "angle-k-4lQ0M", "(J)F", "calculateCentroid", "Landroidx/compose/ui/input/pointer/PointerEvent;", "useCurrent", "", "(Landroidx/compose/ui/input/pointer/PointerEvent;Z)J", "calculateCentroidSize", "calculatePan", "(Landroidx/compose/ui/input/pointer/PointerEvent;)J", "calculateRotation", "calculateZoom", "detectTransformGestures", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "panZoomLock", "onGesture", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "centroid", "pan", "zoom", "rotation", "(Landroidx/compose/ui/input/pointer/PointerInputScope;ZLkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TransformGestureDetectorKt {
    /* renamed from: angle-k-4lQ0M  reason: not valid java name */
    private static final float m508anglek4lQ0M(long r2) {
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L12
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L12
            goto L2a
        L12:
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
            double r0 = (double) r0
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            double r2 = (double) r2
            double r2 = java.lang.Math.atan2(r0, r2)
            float r2 = (float) r2
            float r2 = -r2
            r3 = 1127481344(0x43340000, float:180.0)
            float r2 = r2 * r3
            r3 = 1078530011(0x40490fdb, float:3.1415927)
            float r1 = r2 / r3
        L2a:
            return r1
    }

    public static final long calculateCentroid(androidx.compose.ui.input.pointer.PointerEvent r7, boolean r8) {
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
            java.util.List r7 = r7.getChanges()
            int r2 = r7.size()
            r3 = 0
            r4 = r3
        L10:
            if (r3 >= r2) goto L38
            java.lang.Object r5 = r7.get(r3)
            androidx.compose.ui.input.pointer.PointerInputChange r5 = (androidx.compose.ui.input.pointer.PointerInputChange) r5
            boolean r6 = r5.getPressed()
            if (r6 == 0) goto L35
            boolean r6 = r5.getPreviousPressed()
            if (r6 == 0) goto L35
            if (r8 == 0) goto L2b
            long r5 = r5.m5046getPositionF1C5BW0()
            goto L2f
        L2b:
            long r5 = r5.m5047getPreviousPositionF1C5BW0()
        L2f:
            long r0 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r0, r5)
            int r4 = r4 + 1
        L35:
            int r3 = r3 + 1
            goto L10
        L38:
            if (r4 != 0) goto L41
            androidx.compose.ui.geometry.Offset$Companion r7 = androidx.compose.ui.geometry.Offset.Companion
            long r7 = r7.m3614getUnspecifiedF1C5BW0()
            goto L46
        L41:
            float r7 = (float) r4
            long r7 = androidx.compose.ui.geometry.Offset.m3594divtuRUvjQ(r0, r7)
        L46:
            return r7
    }

    public static /* synthetic */ long calculateCentroid$default(androidx.compose.ui.input.pointer.PointerEvent r0, boolean r1, int r2, java.lang.Object r3) {
            r3 = 1
            r2 = r2 & r3
            if (r2 == 0) goto L5
            r1 = r3
        L5:
            long r0 = calculateCentroid(r0, r1)
            return r0
    }

    public static final float calculateCentroidSize(androidx.compose.ui.input.pointer.PointerEvent r8, boolean r9) {
            long r0 = calculateCentroid(r8, r9)
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r2.m3614getUnspecifiedF1C5BW0()
            boolean r2 = androidx.compose.ui.geometry.Offset.m3596equalsimpl0(r0, r2)
            r3 = 0
            if (r2 == 0) goto L12
            return r3
        L12:
            java.util.List r8 = r8.getChanges()
            int r2 = r8.size()
            r4 = 0
            r5 = r4
        L1c:
            if (r4 >= r2) goto L49
            java.lang.Object r6 = r8.get(r4)
            androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.ui.input.pointer.PointerInputChange) r6
            boolean r7 = r6.getPressed()
            if (r7 == 0) goto L46
            boolean r7 = r6.getPreviousPressed()
            if (r7 == 0) goto L46
            if (r9 == 0) goto L37
            long r6 = r6.m5046getPositionF1C5BW0()
            goto L3b
        L37:
            long r6 = r6.m5047getPreviousPositionF1C5BW0()
        L3b:
            long r6 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r6, r0)
            float r6 = androidx.compose.ui.geometry.Offset.m3597getDistanceimpl(r6)
            float r3 = r3 + r6
            int r5 = r5 + 1
        L46:
            int r4 = r4 + 1
            goto L1c
        L49:
            float r8 = (float) r5
            float r3 = r3 / r8
            return r3
    }

    public static /* synthetic */ float calculateCentroidSize$default(androidx.compose.ui.input.pointer.PointerEvent r0, boolean r1, int r2, java.lang.Object r3) {
            r3 = 1
            r2 = r2 & r3
            if (r2 == 0) goto L5
            r1 = r3
        L5:
            float r0 = calculateCentroidSize(r0, r1)
            return r0
    }

    public static final long calculatePan(androidx.compose.ui.input.pointer.PointerEvent r4) {
            r0 = 1
            long r0 = calculateCentroid(r4, r0)
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r2.m3614getUnspecifiedF1C5BW0()
            boolean r2 = androidx.compose.ui.geometry.Offset.m3596equalsimpl0(r0, r2)
            if (r2 == 0) goto L18
            androidx.compose.ui.geometry.Offset$Companion r4 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r4.m3615getZeroF1C5BW0()
            return r0
        L18:
            r2 = 0
            long r2 = calculateCentroid(r4, r2)
            long r0 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r0, r2)
            return r0
    }

    public static final float calculateRotation(androidx.compose.ui.input.pointer.PointerEvent r15) {
            java.util.List r0 = r15.getChanges()
            int r1 = r0.size()
            r2 = 0
            r3 = r2
            r4 = r3
        Lb:
            r5 = 1
            if (r3 >= r1) goto L26
            java.lang.Object r6 = r0.get(r3)
            androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.ui.input.pointer.PointerInputChange) r6
            boolean r7 = r6.getPreviousPressed()
            if (r7 == 0) goto L21
            boolean r6 = r6.getPressed()
            if (r6 == 0) goto L21
            goto L22
        L21:
            r5 = r2
        L22:
            int r4 = r4 + r5
            int r3 = r3 + 1
            goto Lb
        L26:
            r0 = 2
            r1 = 0
            if (r4 >= r0) goto L2b
            return r1
        L2b:
            long r3 = calculateCentroid(r15, r5)
            long r5 = calculateCentroid(r15, r2)
            java.util.List r15 = r15.getChanges()
            int r0 = r15.size()
            r7 = r1
            r8 = r7
        L3d:
            if (r2 >= r0) goto L8c
            java.lang.Object r9 = r15.get(r2)
            androidx.compose.ui.input.pointer.PointerInputChange r9 = (androidx.compose.ui.input.pointer.PointerInputChange) r9
            boolean r10 = r9.getPressed()
            if (r10 == 0) goto L89
            boolean r10 = r9.getPreviousPressed()
            if (r10 == 0) goto L89
            long r10 = r9.m5046getPositionF1C5BW0()
            long r12 = r9.m5047getPreviousPositionF1C5BW0()
            long r12 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r12, r5)
            long r9 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r10, r3)
            float r11 = m508anglek4lQ0M(r12)
            float r14 = m508anglek4lQ0M(r9)
            float r14 = r14 - r11
            long r9 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r9, r12)
            float r9 = androidx.compose.ui.geometry.Offset.m3597getDistanceimpl(r9)
            r10 = 1073741824(0x40000000, float:2.0)
            float r9 = r9 / r10
            r10 = 1127481344(0x43340000, float:180.0)
            int r10 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            r11 = 1135869952(0x43b40000, float:360.0)
            if (r10 <= 0) goto L7f
            float r14 = r14 - r11
            goto L86
        L7f:
            r10 = -1020002304(0xffffffffc3340000, float:-180.0)
            int r10 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            if (r10 >= 0) goto L86
            float r14 = r14 + r11
        L86:
            float r14 = r14 * r9
            float r8 = r8 + r14
            float r7 = r7 + r9
        L89:
            int r2 = r2 + 1
            goto L3d
        L8c:
            int r15 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r15 != 0) goto L91
            goto L93
        L91:
            float r1 = r8 / r7
        L93:
            return r1
    }

    public static final float calculateZoom(androidx.compose.ui.input.pointer.PointerEvent r3) {
            r0 = 1
            float r0 = calculateCentroidSize(r3, r0)
            r1 = 0
            float r3 = calculateCentroidSize(r3, r1)
            r1 = 0
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 != 0) goto L10
            goto L14
        L10:
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L17
        L14:
            r3 = 1065353216(0x3f800000, float:1.0)
            return r3
        L17:
            float r0 = r0 / r3
            return r0
    }

    public static final java.lang.Object detectTransformGestures(androidx.compose.ui.input.pointer.PointerInputScope r2, boolean r3, kotlin.jvm.functions.Function4<? super androidx.compose.ui.geometry.Offset, ? super androidx.compose.ui.geometry.Offset, ? super java.lang.Float, ? super java.lang.Float, kotlin.Unit> r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            androidx.compose.foundation.gestures.TransformGestureDetectorKt$detectTransformGestures$2 r0 = new androidx.compose.foundation.gestures.TransformGestureDetectorKt$detectTransformGestures$2
            r1 = 0
            r0.<init>(r3, r4, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.Object r2 = androidx.compose.foundation.gestures.ForEachGestureKt.awaitEachGesture(r2, r0, r5)
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r3) goto L13
            return r2
        L13:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }

    public static /* synthetic */ java.lang.Object detectTransformGestures$default(androidx.compose.ui.input.pointer.PointerInputScope r0, boolean r1, kotlin.jvm.functions.Function4 r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            r4 = r4 & 1
            if (r4 == 0) goto L5
            r1 = 0
        L5:
            java.lang.Object r0 = detectTransformGestures(r0, r1, r2, r3)
            return r0
    }
}
