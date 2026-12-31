package androidx.compose.ui.unit;
/* compiled from: IntOffset.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0005\u001a*\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\nH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\r\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0001H\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\r\u001a\u00020\u000e*\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u000eH\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0011\u001a\u001f\u0010\u0013\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0001H\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0011\u001a\u001f\u0010\u0013\u001a\u00020\u000e*\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u000eH\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0011\u001a\u0016\u0010\u0016\u001a\u00020\u0001*\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u0019\u001a\u00020\u000e*\u00020\u0001H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0018\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, d2 = {"IntOffset", "Landroidx/compose/ui/unit/IntOffset;", "x", "", "y", "(II)J", "lerp", "start", "stop", "fraction", "", "lerp-81ZRxRo", "(JJF)J", "minus", "Landroidx/compose/ui/geometry/Offset;", "offset", "minus-Nv-tHpc", "(JJ)J", "minus-oCl6YwE", "plus", "plus-Nv-tHpc", "plus-oCl6YwE", "round", "round-k-4lQ0M", "(J)J", "toOffset", "toOffset--gyyYBs", "ui-unit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class IntOffsetKt {
    public static final long IntOffset(int r4, int r5) {
            long r0 = (long) r4
            r4 = 32
            long r0 = r0 << r4
            long r4 = (long) r5
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            long r4 = androidx.compose.ui.unit.IntOffset.m6421constructorimpl(r4)
            return r4
    }

    /* renamed from: lerp-81ZRxRo  reason: not valid java name */
    public static final long m6438lerp81ZRxRo(long r2, long r4, float r6) {
            int r0 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r2)
            int r1 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r4)
            int r0 = androidx.compose.ui.util.MathHelpersKt.lerp(r0, r1, r6)
            int r2 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r2)
            int r3 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r4)
            int r2 = androidx.compose.ui.util.MathHelpersKt.lerp(r2, r3, r6)
            long r3 = (long) r0
            r5 = 32
            long r3 = r3 << r5
            long r5 = (long) r2
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r0
            long r2 = r3 | r5
            long r2 = androidx.compose.ui.unit.IntOffset.m6421constructorimpl(r2)
            return r2
    }

    /* renamed from: minus-Nv-tHpc  reason: not valid java name */
    public static final long m6439minusNvtHpc(long r2, long r4) {
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
            int r1 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r4)
            float r1 = (float) r1
            float r0 = r0 - r1
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            int r3 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r4)
            float r3 = (float) r3
            float r2 = r2 - r3
            long r2 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r2)
            return r2
    }

    /* renamed from: minus-oCl6YwE  reason: not valid java name */
    public static final long m6440minusoCl6YwE(long r2, long r4) {
            int r0 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r2)
            float r0 = (float) r0
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            float r0 = r0 - r1
            int r2 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r2)
            float r2 = (float) r2
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            float r2 = r2 - r3
            long r2 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r2)
            return r2
    }

    /* renamed from: plus-Nv-tHpc  reason: not valid java name */
    public static final long m6441plusNvtHpc(long r2, long r4) {
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
            int r1 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r4)
            float r1 = (float) r1
            float r0 = r0 + r1
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            int r3 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r4)
            float r3 = (float) r3
            float r2 = r2 + r3
            long r2 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r2)
            return r2
    }

    /* renamed from: plus-oCl6YwE  reason: not valid java name */
    public static final long m6442plusoCl6YwE(long r2, long r4) {
            int r0 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r2)
            float r0 = (float) r0
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            float r0 = r0 + r1
            int r2 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r2)
            float r2 = (float) r2
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            float r2 = r2 + r3
            long r2 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r2)
            return r2
    }

    /* renamed from: round-k-4lQ0M  reason: not valid java name */
    public static final long m6443roundk4lQ0M(long r4) {
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            int r0 = java.lang.Math.round(r0)
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            int r4 = java.lang.Math.round(r4)
            long r0 = (long) r0
            r5 = 32
            long r0 = r0 << r5
            long r4 = (long) r4
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            long r4 = androidx.compose.ui.unit.IntOffset.m6421constructorimpl(r4)
            return r4
    }

    /* renamed from: toOffset--gyyYBs  reason: not valid java name */
    public static final long m6444toOffsetgyyYBs(long r1) {
            int r0 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r1)
            float r0 = (float) r0
            int r1 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r1)
            float r1 = (float) r1
            long r1 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r1)
            return r1
    }
}
