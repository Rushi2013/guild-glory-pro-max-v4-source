package androidx.compose.foundation.layout;
/* compiled from: FlowLayout.kt */
@kotlin.Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002BM\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0002\u0010\u0013J\t\u0010(\u001a\u00020\u0004HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\u0016\u0010+\u001a\u00020\nHÂ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b,\u0010-J\t\u0010.\u001a\u00020\fHÆ\u0003J\u0016\u0010/\u001a\u00020\nHÂ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b0\u0010-J\t\u00101\u001a\u00020\u000fHÂ\u0003J\t\u00102\u001a\u00020\u000fHÂ\u0003J\t\u00103\u001a\u00020\u0012HÂ\u0003Jm\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001ø\u0001\u0000¢\u0006\u0004\b5\u00106J\u0013\u00107\u001a\u00020\u00042\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020\u000fHÖ\u0001JD\u0010;\u001a\u00020\u000f2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001c0=2\u0006\u0010>\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u000f2\u0006\u0010?\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J$\u0010@\u001a\u00020\u000f2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001c0=2\u0006\u0010A\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u000fJD\u0010C\u001a\u00020\u000f2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001c0=2\u0006\u0010D\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u000f2\u0006\u0010?\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J\t\u0010E\u001a\u00020FHÖ\u0001J(\u0010G\u001a\u00020\u000f*\u00020H2\u0012\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0=0=2\u0006\u0010I\u001a\u00020\u000fH\u0016J(\u0010J\u001a\u00020\u000f*\u00020H2\u0012\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0=0=2\u0006\u0010A\u001a\u00020\u000fH\u0016J2\u0010K\u001a\u00020L*\u00020M2\u0012\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0=0=2\u0006\u0010O\u001a\u00020PH\u0016ø\u0001\u0000¢\u0006\u0004\bQ\u0010RJ(\u0010S\u001a\u00020\u000f*\u00020H2\u0012\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0=0=2\u0006\u0010I\u001a\u00020\u000fH\u0016J(\u0010T\u001a\u00020\u000f*\u00020H2\u0012\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0=0=2\u0006\u0010A\u001a\u00020\u000fH\u0016R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\r\u001a\u00020\nX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0019R\u0016\u0010\t\u001a\u00020\nX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0016R.\u0010\u001a\u001a\u001f\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u001b¢\u0006\u0002\b\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010 \u001a\u001f\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u001b¢\u0006\u0002\b\u001d¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR.\u0010\"\u001a\u001f\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u001b¢\u0006\u0002\b\u001d¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR.\u0010$\u001a\u001f\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u001b¢\u0006\u0002\b\u001d¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006U"}, d2 = {"Landroidx/compose/foundation/layout/FlowMeasurePolicy;", "Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;", "isHorizontal", "", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "mainAxisSpacing", "Landroidx/compose/ui/unit/Dp;", "crossAxisAlignment", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "crossAxisArrangementSpacing", "maxItemsInMainAxis", "", "maxLines", "overflow", "Landroidx/compose/foundation/layout/FlowLayoutOverflowState;", "(ZLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;FLandroidx/compose/foundation/layout/CrossAxisAlignment;FIILandroidx/compose/foundation/layout/FlowLayoutOverflowState;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getCrossAxisAlignment", "()Landroidx/compose/foundation/layout/CrossAxisAlignment;", "F", "getHorizontalArrangement", "()Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "()Z", "maxCrossAxisIntrinsicItemSize", "Lkotlin/Function3;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "Lkotlin/ExtensionFunctionType;", "getMaxCrossAxisIntrinsicItemSize", "()Lkotlin/jvm/functions/Function3;", "maxMainAxisIntrinsicItemSize", "getMaxMainAxisIntrinsicItemSize", "minCrossAxisIntrinsicItemSize", "getMinCrossAxisIntrinsicItemSize", "minMainAxisIntrinsicItemSize", "getMinMainAxisIntrinsicItemSize", "getVerticalArrangement", "()Landroidx/compose/foundation/layout/Arrangement$Vertical;", "component1", "component2", "component3", "component4", "component4-D9Ej5fM", "()F", "component5", "component6", "component6-D9Ej5fM", "component7", "component8", "component9", "copy", "copy-QuyCDyQ", "(ZLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;FLandroidx/compose/foundation/layout/CrossAxisAlignment;FIILandroidx/compose/foundation/layout/FlowLayoutOverflowState;)Landroidx/compose/foundation/layout/FlowMeasurePolicy;", "equals", "other", "", "hashCode", "intrinsicCrossAxisSize", "measurables", "", "mainAxisAvailable", "crossAxisSpacing", "maxIntrinsicMainAxisSize", "height", "arrangementSpacing", "minIntrinsicMainAxisSize", "crossAxisAvailable", "toString", "", "maxIntrinsicHeight", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "width", "maxIntrinsicWidth", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class FlowMeasurePolicy implements androidx.compose.ui.layout.MultiContentMeasurePolicy, androidx.compose.foundation.layout.FlowLineMeasurePolicy {
    private final androidx.compose.foundation.layout.CrossAxisAlignment crossAxisAlignment;
    private final float crossAxisArrangementSpacing;
    private final androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement;
    private final boolean isHorizontal;
    private final float mainAxisSpacing;
    private final kotlin.jvm.functions.Function3<androidx.compose.ui.layout.IntrinsicMeasurable, java.lang.Integer, java.lang.Integer, java.lang.Integer> maxCrossAxisIntrinsicItemSize;
    private final int maxItemsInMainAxis;
    private final int maxLines;
    private final kotlin.jvm.functions.Function3<androidx.compose.ui.layout.IntrinsicMeasurable, java.lang.Integer, java.lang.Integer, java.lang.Integer> maxMainAxisIntrinsicItemSize;
    private final kotlin.jvm.functions.Function3<androidx.compose.ui.layout.IntrinsicMeasurable, java.lang.Integer, java.lang.Integer, java.lang.Integer> minCrossAxisIntrinsicItemSize;
    private final kotlin.jvm.functions.Function3<androidx.compose.ui.layout.IntrinsicMeasurable, java.lang.Integer, java.lang.Integer, java.lang.Integer> minMainAxisIntrinsicItemSize;
    private final androidx.compose.foundation.layout.FlowLayoutOverflowState overflow;
    private final androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement;

    private FlowMeasurePolicy(boolean r1, androidx.compose.foundation.layout.Arrangement.Horizontal r2, androidx.compose.foundation.layout.Arrangement.Vertical r3, float r4, androidx.compose.foundation.layout.CrossAxisAlignment r5, float r6, int r7, int r8, androidx.compose.foundation.layout.FlowLayoutOverflowState r9) {
            r0 = this;
            r0.<init>()
            r0.isHorizontal = r1
            r0.horizontalArrangement = r2
            r0.verticalArrangement = r3
            r0.mainAxisSpacing = r4
            r0.crossAxisAlignment = r5
            r0.crossAxisArrangementSpacing = r6
            r0.maxItemsInMainAxis = r7
            r0.maxLines = r8
            r0.overflow = r9
            boolean r1 = r0.isHorizontal()
            if (r1 == 0) goto L20
            androidx.compose.foundation.layout.FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$1 r1 = androidx.compose.foundation.layout.FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$1.INSTANCE
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            goto L24
        L20:
            androidx.compose.foundation.layout.FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$2 r1 = androidx.compose.foundation.layout.FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$2.INSTANCE
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
        L24:
            r0.maxMainAxisIntrinsicItemSize = r1
            boolean r1 = r0.isHorizontal()
            if (r1 == 0) goto L31
            androidx.compose.foundation.layout.FlowMeasurePolicy$maxCrossAxisIntrinsicItemSize$1 r1 = androidx.compose.foundation.layout.FlowMeasurePolicy$maxCrossAxisIntrinsicItemSize$1.INSTANCE
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            goto L35
        L31:
            androidx.compose.foundation.layout.FlowMeasurePolicy$maxCrossAxisIntrinsicItemSize$2 r1 = androidx.compose.foundation.layout.FlowMeasurePolicy$maxCrossAxisIntrinsicItemSize$2.INSTANCE
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
        L35:
            r0.maxCrossAxisIntrinsicItemSize = r1
            boolean r1 = r0.isHorizontal()
            if (r1 == 0) goto L42
            androidx.compose.foundation.layout.FlowMeasurePolicy$minCrossAxisIntrinsicItemSize$1 r1 = androidx.compose.foundation.layout.FlowMeasurePolicy$minCrossAxisIntrinsicItemSize$1.INSTANCE
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            goto L46
        L42:
            androidx.compose.foundation.layout.FlowMeasurePolicy$minCrossAxisIntrinsicItemSize$2 r1 = androidx.compose.foundation.layout.FlowMeasurePolicy$minCrossAxisIntrinsicItemSize$2.INSTANCE
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
        L46:
            r0.minCrossAxisIntrinsicItemSize = r1
            boolean r1 = r0.isHorizontal()
            if (r1 == 0) goto L53
            androidx.compose.foundation.layout.FlowMeasurePolicy$minMainAxisIntrinsicItemSize$1 r1 = androidx.compose.foundation.layout.FlowMeasurePolicy$minMainAxisIntrinsicItemSize$1.INSTANCE
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            goto L57
        L53:
            androidx.compose.foundation.layout.FlowMeasurePolicy$minMainAxisIntrinsicItemSize$2 r1 = androidx.compose.foundation.layout.FlowMeasurePolicy$minMainAxisIntrinsicItemSize$2.INSTANCE
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
        L57:
            r0.minMainAxisIntrinsicItemSize = r1
            return
    }

    public /* synthetic */ FlowMeasurePolicy(boolean r1, androidx.compose.foundation.layout.Arrangement.Horizontal r2, androidx.compose.foundation.layout.Arrangement.Vertical r3, float r4, androidx.compose.foundation.layout.CrossAxisAlignment r5, float r6, int r7, int r8, androidx.compose.foundation.layout.FlowLayoutOverflowState r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    /* renamed from: component4-D9Ej5fM  reason: not valid java name */
    private final float m625component4D9Ej5fM() {
            r1 = this;
            float r0 = r1.mainAxisSpacing
            return r0
    }

    /* renamed from: component6-D9Ej5fM  reason: not valid java name */
    private final float m626component6D9Ej5fM() {
            r1 = this;
            float r0 = r1.crossAxisArrangementSpacing
            return r0
    }

    private final int component7() {
            r1 = this;
            int r0 = r1.maxItemsInMainAxis
            return r0
    }

    private final int component8() {
            r1 = this;
            int r0 = r1.maxLines
            return r0
    }

    private final androidx.compose.foundation.layout.FlowLayoutOverflowState component9() {
            r1 = this;
            androidx.compose.foundation.layout.FlowLayoutOverflowState r0 = r1.overflow
            return r0
    }

    /* renamed from: copy-QuyCDyQ$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.layout.FlowMeasurePolicy m627copyQuyCDyQ$default(androidx.compose.foundation.layout.FlowMeasurePolicy r10, boolean r11, androidx.compose.foundation.layout.Arrangement.Horizontal r12, androidx.compose.foundation.layout.Arrangement.Vertical r13, float r14, androidx.compose.foundation.layout.CrossAxisAlignment r15, float r16, int r17, int r18, androidx.compose.foundation.layout.FlowLayoutOverflowState r19, int r20, java.lang.Object r21) {
            r0 = r10
            r1 = r20
            r2 = r1 & 1
            if (r2 == 0) goto La
            boolean r2 = r0.isHorizontal
            goto Lb
        La:
            r2 = r11
        Lb:
            r3 = r1 & 2
            if (r3 == 0) goto L12
            androidx.compose.foundation.layout.Arrangement$Horizontal r3 = r0.horizontalArrangement
            goto L13
        L12:
            r3 = r12
        L13:
            r4 = r1 & 4
            if (r4 == 0) goto L1a
            androidx.compose.foundation.layout.Arrangement$Vertical r4 = r0.verticalArrangement
            goto L1b
        L1a:
            r4 = r13
        L1b:
            r5 = r1 & 8
            if (r5 == 0) goto L22
            float r5 = r0.mainAxisSpacing
            goto L23
        L22:
            r5 = r14
        L23:
            r6 = r1 & 16
            if (r6 == 0) goto L2a
            androidx.compose.foundation.layout.CrossAxisAlignment r6 = r0.crossAxisAlignment
            goto L2b
        L2a:
            r6 = r15
        L2b:
            r7 = r1 & 32
            if (r7 == 0) goto L32
            float r7 = r0.crossAxisArrangementSpacing
            goto L34
        L32:
            r7 = r16
        L34:
            r8 = r1 & 64
            if (r8 == 0) goto L3b
            int r8 = r0.maxItemsInMainAxis
            goto L3d
        L3b:
            r8 = r17
        L3d:
            r9 = r1 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L44
            int r9 = r0.maxLines
            goto L46
        L44:
            r9 = r18
        L46:
            r1 = r1 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L4d
            androidx.compose.foundation.layout.FlowLayoutOverflowState r1 = r0.overflow
            goto L4f
        L4d:
            r1 = r19
        L4f:
            r11 = r2
            r12 = r3
            r13 = r4
            r14 = r5
            r15 = r6
            r16 = r7
            r17 = r8
            r18 = r9
            r19 = r1
            androidx.compose.foundation.layout.FlowMeasurePolicy r0 = r10.m628copyQuyCDyQ(r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r0
    }

    public final boolean component1() {
            r1 = this;
            boolean r0 = r1.isHorizontal
            return r0
    }

    public final androidx.compose.foundation.layout.Arrangement.Horizontal component2() {
            r1 = this;
            androidx.compose.foundation.layout.Arrangement$Horizontal r0 = r1.horizontalArrangement
            return r0
    }

    public final androidx.compose.foundation.layout.Arrangement.Vertical component3() {
            r1 = this;
            androidx.compose.foundation.layout.Arrangement$Vertical r0 = r1.verticalArrangement
            return r0
    }

    public final androidx.compose.foundation.layout.CrossAxisAlignment component5() {
            r1 = this;
            androidx.compose.foundation.layout.CrossAxisAlignment r0 = r1.crossAxisAlignment
            return r0
    }

    /* renamed from: copy-QuyCDyQ  reason: not valid java name */
    public final androidx.compose.foundation.layout.FlowMeasurePolicy m628copyQuyCDyQ(boolean r13, androidx.compose.foundation.layout.Arrangement.Horizontal r14, androidx.compose.foundation.layout.Arrangement.Vertical r15, float r16, androidx.compose.foundation.layout.CrossAxisAlignment r17, float r18, int r19, int r20, androidx.compose.foundation.layout.FlowLayoutOverflowState r21) {
            r12 = this;
            androidx.compose.foundation.layout.FlowMeasurePolicy r11 = new androidx.compose.foundation.layout.FlowMeasurePolicy
            r10 = 0
            r0 = r11
            r1 = r13
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            r7 = r19
            r8 = r20
            r9 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r11
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.layout.FlowMeasurePolicy
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.layout.FlowMeasurePolicy r5 = (androidx.compose.foundation.layout.FlowMeasurePolicy) r5
            boolean r1 = r4.isHorizontal
            boolean r3 = r5.isHorizontal
            if (r1 == r3) goto L13
            return r2
        L13:
            androidx.compose.foundation.layout.Arrangement$Horizontal r1 = r4.horizontalArrangement
            androidx.compose.foundation.layout.Arrangement$Horizontal r3 = r5.horizontalArrangement
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            androidx.compose.foundation.layout.Arrangement$Vertical r1 = r4.verticalArrangement
            androidx.compose.foundation.layout.Arrangement$Vertical r3 = r5.verticalArrangement
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            float r1 = r4.mainAxisSpacing
            float r3 = r5.mainAxisSpacing
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r3)
            if (r1 != 0) goto L34
            return r2
        L34:
            androidx.compose.foundation.layout.CrossAxisAlignment r1 = r4.crossAxisAlignment
            androidx.compose.foundation.layout.CrossAxisAlignment r3 = r5.crossAxisAlignment
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L3f
            return r2
        L3f:
            float r1 = r4.crossAxisArrangementSpacing
            float r3 = r5.crossAxisArrangementSpacing
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r3)
            if (r1 != 0) goto L4a
            return r2
        L4a:
            int r1 = r4.maxItemsInMainAxis
            int r3 = r5.maxItemsInMainAxis
            if (r1 == r3) goto L51
            return r2
        L51:
            int r1 = r4.maxLines
            int r3 = r5.maxLines
            if (r1 == r3) goto L58
            return r2
        L58:
            androidx.compose.foundation.layout.FlowLayoutOverflowState r1 = r4.overflow
            androidx.compose.foundation.layout.FlowLayoutOverflowState r5 = r5.overflow
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L63
            return r2
        L63:
            return r0
    }

    @Override // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public androidx.compose.foundation.layout.CrossAxisAlignment getCrossAxisAlignment() {
            r1 = this;
            androidx.compose.foundation.layout.CrossAxisAlignment r0 = r1.crossAxisAlignment
            return r0
    }

    @Override // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public androidx.compose.foundation.layout.Arrangement.Horizontal getHorizontalArrangement() {
            r1 = this;
            androidx.compose.foundation.layout.Arrangement$Horizontal r0 = r1.horizontalArrangement
            return r0
    }

    public final kotlin.jvm.functions.Function3<androidx.compose.ui.layout.IntrinsicMeasurable, java.lang.Integer, java.lang.Integer, java.lang.Integer> getMaxCrossAxisIntrinsicItemSize() {
            r1 = this;
            kotlin.jvm.functions.Function3<androidx.compose.ui.layout.IntrinsicMeasurable, java.lang.Integer, java.lang.Integer, java.lang.Integer> r0 = r1.maxCrossAxisIntrinsicItemSize
            return r0
    }

    public final kotlin.jvm.functions.Function3<androidx.compose.ui.layout.IntrinsicMeasurable, java.lang.Integer, java.lang.Integer, java.lang.Integer> getMaxMainAxisIntrinsicItemSize() {
            r1 = this;
            kotlin.jvm.functions.Function3<androidx.compose.ui.layout.IntrinsicMeasurable, java.lang.Integer, java.lang.Integer, java.lang.Integer> r0 = r1.maxMainAxisIntrinsicItemSize
            return r0
    }

    public final kotlin.jvm.functions.Function3<androidx.compose.ui.layout.IntrinsicMeasurable, java.lang.Integer, java.lang.Integer, java.lang.Integer> getMinCrossAxisIntrinsicItemSize() {
            r1 = this;
            kotlin.jvm.functions.Function3<androidx.compose.ui.layout.IntrinsicMeasurable, java.lang.Integer, java.lang.Integer, java.lang.Integer> r0 = r1.minCrossAxisIntrinsicItemSize
            return r0
    }

    public final kotlin.jvm.functions.Function3<androidx.compose.ui.layout.IntrinsicMeasurable, java.lang.Integer, java.lang.Integer, java.lang.Integer> getMinMainAxisIntrinsicItemSize() {
            r1 = this;
            kotlin.jvm.functions.Function3<androidx.compose.ui.layout.IntrinsicMeasurable, java.lang.Integer, java.lang.Integer, java.lang.Integer> r0 = r1.minMainAxisIntrinsicItemSize
            return r0
    }

    @Override // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public androidx.compose.foundation.layout.Arrangement.Vertical getVerticalArrangement() {
            r1 = this;
            androidx.compose.foundation.layout.Arrangement$Vertical r0 = r1.verticalArrangement
            return r0
    }

    public int hashCode() {
            r2 = this;
            boolean r0 = r2.isHorizontal
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            androidx.compose.foundation.layout.Arrangement$Horizontal r1 = r2.horizontalArrangement
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.layout.Arrangement$Vertical r1 = r2.verticalArrangement
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.mainAxisSpacing
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.layout.CrossAxisAlignment r1 = r2.crossAxisAlignment
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.crossAxisArrangementSpacing
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.maxItemsInMainAxis
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.maxLines
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.layout.FlowLayoutOverflowState r1 = r2.overflow
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public final int intrinsicCrossAxisSize(java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r11, int r12, int r13, int r14, int r15, int r16, androidx.compose.foundation.layout.FlowLayoutOverflowState r17) {
            r10 = this;
            r0 = r10
            kotlin.jvm.functions.Function3<androidx.compose.ui.layout.IntrinsicMeasurable, java.lang.Integer, java.lang.Integer, java.lang.Integer> r2 = r0.minMainAxisIntrinsicItemSize
            kotlin.jvm.functions.Function3<androidx.compose.ui.layout.IntrinsicMeasurable, java.lang.Integer, java.lang.Integer, java.lang.Integer> r3 = r0.minCrossAxisIntrinsicItemSize
            r1 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r8 = r16
            r9 = r17
            long r1 = androidx.compose.foundation.layout.FlowLayoutKt.access$intrinsicCrossAxisSize(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            int r1 = androidx.collection.IntIntPair.m28getFirstimpl(r1)
            return r1
    }

    @Override // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public boolean isHorizontal() {
            r1 = this;
            boolean r0 = r1.isHorizontal
            return r0
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r11, java.util.List<? extends java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable>> r12, int r13) {
            r10 = this;
            androidx.compose.foundation.layout.FlowLayoutOverflowState r0 = r10.overflow
            r1 = 1
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r12, r1)
            java.util.List r1 = (java.util.List) r1
            r2 = 0
            if (r1 == 0) goto L13
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r1)
            androidx.compose.ui.layout.IntrinsicMeasurable r1 = (androidx.compose.ui.layout.IntrinsicMeasurable) r1
            goto L14
        L13:
            r1 = r2
        L14:
            r3 = 2
            java.lang.Object r3 = kotlin.collections.CollectionsKt.getOrNull(r12, r3)
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto L23
            java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r3)
            androidx.compose.ui.layout.IntrinsicMeasurable r2 = (androidx.compose.ui.layout.IntrinsicMeasurable) r2
        L23:
            boolean r3 = r10.isHorizontal()
            r8 = 13
            r9 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r5 = r13
            long r4 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r4, r5, r6, r7, r8, r9)
            r0.m611setOverflowMeasurableshBUhpc$foundation_layout_release(r1, r2, r3, r4)
            boolean r0 = r10.isHorizontal()
            if (r0 == 0) goto L61
            java.lang.Object r12 = kotlin.collections.CollectionsKt.firstOrNull(r12)
            java.util.List r12 = (java.util.List) r12
            if (r12 != 0) goto L47
            java.util.List r12 = kotlin.collections.CollectionsKt.emptyList()
        L47:
            r1 = r12
            float r12 = r10.mainAxisSpacing
            int r3 = r11.mo367roundToPx0680j_4(r12)
            float r12 = r10.crossAxisArrangementSpacing
            int r4 = r11.mo367roundToPx0680j_4(r12)
            int r6 = r10.maxLines
            int r5 = r10.maxItemsInMainAxis
            androidx.compose.foundation.layout.FlowLayoutOverflowState r7 = r10.overflow
            r0 = r10
            r2 = r13
            int r11 = r0.intrinsicCrossAxisSize(r1, r2, r3, r4, r5, r6, r7)
            goto L77
        L61:
            java.lang.Object r12 = kotlin.collections.CollectionsKt.firstOrNull(r12)
            java.util.List r12 = (java.util.List) r12
            if (r12 != 0) goto L6d
            java.util.List r12 = kotlin.collections.CollectionsKt.emptyList()
        L6d:
            float r0 = r10.mainAxisSpacing
            int r11 = r11.mo367roundToPx0680j_4(r0)
            int r11 = r10.maxIntrinsicMainAxisSize(r12, r13, r11)
        L77:
            return r11
    }

    public final int maxIntrinsicMainAxisSize(java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r3, int r4, int r5) {
            r2 = this;
            kotlin.jvm.functions.Function3<androidx.compose.ui.layout.IntrinsicMeasurable, java.lang.Integer, java.lang.Integer, java.lang.Integer> r0 = r2.maxMainAxisIntrinsicItemSize
            int r1 = r2.maxItemsInMainAxis
            int r3 = androidx.compose.foundation.layout.FlowLayoutKt.access$maxIntrinsicMainAxisSize(r3, r0, r4, r5, r1)
            return r3
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r11, java.util.List<? extends java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable>> r12, int r13) {
            r10 = this;
            androidx.compose.foundation.layout.FlowLayoutOverflowState r0 = r10.overflow
            r1 = 1
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r12, r1)
            java.util.List r1 = (java.util.List) r1
            r2 = 0
            if (r1 == 0) goto L13
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r1)
            androidx.compose.ui.layout.IntrinsicMeasurable r1 = (androidx.compose.ui.layout.IntrinsicMeasurable) r1
            goto L14
        L13:
            r1 = r2
        L14:
            r3 = 2
            java.lang.Object r3 = kotlin.collections.CollectionsKt.getOrNull(r12, r3)
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto L23
            java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r3)
            androidx.compose.ui.layout.IntrinsicMeasurable r2 = (androidx.compose.ui.layout.IntrinsicMeasurable) r2
        L23:
            boolean r3 = r10.isHorizontal()
            r8 = 7
            r9 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = r13
            long r4 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r4, r5, r6, r7, r8, r9)
            r0.m611setOverflowMeasurableshBUhpc$foundation_layout_release(r1, r2, r3, r4)
            boolean r0 = r10.isHorizontal()
            if (r0 == 0) goto L51
            java.lang.Object r12 = kotlin.collections.CollectionsKt.firstOrNull(r12)
            java.util.List r12 = (java.util.List) r12
            if (r12 != 0) goto L46
            java.util.List r12 = kotlin.collections.CollectionsKt.emptyList()
        L46:
            float r0 = r10.mainAxisSpacing
            int r11 = r11.mo367roundToPx0680j_4(r0)
            int r11 = r10.maxIntrinsicMainAxisSize(r12, r13, r11)
            goto L76
        L51:
            java.lang.Object r12 = kotlin.collections.CollectionsKt.firstOrNull(r12)
            java.util.List r12 = (java.util.List) r12
            if (r12 != 0) goto L5d
            java.util.List r12 = kotlin.collections.CollectionsKt.emptyList()
        L5d:
            r1 = r12
            float r12 = r10.mainAxisSpacing
            int r3 = r11.mo367roundToPx0680j_4(r12)
            float r12 = r10.crossAxisArrangementSpacing
            int r4 = r11.mo367roundToPx0680j_4(r12)
            int r6 = r10.maxLines
            int r5 = r10.maxItemsInMainAxis
            androidx.compose.foundation.layout.FlowLayoutOverflowState r7 = r10.overflow
            r0 = r10
            r2 = r13
            int r11 = r0.intrinsicCrossAxisSize(r1, r2, r3, r4, r5, r6, r7)
        L76:
            return r11
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    /* renamed from: measure-3p2s80s  reason: not valid java name */
    public androidx.compose.ui.layout.MeasureResult mo629measure3p2s80s(androidx.compose.ui.layout.MeasureScope r20, java.util.List<? extends java.util.List<? extends androidx.compose.ui.layout.Measurable>> r21, long r22) {
            r19 = this;
            r0 = r19
            r1 = r21
            int r2 = r0.maxLines
            if (r2 == 0) goto La6
            int r2 = r0.maxItemsInMainAxis
            if (r2 == 0) goto La6
            boolean r2 = r21.isEmpty()
            if (r2 != 0) goto La6
            int r2 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r22)
            if (r2 != 0) goto L24
            androidx.compose.foundation.layout.FlowLayoutOverflowState r2 = r0.overflow
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r2 = r2.getType$foundation_layout_release()
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r3 = androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.Visible
            if (r2 == r3) goto L24
            goto La6
        L24:
            java.lang.Object r2 = kotlin.collections.CollectionsKt.first(r21)
            java.util.List r2 = (java.util.List) r2
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L41
            androidx.compose.foundation.layout.FlowMeasurePolicy$measure$2 r1 = androidx.compose.foundation.layout.FlowMeasurePolicy$measure$2.INSTANCE
            r6 = r1
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r7 = 4
            r8 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r2 = r20
            androidx.compose.ui.layout.MeasureResult r1 = androidx.compose.ui.layout.MeasureScope.layout$default(r2, r3, r4, r5, r6, r7, r8)
            return r1
        L41:
            r3 = 1
            java.lang.Object r3 = kotlin.collections.CollectionsKt.getOrNull(r1, r3)
            java.util.List r3 = (java.util.List) r3
            r4 = 0
            if (r3 == 0) goto L53
            java.lang.Object r3 = kotlin.collections.CollectionsKt.firstOrNull(r3)
            androidx.compose.ui.layout.Measurable r3 = (androidx.compose.ui.layout.Measurable) r3
            r7 = r3
            goto L54
        L53:
            r7 = r4
        L54:
            r3 = 2
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r1, r3)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L64
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r1)
            r4 = r1
            androidx.compose.ui.layout.Measurable r4 = (androidx.compose.ui.layout.Measurable) r4
        L64:
            r8 = r4
            androidx.compose.foundation.layout.FlowLayoutOverflowState r1 = r0.overflow
            int r3 = r2.size()
            r1.setItemCount$foundation_layout_release(r3)
            androidx.compose.foundation.layout.FlowLayoutOverflowState r5 = r0.overflow
            r1 = r0
            androidx.compose.foundation.layout.FlowLineMeasurePolicy r1 = (androidx.compose.foundation.layout.FlowLineMeasurePolicy) r1
            r6 = r1
            r9 = r22
            r5.m610setOverflowMeasurableshBUhpc$foundation_layout_release(r6, r7, r8, r9)
            java.util.Iterator r11 = r2.iterator()
            float r12 = r0.mainAxisSpacing
            float r13 = r0.crossAxisArrangementSpacing
            boolean r2 = r19.isHorizontal()
            if (r2 == 0) goto L8a
            androidx.compose.foundation.layout.LayoutOrientation r2 = androidx.compose.foundation.layout.LayoutOrientation.Horizontal
            goto L8c
        L8a:
            androidx.compose.foundation.layout.LayoutOrientation r2 = androidx.compose.foundation.layout.LayoutOrientation.Vertical
        L8c:
            r3 = r22
            long r14 = androidx.compose.foundation.layout.OrientationIndependentConstraints.m650constructorimpl(r3, r2)
            int r2 = r0.maxItemsInMainAxis
            int r3 = r0.maxLines
            androidx.compose.foundation.layout.FlowLayoutOverflowState r4 = r0.overflow
            r9 = r20
            r10 = r1
            r16 = r2
            r17 = r3
            r18 = r4
            androidx.compose.ui.layout.MeasureResult r1 = androidx.compose.foundation.layout.FlowLayoutKt.m606breakDownItemsdi9J0FM(r9, r10, r11, r12, r13, r14, r16, r17, r18)
            return r1
        La6:
            androidx.compose.foundation.layout.FlowMeasurePolicy$measure$1 r1 = androidx.compose.foundation.layout.FlowMeasurePolicy$measure$1.INSTANCE
            r6 = r1
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r7 = 4
            r8 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r2 = r20
            androidx.compose.ui.layout.MeasureResult r1 = androidx.compose.ui.layout.MeasureScope.layout$default(r2, r3, r4, r5, r6, r7, r8)
            return r1
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r11, java.util.List<? extends java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable>> r12, int r13) {
            r10 = this;
            androidx.compose.foundation.layout.FlowLayoutOverflowState r0 = r10.overflow
            r1 = 1
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r12, r1)
            java.util.List r1 = (java.util.List) r1
            r2 = 0
            if (r1 == 0) goto L13
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r1)
            androidx.compose.ui.layout.IntrinsicMeasurable r1 = (androidx.compose.ui.layout.IntrinsicMeasurable) r1
            goto L14
        L13:
            r1 = r2
        L14:
            r3 = 2
            java.lang.Object r3 = kotlin.collections.CollectionsKt.getOrNull(r12, r3)
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto L23
            java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r3)
            androidx.compose.ui.layout.IntrinsicMeasurable r2 = (androidx.compose.ui.layout.IntrinsicMeasurable) r2
        L23:
            boolean r3 = r10.isHorizontal()
            r8 = 13
            r9 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r5 = r13
            long r4 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r4, r5, r6, r7, r8, r9)
            r0.m611setOverflowMeasurableshBUhpc$foundation_layout_release(r1, r2, r3, r4)
            boolean r0 = r10.isHorizontal()
            if (r0 == 0) goto L61
            java.lang.Object r12 = kotlin.collections.CollectionsKt.firstOrNull(r12)
            java.util.List r12 = (java.util.List) r12
            if (r12 != 0) goto L47
            java.util.List r12 = kotlin.collections.CollectionsKt.emptyList()
        L47:
            r1 = r12
            float r12 = r10.mainAxisSpacing
            int r3 = r11.mo367roundToPx0680j_4(r12)
            float r12 = r10.crossAxisArrangementSpacing
            int r4 = r11.mo367roundToPx0680j_4(r12)
            int r6 = r10.maxLines
            int r5 = r10.maxItemsInMainAxis
            androidx.compose.foundation.layout.FlowLayoutOverflowState r7 = r10.overflow
            r0 = r10
            r2 = r13
            int r11 = r0.intrinsicCrossAxisSize(r1, r2, r3, r4, r5, r6, r7)
            goto L86
        L61:
            java.lang.Object r12 = kotlin.collections.CollectionsKt.firstOrNull(r12)
            java.util.List r12 = (java.util.List) r12
            if (r12 != 0) goto L6d
            java.util.List r12 = kotlin.collections.CollectionsKt.emptyList()
        L6d:
            r1 = r12
            float r12 = r10.mainAxisSpacing
            int r3 = r11.mo367roundToPx0680j_4(r12)
            float r12 = r10.crossAxisArrangementSpacing
            int r4 = r11.mo367roundToPx0680j_4(r12)
            int r6 = r10.maxLines
            int r5 = r10.maxItemsInMainAxis
            androidx.compose.foundation.layout.FlowLayoutOverflowState r7 = r10.overflow
            r0 = r10
            r2 = r13
            int r11 = r0.minIntrinsicMainAxisSize(r1, r2, r3, r4, r5, r6, r7)
        L86:
            return r11
    }

    public final int minIntrinsicMainAxisSize(java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r11, int r12, int r13, int r14, int r15, int r16, androidx.compose.foundation.layout.FlowLayoutOverflowState r17) {
            r10 = this;
            r0 = r10
            kotlin.jvm.functions.Function3<androidx.compose.ui.layout.IntrinsicMeasurable, java.lang.Integer, java.lang.Integer, java.lang.Integer> r2 = r0.minMainAxisIntrinsicItemSize
            kotlin.jvm.functions.Function3<androidx.compose.ui.layout.IntrinsicMeasurable, java.lang.Integer, java.lang.Integer, java.lang.Integer> r3 = r0.minCrossAxisIntrinsicItemSize
            r1 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r8 = r16
            r9 = r17
            int r1 = androidx.compose.foundation.layout.FlowLayoutKt.access$minIntrinsicMainAxisSize(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r1
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r11, java.util.List<? extends java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable>> r12, int r13) {
            r10 = this;
            androidx.compose.foundation.layout.FlowLayoutOverflowState r0 = r10.overflow
            r1 = 1
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r12, r1)
            java.util.List r1 = (java.util.List) r1
            r2 = 0
            if (r1 == 0) goto L13
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r1)
            androidx.compose.ui.layout.IntrinsicMeasurable r1 = (androidx.compose.ui.layout.IntrinsicMeasurable) r1
            goto L14
        L13:
            r1 = r2
        L14:
            r3 = 2
            java.lang.Object r3 = kotlin.collections.CollectionsKt.getOrNull(r12, r3)
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto L23
            java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r3)
            androidx.compose.ui.layout.IntrinsicMeasurable r2 = (androidx.compose.ui.layout.IntrinsicMeasurable) r2
        L23:
            boolean r3 = r10.isHorizontal()
            r8 = 7
            r9 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = r13
            long r4 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r4, r5, r6, r7, r8, r9)
            r0.m611setOverflowMeasurableshBUhpc$foundation_layout_release(r1, r2, r3, r4)
            boolean r0 = r10.isHorizontal()
            if (r0 == 0) goto L60
            java.lang.Object r12 = kotlin.collections.CollectionsKt.firstOrNull(r12)
            java.util.List r12 = (java.util.List) r12
            if (r12 != 0) goto L46
            java.util.List r12 = kotlin.collections.CollectionsKt.emptyList()
        L46:
            r1 = r12
            float r12 = r10.mainAxisSpacing
            int r3 = r11.mo367roundToPx0680j_4(r12)
            float r12 = r10.crossAxisArrangementSpacing
            int r4 = r11.mo367roundToPx0680j_4(r12)
            int r6 = r10.maxLines
            int r5 = r10.maxItemsInMainAxis
            androidx.compose.foundation.layout.FlowLayoutOverflowState r7 = r10.overflow
            r0 = r10
            r2 = r13
            int r11 = r0.minIntrinsicMainAxisSize(r1, r2, r3, r4, r5, r6, r7)
            goto L85
        L60:
            java.lang.Object r12 = kotlin.collections.CollectionsKt.firstOrNull(r12)
            java.util.List r12 = (java.util.List) r12
            if (r12 != 0) goto L6c
            java.util.List r12 = kotlin.collections.CollectionsKt.emptyList()
        L6c:
            r1 = r12
            float r12 = r10.mainAxisSpacing
            int r3 = r11.mo367roundToPx0680j_4(r12)
            float r12 = r10.crossAxisArrangementSpacing
            int r4 = r11.mo367roundToPx0680j_4(r12)
            int r6 = r10.maxLines
            int r5 = r10.maxItemsInMainAxis
            androidx.compose.foundation.layout.FlowLayoutOverflowState r7 = r10.overflow
            r0 = r10
            r2 = r13
            int r11 = r0.intrinsicCrossAxisSize(r1, r2, r3, r4, r5, r6, r7)
        L85:
            return r11
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FlowMeasurePolicy(isHorizontal="
            r0.<init>(r1)
            boolean r1 = r2.isHorizontal
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", horizontalArrangement="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.layout.Arrangement$Horizontal r1 = r2.horizontalArrangement
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", verticalArrangement="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.layout.Arrangement$Vertical r1 = r2.verticalArrangement
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", mainAxisSpacing="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.mainAxisSpacing
            java.lang.String r1 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", crossAxisAlignment="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.layout.CrossAxisAlignment r1 = r2.crossAxisAlignment
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", crossAxisArrangementSpacing="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.crossAxisArrangementSpacing
            java.lang.String r1 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", maxItemsInMainAxis="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.maxItemsInMainAxis
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", maxLines="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.maxLines
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", overflow="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.layout.FlowLayoutOverflowState r1 = r2.overflow
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
