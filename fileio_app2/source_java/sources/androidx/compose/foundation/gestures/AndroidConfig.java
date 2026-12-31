package androidx.compose.foundation.gestures;
/* compiled from: AndroidScrollable.android.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/gestures/AndroidConfig;", "Landroidx/compose/foundation/gestures/ScrollConfig;", "()V", "calculateMouseWheelScroll", "Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/ui/unit/Density;", "event", "Landroidx/compose/ui/input/pointer/PointerEvent;", "bounds", "Landroidx/compose/ui/unit/IntSize;", "calculateMouseWheelScroll-8xgXZGE", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/input/pointer/PointerEvent;J)J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AndroidConfig implements androidx.compose.foundation.gestures.ScrollConfig {
    public static final androidx.compose.foundation.gestures.AndroidConfig INSTANCE = null;

    static {
            androidx.compose.foundation.gestures.AndroidConfig r0 = new androidx.compose.foundation.gestures.AndroidConfig
            r0.<init>()
            androidx.compose.foundation.gestures.AndroidConfig.INSTANCE = r0
            return
    }

    private AndroidConfig() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.foundation.gestures.ScrollConfig
    /* renamed from: calculateMouseWheelScroll-8xgXZGE  reason: not valid java name */
    public long mo394calculateMouseWheelScroll8xgXZGE(androidx.compose.ui.unit.Density r7, androidx.compose.ui.input.pointer.PointerEvent r8, long r9) {
            r6 = this;
            java.util.List r8 = r8.getChanges()
            androidx.compose.ui.geometry.Offset$Companion r9 = androidx.compose.ui.geometry.Offset.Companion
            long r9 = r9.m3615getZeroF1C5BW0()
            androidx.compose.ui.geometry.Offset r9 = androidx.compose.ui.geometry.Offset.m3588boximpl(r9)
            int r10 = r8.size()
            r0 = 0
        L13:
            if (r0 >= r10) goto L2e
            java.lang.Object r1 = r8.get(r0)
            androidx.compose.ui.input.pointer.PointerInputChange r1 = (androidx.compose.ui.input.pointer.PointerInputChange) r1
            long r2 = r9.m3609unboximpl()
            long r4 = r1.m5048getScrollDeltaF1C5BW0()
            long r1 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r2, r4)
            androidx.compose.ui.geometry.Offset r9 = androidx.compose.ui.geometry.Offset.m3588boximpl(r1)
            int r0 = r0 + 1
            goto L13
        L2e:
            long r8 = r9.m3609unboximpl()
            r10 = 64
            float r10 = (float) r10
            float r10 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r10)
            float r7 = r7.mo373toPx0680j_4(r10)
            float r7 = -r7
            long r7 = androidx.compose.ui.geometry.Offset.m3606timestuRUvjQ(r8, r7)
            return r7
    }
}
