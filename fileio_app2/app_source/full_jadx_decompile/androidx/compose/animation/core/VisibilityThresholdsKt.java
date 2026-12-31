package androidx.compose.animation.core;
/* compiled from: VisibilityThresholds.kt */
@kotlin.Metadata(d1 = {"\u0000l\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\"(\u0010\u0005\u001a\u0016\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0007\u0012\u0004\u0012\u00020\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\"\u0015\u0010\n\u001a\u00020\u000b*\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"\u0015\u0010\n\u001a\u00020\u0004*\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0010\"\u0015\u0010\n\u001a\u00020\u0011*\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0013\"\u0015\u0010\n\u001a\u00020\u0014*\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0016\"\u0015\u0010\n\u001a\u00020\u0017*\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0019\"\u0015\u0010\n\u001a\u00020\u001a*\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u001c\"\u0015\u0010\n\u001a\u00020\u001d*\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u001f\"\u0015\u0010\n\u001a\u00020 *\u00020!8F¢\u0006\u0006\u001a\u0004\b\r\u0010\"¨\u0006#"}, d2 = {"DpVisibilityThreshold", "", "PxVisibilityThreshold", "rectVisibilityThreshold", "Landroidx/compose/ui/geometry/Rect;", "visibilityThresholdMap", "", "Landroidx/compose/animation/core/TwoWayConverter;", "getVisibilityThresholdMap", "()Ljava/util/Map;", "VisibilityThreshold", "Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/ui/geometry/Offset$Companion;", "getVisibilityThreshold", "(Landroidx/compose/ui/geometry/Offset$Companion;)J", "Landroidx/compose/ui/geometry/Rect$Companion;", "(Landroidx/compose/ui/geometry/Rect$Companion;)Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/geometry/Size;", "Landroidx/compose/ui/geometry/Size$Companion;", "(Landroidx/compose/ui/geometry/Size$Companion;)J", "Landroidx/compose/ui/unit/Dp;", "Landroidx/compose/ui/unit/Dp$Companion;", "(Landroidx/compose/ui/unit/Dp$Companion;)F", "Landroidx/compose/ui/unit/DpOffset;", "Landroidx/compose/ui/unit/DpOffset$Companion;", "(Landroidx/compose/ui/unit/DpOffset$Companion;)J", "Landroidx/compose/ui/unit/IntOffset;", "Landroidx/compose/ui/unit/IntOffset$Companion;", "(Landroidx/compose/ui/unit/IntOffset$Companion;)J", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/ui/unit/IntSize$Companion;", "(Landroidx/compose/ui/unit/IntSize$Companion;)J", "", "Lkotlin/Int$Companion;", "(Lkotlin/jvm/internal/IntCompanionObject;)I", "animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class VisibilityThresholdsKt {
    private static final float DpVisibilityThreshold = 0.1f;
    private static final float PxVisibilityThreshold = 0.5f;
    private static final androidx.compose.ui.geometry.Rect rectVisibilityThreshold = null;
    private static final java.util.Map<androidx.compose.animation.core.TwoWayConverter<?, ?>, java.lang.Float> visibilityThresholdMap = null;

    static {
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            r1 = 1056964608(0x3f000000, float:0.5)
            java.lang.Float r2 = java.lang.Float.valueOf(r1)
            r0.<init>(r1, r1, r1, r1)
            androidx.compose.animation.core.VisibilityThresholdsKt.rectVisibilityThreshold = r0
            r0 = 9
            kotlin.Pair[] r0 = new kotlin.Pair[r0]
            kotlin.jvm.internal.IntCompanionObject r1 = kotlin.jvm.internal.IntCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r1 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            r3 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r3)
            r4 = 0
            r0[r4] = r1
            androidx.compose.ui.unit.IntSize$Companion r1 = androidx.compose.ui.unit.IntSize.Companion
            androidx.compose.animation.core.TwoWayConverter r1 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r3)
            r4 = 1
            r0[r4] = r1
            androidx.compose.ui.unit.IntOffset$Companion r1 = androidx.compose.ui.unit.IntOffset.Companion
            androidx.compose.animation.core.TwoWayConverter r1 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r3)
            r3 = 2
            r0[r3] = r1
            kotlin.jvm.internal.FloatCompanionObject r1 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r1 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            r3 = 1008981770(0x3c23d70a, float:0.01)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r3)
            r3 = 3
            r0[r3] = r1
            androidx.compose.ui.geometry.Rect$Companion r1 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.animation.core.TwoWayConverter r1 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r3 = 4
            r0[r3] = r1
            androidx.compose.ui.geometry.Size$Companion r1 = androidx.compose.ui.geometry.Size.Companion
            androidx.compose.animation.core.TwoWayConverter r1 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r3 = 5
            r0[r3] = r1
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            androidx.compose.animation.core.TwoWayConverter r1 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 6
            r0[r2] = r1
            androidx.compose.ui.unit.Dp$Companion r1 = androidx.compose.ui.unit.Dp.Companion
            androidx.compose.animation.core.TwoWayConverter r1 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            r2 = 1036831949(0x3dcccccd, float:0.1)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r3 = 7
            r0[r3] = r1
            androidx.compose.ui.unit.DpOffset$Companion r1 = androidx.compose.ui.unit.DpOffset.Companion
            androidx.compose.animation.core.TwoWayConverter r1 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 8
            r0[r2] = r1
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            androidx.compose.animation.core.VisibilityThresholdsKt.visibilityThresholdMap = r0
            return
    }

    public static final float getVisibilityThreshold(androidx.compose.ui.unit.Dp.Companion r0) {
            r0 = 1036831949(0x3dcccccd, float:0.1)
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            return r0
    }

    public static final int getVisibilityThreshold(kotlin.jvm.internal.IntCompanionObject r0) {
            r0 = 1
            return r0
    }

    public static final long getVisibilityThreshold(androidx.compose.ui.geometry.Offset.Companion r2) {
            r2 = 1056964608(0x3f000000, float:0.5)
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r2, r2)
            return r0
    }

    public static final long getVisibilityThreshold(androidx.compose.ui.geometry.Size.Companion r2) {
            r2 = 1056964608(0x3f000000, float:0.5)
            long r0 = androidx.compose.ui.geometry.SizeKt.Size(r2, r2)
            return r0
    }

    public static final long getVisibilityThreshold(androidx.compose.ui.unit.DpOffset.Companion r2) {
            androidx.compose.ui.unit.Dp$Companion r2 = androidx.compose.ui.unit.Dp.Companion
            float r2 = getVisibilityThreshold(r2)
            androidx.compose.ui.unit.Dp$Companion r0 = androidx.compose.ui.unit.Dp.Companion
            float r0 = getVisibilityThreshold(r0)
            long r0 = androidx.compose.ui.unit.DpKt.m6320DpOffsetYgX7TsA(r2, r0)
            return r0
    }

    public static final long getVisibilityThreshold(androidx.compose.ui.unit.IntOffset.Companion r2) {
            r2 = 1
            long r0 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r2, r2)
            return r0
    }

    public static final long getVisibilityThreshold(androidx.compose.ui.unit.IntSize.Companion r2) {
            r2 = 1
            long r0 = androidx.compose.ui.unit.IntSizeKt.IntSize(r2, r2)
            return r0
    }

    public static final androidx.compose.ui.geometry.Rect getVisibilityThreshold(androidx.compose.ui.geometry.Rect.Companion r0) {
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.animation.core.VisibilityThresholdsKt.rectVisibilityThreshold
            return r0
    }

    public static final java.util.Map<androidx.compose.animation.core.TwoWayConverter<?, ?>, java.lang.Float> getVisibilityThresholdMap() {
            java.util.Map<androidx.compose.animation.core.TwoWayConverter<?, ?>, java.lang.Float> r0 = androidx.compose.animation.core.VisibilityThresholdsKt.visibilityThresholdMap
            return r0
    }
}
