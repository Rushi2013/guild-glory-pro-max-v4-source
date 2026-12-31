package androidx.compose.foundation.text.input.internal;
/* compiled from: MathUtils.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a#\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H\u0080\b\u001a\u001e\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a&\u0010\f\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0011\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H\u0080\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0012"}, d2 = {"addExactOrElse", "", "right", "defaultValue", "Lkotlin/Function0;", "distanceSquaredToClosestCornerFromOutside", "", "Landroidx/compose/ui/geometry/Offset;", "rect", "Landroidx/compose/ui/geometry/Rect;", "distanceSquaredToClosestCornerFromOutside-3MmeM6k", "(JLandroidx/compose/ui/geometry/Rect;)F", "findClosestRect", "rect1", "rect2", "findClosestRect-9KIMszo", "(JLandroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/geometry/Rect;)I", "subtractExactOrElse", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MathUtilsKt {
    public static final int addExactOrElse(int r1, int r2, kotlin.jvm.functions.Function0<java.lang.Integer> r3) {
            int r0 = r1 + r2
            r1 = r1 ^ r0
            r2 = r2 ^ r0
            r1 = r1 & r2
            if (r1 >= 0) goto L11
            java.lang.Object r1 = r3.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            int r0 = r1.intValue()
        L11:
            return r0
    }

    /* renamed from: distanceSquaredToClosestCornerFromOutside-3MmeM6k  reason: not valid java name */
    private static final float m1175distanceSquaredToClosestCornerFromOutside3MmeM6k(long r3, androidx.compose.ui.geometry.Rect r5) {
            boolean r0 = androidx.compose.foundation.text.selection.SelectionManagerKt.m1380containsInclusiveUv8p0NA(r5, r3)
            if (r0 == 0) goto L8
            r3 = 0
            return r3
        L8:
            long r0 = r5.m3634getTopLeftF1C5BW0()
            long r0 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r0, r3)
            float r0 = androidx.compose.ui.geometry.Offset.m3598getDistanceSquaredimpl(r0)
            r1 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 >= 0) goto L1c
            goto L1d
        L1c:
            r0 = r1
        L1d:
            long r1 = r5.m3635getTopRightF1C5BW0()
            long r1 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r1, r3)
            float r1 = androidx.compose.ui.geometry.Offset.m3598getDistanceSquaredimpl(r1)
            int r2 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r2 >= 0) goto L2e
            r0 = r1
        L2e:
            long r1 = r5.m3627getBottomLeftF1C5BW0()
            long r1 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r1, r3)
            float r1 = androidx.compose.ui.geometry.Offset.m3598getDistanceSquaredimpl(r1)
            int r2 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r2 >= 0) goto L3f
            r0 = r1
        L3f:
            long r1 = r5.m3628getBottomRightF1C5BW0()
            long r3 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r1, r3)
            float r3 = androidx.compose.ui.geometry.Offset.m3598getDistanceSquaredimpl(r3)
            int r4 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r4 >= 0) goto L50
            r0 = r3
        L50:
            return r0
    }

    /* renamed from: findClosestRect-9KIMszo  reason: not valid java name */
    public static final int m1176findClosestRect9KIMszo(long r0, androidx.compose.ui.geometry.Rect r2, androidx.compose.ui.geometry.Rect r3) {
            float r2 = m1175distanceSquaredToClosestCornerFromOutside3MmeM6k(r0, r2)
            float r0 = m1175distanceSquaredToClosestCornerFromOutside3MmeM6k(r0, r3)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto Le
            r0 = 0
            return r0
        Le:
            if (r0 >= 0) goto L12
            r0 = -1
            goto L13
        L12:
            r0 = 1
        L13:
            return r0
    }

    public static final int subtractExactOrElse(int r1, int r2, kotlin.jvm.functions.Function0<java.lang.Integer> r3) {
            int r0 = r1 - r2
            r2 = r2 ^ r1
            r1 = r1 ^ r0
            r1 = r1 & r2
            if (r1 >= 0) goto L11
            java.lang.Object r1 = r3.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            int r0 = r1.intValue()
        L11:
            return r0
    }
}
