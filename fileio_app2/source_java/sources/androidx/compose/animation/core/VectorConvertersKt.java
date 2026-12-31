package androidx.compose.animation.core;
/* compiled from: VectorConverters.kt */
@kotlin.Metadata(d1 = {"\u0000\u0090\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aJ\u0010*\u001a\u000e\u0012\u0004\u0012\u0002H+\u0012\u0004\u0012\u0002H,0\u0001\"\u0004\b\u0000\u0010+\"\b\b\u0001\u0010,*\u00020-2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u0002H+\u0012\u0004\u0012\u0002H,0/2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u0002H,\u0012\u0004\u0012\u0002H+0/\u001a \u00101\u001a\u00020\b2\u0006\u00102\u001a\u00020\b2\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\bH\u0000\"\u001a\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"!\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\"!\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0001*\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001b\"!\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001d\"!\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0001*\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001f\"!\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020 8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010!\"!\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\"8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010#\"!\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u0001*\u00020$8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010%\"!\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u0001*\u00020&8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010'\"!\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\u0001*\u00020(8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010)¨\u00065"}, d2 = {"DpOffsetToVector", "Landroidx/compose/animation/core/TwoWayConverter;", "Landroidx/compose/ui/unit/DpOffset;", "Landroidx/compose/animation/core/AnimationVector2D;", "DpToVector", "Landroidx/compose/ui/unit/Dp;", "Landroidx/compose/animation/core/AnimationVector1D;", "FloatToVector", "", "IntOffsetToVector", "Landroidx/compose/ui/unit/IntOffset;", "IntSizeToVector", "Landroidx/compose/ui/unit/IntSize;", "IntToVector", "", "OffsetToVector", "Landroidx/compose/ui/geometry/Offset;", "RectToVector", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/animation/core/AnimationVector4D;", "SizeToVector", "Landroidx/compose/ui/geometry/Size;", "VectorConverter", "Landroidx/compose/ui/geometry/Offset$Companion;", "getVectorConverter", "(Landroidx/compose/ui/geometry/Offset$Companion;)Landroidx/compose/animation/core/TwoWayConverter;", "Landroidx/compose/ui/geometry/Rect$Companion;", "(Landroidx/compose/ui/geometry/Rect$Companion;)Landroidx/compose/animation/core/TwoWayConverter;", "Landroidx/compose/ui/geometry/Size$Companion;", "(Landroidx/compose/ui/geometry/Size$Companion;)Landroidx/compose/animation/core/TwoWayConverter;", "Landroidx/compose/ui/unit/Dp$Companion;", "(Landroidx/compose/ui/unit/Dp$Companion;)Landroidx/compose/animation/core/TwoWayConverter;", "Landroidx/compose/ui/unit/DpOffset$Companion;", "(Landroidx/compose/ui/unit/DpOffset$Companion;)Landroidx/compose/animation/core/TwoWayConverter;", "Landroidx/compose/ui/unit/IntOffset$Companion;", "(Landroidx/compose/ui/unit/IntOffset$Companion;)Landroidx/compose/animation/core/TwoWayConverter;", "Landroidx/compose/ui/unit/IntSize$Companion;", "(Landroidx/compose/ui/unit/IntSize$Companion;)Landroidx/compose/animation/core/TwoWayConverter;", "Lkotlin/Float$Companion;", "(Lkotlin/jvm/internal/FloatCompanionObject;)Landroidx/compose/animation/core/TwoWayConverter;", "Lkotlin/Int$Companion;", "(Lkotlin/jvm/internal/IntCompanionObject;)Landroidx/compose/animation/core/TwoWayConverter;", "TwoWayConverter", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "convertToVector", "Lkotlin/Function1;", "convertFromVector", "lerp", "start", "stop", "fraction", "animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class VectorConvertersKt {
    private static final androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.unit.DpOffset, androidx.compose.animation.core.AnimationVector2D> DpOffsetToVector = null;
    private static final androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.unit.Dp, androidx.compose.animation.core.AnimationVector1D> DpToVector = null;
    private static final androidx.compose.animation.core.TwoWayConverter<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> FloatToVector = null;
    private static final androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> IntOffsetToVector = null;
    private static final androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> IntSizeToVector = null;
    private static final androidx.compose.animation.core.TwoWayConverter<java.lang.Integer, androidx.compose.animation.core.AnimationVector1D> IntToVector = null;
    private static final androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.geometry.Offset, androidx.compose.animation.core.AnimationVector2D> OffsetToVector = null;
    private static final androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.geometry.Rect, androidx.compose.animation.core.AnimationVector4D> RectToVector = null;
    private static final androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.geometry.Size, androidx.compose.animation.core.AnimationVector2D> SizeToVector = null;

    static {
            androidx.compose.animation.core.VectorConvertersKt$FloatToVector$1 r0 = androidx.compose.animation.core.VectorConvertersKt$FloatToVector$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.animation.core.VectorConvertersKt$FloatToVector$2 r1 = androidx.compose.animation.core.VectorConvertersKt$FloatToVector$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.animation.core.TwoWayConverter r0 = TwoWayConverter(r0, r1)
            androidx.compose.animation.core.VectorConvertersKt.FloatToVector = r0
            androidx.compose.animation.core.VectorConvertersKt$IntToVector$1 r0 = androidx.compose.animation.core.VectorConvertersKt$IntToVector$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.animation.core.VectorConvertersKt$IntToVector$2 r1 = androidx.compose.animation.core.VectorConvertersKt$IntToVector$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.animation.core.TwoWayConverter r0 = TwoWayConverter(r0, r1)
            androidx.compose.animation.core.VectorConvertersKt.IntToVector = r0
            androidx.compose.animation.core.VectorConvertersKt$DpToVector$1 r0 = androidx.compose.animation.core.VectorConvertersKt$DpToVector$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.animation.core.VectorConvertersKt$DpToVector$2 r1 = androidx.compose.animation.core.VectorConvertersKt$DpToVector$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.animation.core.TwoWayConverter r0 = TwoWayConverter(r0, r1)
            androidx.compose.animation.core.VectorConvertersKt.DpToVector = r0
            androidx.compose.animation.core.VectorConvertersKt$DpOffsetToVector$1 r0 = androidx.compose.animation.core.VectorConvertersKt$DpOffsetToVector$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.animation.core.VectorConvertersKt$DpOffsetToVector$2 r1 = androidx.compose.animation.core.VectorConvertersKt$DpOffsetToVector$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.animation.core.TwoWayConverter r0 = TwoWayConverter(r0, r1)
            androidx.compose.animation.core.VectorConvertersKt.DpOffsetToVector = r0
            androidx.compose.animation.core.VectorConvertersKt$SizeToVector$1 r0 = androidx.compose.animation.core.VectorConvertersKt$SizeToVector$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.animation.core.VectorConvertersKt$SizeToVector$2 r1 = androidx.compose.animation.core.VectorConvertersKt$SizeToVector$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.animation.core.TwoWayConverter r0 = TwoWayConverter(r0, r1)
            androidx.compose.animation.core.VectorConvertersKt.SizeToVector = r0
            androidx.compose.animation.core.VectorConvertersKt$OffsetToVector$1 r0 = androidx.compose.animation.core.VectorConvertersKt$OffsetToVector$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.animation.core.VectorConvertersKt$OffsetToVector$2 r1 = androidx.compose.animation.core.VectorConvertersKt$OffsetToVector$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.animation.core.TwoWayConverter r0 = TwoWayConverter(r0, r1)
            androidx.compose.animation.core.VectorConvertersKt.OffsetToVector = r0
            androidx.compose.animation.core.VectorConvertersKt$IntOffsetToVector$1 r0 = androidx.compose.animation.core.VectorConvertersKt$IntOffsetToVector$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.animation.core.VectorConvertersKt$IntOffsetToVector$2 r1 = androidx.compose.animation.core.VectorConvertersKt$IntOffsetToVector$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.animation.core.TwoWayConverter r0 = TwoWayConverter(r0, r1)
            androidx.compose.animation.core.VectorConvertersKt.IntOffsetToVector = r0
            androidx.compose.animation.core.VectorConvertersKt$IntSizeToVector$1 r0 = androidx.compose.animation.core.VectorConvertersKt$IntSizeToVector$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.animation.core.VectorConvertersKt$IntSizeToVector$2 r1 = androidx.compose.animation.core.VectorConvertersKt$IntSizeToVector$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.animation.core.TwoWayConverter r0 = TwoWayConverter(r0, r1)
            androidx.compose.animation.core.VectorConvertersKt.IntSizeToVector = r0
            androidx.compose.animation.core.VectorConvertersKt$RectToVector$1 r0 = androidx.compose.animation.core.VectorConvertersKt$RectToVector$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.animation.core.VectorConvertersKt$RectToVector$2 r1 = androidx.compose.animation.core.VectorConvertersKt$RectToVector$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.animation.core.TwoWayConverter r0 = TwoWayConverter(r0, r1)
            androidx.compose.animation.core.VectorConvertersKt.RectToVector = r0
            return
    }

    public static final <T, V extends androidx.compose.animation.core.AnimationVector> androidx.compose.animation.core.TwoWayConverter<T, V> TwoWayConverter(kotlin.jvm.functions.Function1<? super T, ? extends V> r1, kotlin.jvm.functions.Function1<? super V, ? extends T> r2) {
            androidx.compose.animation.core.TwoWayConverterImpl r0 = new androidx.compose.animation.core.TwoWayConverterImpl
            r0.<init>(r1, r2)
            androidx.compose.animation.core.TwoWayConverter r0 = (androidx.compose.animation.core.TwoWayConverter) r0
            return r0
    }

    public static final androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.geometry.Offset, androidx.compose.animation.core.AnimationVector2D> getVectorConverter(androidx.compose.ui.geometry.Offset.Companion r0) {
            androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.geometry.Offset, androidx.compose.animation.core.AnimationVector2D> r0 = androidx.compose.animation.core.VectorConvertersKt.OffsetToVector
            return r0
    }

    public static final androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.geometry.Rect, androidx.compose.animation.core.AnimationVector4D> getVectorConverter(androidx.compose.ui.geometry.Rect.Companion r0) {
            androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.geometry.Rect, androidx.compose.animation.core.AnimationVector4D> r0 = androidx.compose.animation.core.VectorConvertersKt.RectToVector
            return r0
    }

    public static final androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.geometry.Size, androidx.compose.animation.core.AnimationVector2D> getVectorConverter(androidx.compose.ui.geometry.Size.Companion r0) {
            androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.geometry.Size, androidx.compose.animation.core.AnimationVector2D> r0 = androidx.compose.animation.core.VectorConvertersKt.SizeToVector
            return r0
    }

    public static final androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.unit.Dp, androidx.compose.animation.core.AnimationVector1D> getVectorConverter(androidx.compose.ui.unit.Dp.Companion r0) {
            androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.unit.Dp, androidx.compose.animation.core.AnimationVector1D> r0 = androidx.compose.animation.core.VectorConvertersKt.DpToVector
            return r0
    }

    public static final androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.unit.DpOffset, androidx.compose.animation.core.AnimationVector2D> getVectorConverter(androidx.compose.ui.unit.DpOffset.Companion r0) {
            androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.unit.DpOffset, androidx.compose.animation.core.AnimationVector2D> r0 = androidx.compose.animation.core.VectorConvertersKt.DpOffsetToVector
            return r0
    }

    public static final androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> getVectorConverter(androidx.compose.ui.unit.IntOffset.Companion r0) {
            androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r0 = androidx.compose.animation.core.VectorConvertersKt.IntOffsetToVector
            return r0
    }

    public static final androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> getVectorConverter(androidx.compose.ui.unit.IntSize.Companion r0) {
            androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r0 = androidx.compose.animation.core.VectorConvertersKt.IntSizeToVector
            return r0
    }

    public static final androidx.compose.animation.core.TwoWayConverter<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> getVectorConverter(kotlin.jvm.internal.FloatCompanionObject r0) {
            androidx.compose.animation.core.TwoWayConverter<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = androidx.compose.animation.core.VectorConvertersKt.FloatToVector
            return r0
    }

    public static final androidx.compose.animation.core.TwoWayConverter<java.lang.Integer, androidx.compose.animation.core.AnimationVector1D> getVectorConverter(kotlin.jvm.internal.IntCompanionObject r0) {
            androidx.compose.animation.core.TwoWayConverter<java.lang.Integer, androidx.compose.animation.core.AnimationVector1D> r0 = androidx.compose.animation.core.VectorConvertersKt.IntToVector
            return r0
    }

    public static final float lerp(float r1, float r2, float r3) {
            r0 = 1
            float r0 = (float) r0
            float r0 = r0 - r3
            float r1 = r1 * r0
            float r2 = r2 * r3
            float r1 = r1 + r2
            return r1
    }
}
