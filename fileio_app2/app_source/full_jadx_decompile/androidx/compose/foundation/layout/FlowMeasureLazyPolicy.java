package androidx.compose.foundation.layout;
/* compiled from: ContextualFlowLayout.kt */
@kotlin.Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\b\u0018\u00002\u00020\u0001B«\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0017\u0010\u0013\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0002\b\u00170\u0014\u0012;\u0010\u0018\u001a7\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00160\u0019¢\u0006\u0002\b\u0017¢\u0006\u0002\u0010\u001fJ\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0012HÂ\u0003J\u001a\u0010+\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0002\b\u00170\u0014HÂ\u0003JC\u0010,\u001a7\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00160\u0019¢\u0006\u0002\b\u0017HÂ\u0003¢\u0006\u0002\u0010-J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\u0016\u00100\u001a\u00020\tHÂ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b1\u00102J\t\u00103\u001a\u00020\u000bHÆ\u0003J\u0016\u00104\u001a\u00020\tHÂ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b5\u00102J\t\u00106\u001a\u00020\u000eHÂ\u0003J\t\u00107\u001a\u00020\u000eHÂ\u0003J\t\u00108\u001a\u00020\u000eHÂ\u0003JÑ\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u0019\b\u0002\u0010\u0013\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0002\b\u00170\u00142=\b\u0002\u0010\u0018\u001a7\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00160\u0019¢\u0006\u0002\b\u0017HÆ\u0001ø\u0001\u0000¢\u0006\u0004\b:\u0010;J\u0013\u0010<\u001a\u00020\u00032\b\u0010=\u001a\u0004\u0018\u00010>HÖ\u0003J\u0018\u0010?\u001a\u0014\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020B0\u0019J\t\u0010C\u001a\u00020\u000eHÖ\u0001J\t\u0010D\u001a\u00020EHÖ\u0001J\u001e\u0010F\u001a\u00020B*\u00020@2\u0006\u0010G\u001a\u00020AH\u0002ø\u0001\u0000¢\u0006\u0004\bH\u0010IR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\f\u001a\u00020\tX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\"RE\u0010\u0018\u001a7\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00160\u0019¢\u0006\u0002\b\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010#R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010&R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\u00020\tX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\"R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u0013\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0002\b\u00170\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006J"}, d2 = {"Landroidx/compose/foundation/layout/FlowMeasureLazyPolicy;", "Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;", "isHorizontal", "", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "mainAxisSpacing", "Landroidx/compose/ui/unit/Dp;", "crossAxisAlignment", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "crossAxisArrangementSpacing", "itemCount", "", "maxLines", "maxItemsInMainAxis", "overflow", "Landroidx/compose/foundation/layout/FlowLayoutOverflowState;", "overflowComposables", "", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "getComposable", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "index", "Landroidx/compose/foundation/layout/FlowLineInfo;", "info", "(ZLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;FLandroidx/compose/foundation/layout/CrossAxisAlignment;FIIILandroidx/compose/foundation/layout/FlowLayoutOverflowState;Ljava/util/List;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getCrossAxisAlignment", "()Landroidx/compose/foundation/layout/CrossAxisAlignment;", "F", "Lkotlin/jvm/functions/Function4;", "getHorizontalArrangement", "()Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "()Z", "getVerticalArrangement", "()Landroidx/compose/foundation/layout/Arrangement$Vertical;", "component1", "component10", "component11", "component12", "()Lkotlin/jvm/functions/Function4;", "component2", "component3", "component4", "component4-D9Ej5fM", "()F", "component5", "component6", "component6-D9Ej5fM", "component7", "component8", "component9", "copy", "copy-E4Q9ldg", "(ZLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;FLandroidx/compose/foundation/layout/CrossAxisAlignment;FIIILandroidx/compose/foundation/layout/FlowLayoutOverflowState;Ljava/util/List;Lkotlin/jvm/functions/Function4;)Landroidx/compose/foundation/layout/FlowMeasureLazyPolicy;", "equals", "other", "", "getMeasurePolicy", "Landroidx/compose/ui/layout/SubcomposeMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "hashCode", "toString", "", "measure", "constraints", "measure-0kLqBqw", "(Landroidx/compose/ui/layout/SubcomposeMeasureScope;J)Landroidx/compose/ui/layout/MeasureResult;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class FlowMeasureLazyPolicy implements androidx.compose.foundation.layout.FlowLineMeasurePolicy {
    private final androidx.compose.foundation.layout.CrossAxisAlignment crossAxisAlignment;
    private final float crossAxisArrangementSpacing;
    private final kotlin.jvm.functions.Function4<java.lang.Integer, androidx.compose.foundation.layout.FlowLineInfo, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> getComposable;
    private final androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement;
    private final boolean isHorizontal;
    private final int itemCount;
    private final float mainAxisSpacing;
    private final int maxItemsInMainAxis;
    private final int maxLines;
    private final androidx.compose.foundation.layout.FlowLayoutOverflowState overflow;
    private final java.util.List<kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>> overflowComposables;
    private final androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement;

    private FlowMeasureLazyPolicy(boolean r1, androidx.compose.foundation.layout.Arrangement.Horizontal r2, androidx.compose.foundation.layout.Arrangement.Vertical r3, float r4, androidx.compose.foundation.layout.CrossAxisAlignment r5, float r6, int r7, int r8, int r9, androidx.compose.foundation.layout.FlowLayoutOverflowState r10, java.util.List<? extends kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>> r11, kotlin.jvm.functions.Function4<? super java.lang.Integer, ? super androidx.compose.foundation.layout.FlowLineInfo, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r12) {
            r0 = this;
            r0.<init>()
            r0.isHorizontal = r1
            r0.horizontalArrangement = r2
            r0.verticalArrangement = r3
            r0.mainAxisSpacing = r4
            r0.crossAxisAlignment = r5
            r0.crossAxisArrangementSpacing = r6
            r0.itemCount = r7
            r0.maxLines = r8
            r0.maxItemsInMainAxis = r9
            r0.overflow = r10
            r0.overflowComposables = r11
            r0.getComposable = r12
            return
    }

    public /* synthetic */ FlowMeasureLazyPolicy(boolean r1, androidx.compose.foundation.layout.Arrangement.Horizontal r2, androidx.compose.foundation.layout.Arrangement.Vertical r3, float r4, androidx.compose.foundation.layout.CrossAxisAlignment r5, float r6, int r7, int r8, int r9, androidx.compose.foundation.layout.FlowLayoutOverflowState r10, java.util.List r11, kotlin.jvm.functions.Function4 r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function4 access$getGetComposable$p(androidx.compose.foundation.layout.FlowMeasureLazyPolicy r0) {
            kotlin.jvm.functions.Function4<java.lang.Integer, androidx.compose.foundation.layout.FlowLineInfo, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> r0 = r0.getComposable
            return r0
    }

    public static final /* synthetic */ int access$getItemCount$p(androidx.compose.foundation.layout.FlowMeasureLazyPolicy r0) {
            int r0 = r0.itemCount
            return r0
    }

    public static final /* synthetic */ java.util.List access$getOverflowComposables$p(androidx.compose.foundation.layout.FlowMeasureLazyPolicy r0) {
            java.util.List<kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>> r0 = r0.overflowComposables
            return r0
    }

    /* renamed from: access$measure-0kLqBqw  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.layout.MeasureResult m618access$measure0kLqBqw(androidx.compose.foundation.layout.FlowMeasureLazyPolicy r0, androidx.compose.ui.layout.SubcomposeMeasureScope r1, long r2) {
            androidx.compose.ui.layout.MeasureResult r0 = r0.m622measure0kLqBqw(r1, r2)
            return r0
    }

    private final androidx.compose.foundation.layout.FlowLayoutOverflowState component10() {
            r1 = this;
            androidx.compose.foundation.layout.FlowLayoutOverflowState r0 = r1.overflow
            return r0
    }

    private final java.util.List<kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>> component11() {
            r1 = this;
            java.util.List<kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>> r0 = r1.overflowComposables
            return r0
    }

    private final kotlin.jvm.functions.Function4<java.lang.Integer, androidx.compose.foundation.layout.FlowLineInfo, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> component12() {
            r1 = this;
            kotlin.jvm.functions.Function4<java.lang.Integer, androidx.compose.foundation.layout.FlowLineInfo, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> r0 = r1.getComposable
            return r0
    }

    /* renamed from: component4-D9Ej5fM  reason: not valid java name */
    private final float m619component4D9Ej5fM() {
            r1 = this;
            float r0 = r1.mainAxisSpacing
            return r0
    }

    /* renamed from: component6-D9Ej5fM  reason: not valid java name */
    private final float m620component6D9Ej5fM() {
            r1 = this;
            float r0 = r1.crossAxisArrangementSpacing
            return r0
    }

    private final int component7() {
            r1 = this;
            int r0 = r1.itemCount
            return r0
    }

    private final int component8() {
            r1 = this;
            int r0 = r1.maxLines
            return r0
    }

    private final int component9() {
            r1 = this;
            int r0 = r1.maxItemsInMainAxis
            return r0
    }

    /* renamed from: copy-E4Q9ldg$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.layout.FlowMeasureLazyPolicy m621copyE4Q9ldg$default(androidx.compose.foundation.layout.FlowMeasureLazyPolicy r13, boolean r14, androidx.compose.foundation.layout.Arrangement.Horizontal r15, androidx.compose.foundation.layout.Arrangement.Vertical r16, float r17, androidx.compose.foundation.layout.CrossAxisAlignment r18, float r19, int r20, int r21, int r22, androidx.compose.foundation.layout.FlowLayoutOverflowState r23, java.util.List r24, kotlin.jvm.functions.Function4 r25, int r26, java.lang.Object r27) {
            r0 = r13
            r1 = r26
            r2 = r1 & 1
            if (r2 == 0) goto La
            boolean r2 = r0.isHorizontal
            goto Lb
        La:
            r2 = r14
        Lb:
            r3 = r1 & 2
            if (r3 == 0) goto L12
            androidx.compose.foundation.layout.Arrangement$Horizontal r3 = r0.horizontalArrangement
            goto L13
        L12:
            r3 = r15
        L13:
            r4 = r1 & 4
            if (r4 == 0) goto L1a
            androidx.compose.foundation.layout.Arrangement$Vertical r4 = r0.verticalArrangement
            goto L1c
        L1a:
            r4 = r16
        L1c:
            r5 = r1 & 8
            if (r5 == 0) goto L23
            float r5 = r0.mainAxisSpacing
            goto L25
        L23:
            r5 = r17
        L25:
            r6 = r1 & 16
            if (r6 == 0) goto L2c
            androidx.compose.foundation.layout.CrossAxisAlignment r6 = r0.crossAxisAlignment
            goto L2e
        L2c:
            r6 = r18
        L2e:
            r7 = r1 & 32
            if (r7 == 0) goto L35
            float r7 = r0.crossAxisArrangementSpacing
            goto L37
        L35:
            r7 = r19
        L37:
            r8 = r1 & 64
            if (r8 == 0) goto L3e
            int r8 = r0.itemCount
            goto L40
        L3e:
            r8 = r20
        L40:
            r9 = r1 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L47
            int r9 = r0.maxLines
            goto L49
        L47:
            r9 = r21
        L49:
            r10 = r1 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L50
            int r10 = r0.maxItemsInMainAxis
            goto L52
        L50:
            r10 = r22
        L52:
            r11 = r1 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L59
            androidx.compose.foundation.layout.FlowLayoutOverflowState r11 = r0.overflow
            goto L5b
        L59:
            r11 = r23
        L5b:
            r12 = r1 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L62
            java.util.List<kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>> r12 = r0.overflowComposables
            goto L64
        L62:
            r12 = r24
        L64:
            r1 = r1 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L6b
            kotlin.jvm.functions.Function4<java.lang.Integer, androidx.compose.foundation.layout.FlowLineInfo, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> r1 = r0.getComposable
            goto L6d
        L6b:
            r1 = r25
        L6d:
            r14 = r2
            r15 = r3
            r16 = r4
            r17 = r5
            r18 = r6
            r19 = r7
            r20 = r8
            r21 = r9
            r22 = r10
            r23 = r11
            r24 = r12
            r25 = r1
            androidx.compose.foundation.layout.FlowMeasureLazyPolicy r0 = r13.m623copyE4Q9ldg(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            return r0
    }

    /* renamed from: measure-0kLqBqw  reason: not valid java name */
    private final androidx.compose.ui.layout.MeasureResult m622measure0kLqBqw(androidx.compose.ui.layout.SubcomposeMeasureScope r13, long r14) {
            r12 = this;
            int r0 = r12.itemCount
            if (r0 <= 0) goto L65
            int r0 = r12.maxLines
            if (r0 == 0) goto L65
            int r0 = r12.maxItemsInMainAxis
            if (r0 == 0) goto L65
            int r0 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r14)
            if (r0 != 0) goto L1d
            androidx.compose.foundation.layout.FlowLayoutOverflowState r0 = r12.overflow
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r0 = r0.getType$foundation_layout_release()
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r1 = androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.Visible
            if (r0 == r1) goto L1d
            goto L65
        L1d:
            androidx.compose.foundation.layout.ContextualFlowItemIterator r0 = new androidx.compose.foundation.layout.ContextualFlowItemIterator
            int r1 = r12.itemCount
            androidx.compose.foundation.layout.FlowMeasureLazyPolicy$measure$measurablesIterator$1 r2 = new androidx.compose.foundation.layout.FlowMeasureLazyPolicy$measure$measurablesIterator$1
            r2.<init>(r13, r12)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r0.<init>(r1, r2)
            androidx.compose.foundation.layout.FlowLayoutOverflowState r1 = r12.overflow
            int r2 = r12.itemCount
            r1.setItemCount$foundation_layout_release(r2)
            androidx.compose.foundation.layout.FlowLayoutOverflowState r1 = r12.overflow
            r3 = r12
            androidx.compose.foundation.layout.FlowLineMeasurePolicy r3 = (androidx.compose.foundation.layout.FlowLineMeasurePolicy) r3
            androidx.compose.foundation.layout.FlowMeasureLazyPolicy$measure$2 r2 = new androidx.compose.foundation.layout.FlowMeasureLazyPolicy$measure$2
            r2.<init>(r12, r13)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r1.m612setOverflowMeasurablesVKLhPVY$foundation_layout_release(r3, r14, r2)
            r2 = r13
            androidx.compose.ui.layout.MeasureScope r2 = (androidx.compose.ui.layout.MeasureScope) r2
            r4 = r0
            java.util.Iterator r4 = (java.util.Iterator) r4
            float r5 = r12.mainAxisSpacing
            float r6 = r12.crossAxisArrangementSpacing
            boolean r13 = r12.isHorizontal()
            if (r13 == 0) goto L54
            androidx.compose.foundation.layout.LayoutOrientation r13 = androidx.compose.foundation.layout.LayoutOrientation.Horizontal
            goto L56
        L54:
            androidx.compose.foundation.layout.LayoutOrientation r13 = androidx.compose.foundation.layout.LayoutOrientation.Vertical
        L56:
            long r7 = androidx.compose.foundation.layout.OrientationIndependentConstraints.m650constructorimpl(r14, r13)
            int r9 = r12.maxItemsInMainAxis
            int r10 = r12.maxLines
            androidx.compose.foundation.layout.FlowLayoutOverflowState r11 = r12.overflow
            androidx.compose.ui.layout.MeasureResult r13 = androidx.compose.foundation.layout.FlowLayoutKt.m606breakDownItemsdi9J0FM(r2, r3, r4, r5, r6, r7, r9, r10, r11)
            return r13
        L65:
            r0 = r13
            androidx.compose.ui.layout.MeasureScope r0 = (androidx.compose.ui.layout.MeasureScope) r0
            androidx.compose.foundation.layout.FlowMeasureLazyPolicy$measure$1 r13 = androidx.compose.foundation.layout.FlowMeasureLazyPolicy$measure$1.INSTANCE
            r4 = r13
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5 = 4
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            androidx.compose.ui.layout.MeasureResult r13 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6)
            return r13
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

    /* renamed from: copy-E4Q9ldg  reason: not valid java name */
    public final androidx.compose.foundation.layout.FlowMeasureLazyPolicy m623copyE4Q9ldg(boolean r16, androidx.compose.foundation.layout.Arrangement.Horizontal r17, androidx.compose.foundation.layout.Arrangement.Vertical r18, float r19, androidx.compose.foundation.layout.CrossAxisAlignment r20, float r21, int r22, int r23, int r24, androidx.compose.foundation.layout.FlowLayoutOverflowState r25, java.util.List<? extends kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>> r26, kotlin.jvm.functions.Function4<? super java.lang.Integer, ? super androidx.compose.foundation.layout.FlowLineInfo, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r27) {
            r15 = this;
            androidx.compose.foundation.layout.FlowMeasureLazyPolicy r14 = new androidx.compose.foundation.layout.FlowMeasureLazyPolicy
            r13 = 0
            r0 = r14
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = r24
            r10 = r25
            r11 = r26
            r12 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r14
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.layout.FlowMeasureLazyPolicy
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.layout.FlowMeasureLazyPolicy r5 = (androidx.compose.foundation.layout.FlowMeasureLazyPolicy) r5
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
            int r1 = r4.itemCount
            int r3 = r5.itemCount
            if (r1 == r3) goto L51
            return r2
        L51:
            int r1 = r4.maxLines
            int r3 = r5.maxLines
            if (r1 == r3) goto L58
            return r2
        L58:
            int r1 = r4.maxItemsInMainAxis
            int r3 = r5.maxItemsInMainAxis
            if (r1 == r3) goto L5f
            return r2
        L5f:
            androidx.compose.foundation.layout.FlowLayoutOverflowState r1 = r4.overflow
            androidx.compose.foundation.layout.FlowLayoutOverflowState r3 = r5.overflow
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L6a
            return r2
        L6a:
            java.util.List<kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>> r1 = r4.overflowComposables
            java.util.List<kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>> r3 = r5.overflowComposables
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L75
            return r2
        L75:
            kotlin.jvm.functions.Function4<java.lang.Integer, androidx.compose.foundation.layout.FlowLineInfo, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> r1 = r4.getComposable
            kotlin.jvm.functions.Function4<java.lang.Integer, androidx.compose.foundation.layout.FlowLineInfo, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> r5 = r5.getComposable
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L80
            return r2
        L80:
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

    public final kotlin.jvm.functions.Function2<androidx.compose.ui.layout.SubcomposeMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> getMeasurePolicy() {
            r1 = this;
            androidx.compose.foundation.layout.FlowMeasureLazyPolicy$getMeasurePolicy$1 r0 = new androidx.compose.foundation.layout.FlowMeasureLazyPolicy$getMeasurePolicy$1
            r0.<init>(r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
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
            int r1 = r2.itemCount
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.maxLines
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.maxItemsInMainAxis
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.layout.FlowLayoutOverflowState r1 = r2.overflow
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.util.List<kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>> r1 = r2.overflowComposables
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            kotlin.jvm.functions.Function4<java.lang.Integer, androidx.compose.foundation.layout.FlowLineInfo, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> r1 = r2.getComposable
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public boolean isHorizontal() {
            r1 = this;
            boolean r0 = r1.isHorizontal
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FlowMeasureLazyPolicy(isHorizontal="
            r0.<init>(r1)
            boolean r1 = r3.isHorizontal
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.String r2 = ", horizontalArrangement="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.foundation.layout.Arrangement$Horizontal r2 = r3.horizontalArrangement
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", verticalArrangement="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.foundation.layout.Arrangement$Vertical r2 = r3.verticalArrangement
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", mainAxisSpacing="
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r3.mainAxisSpacing
            java.lang.String r2 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", crossAxisAlignment="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.foundation.layout.CrossAxisAlignment r2 = r3.crossAxisAlignment
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", crossAxisArrangementSpacing="
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r3.crossAxisArrangementSpacing
            java.lang.String r2 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", itemCount="
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r3.itemCount
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", maxLines="
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r3.maxLines
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", maxItemsInMainAxis="
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r3.maxItemsInMainAxis
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", overflow="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.foundation.layout.FlowLayoutOverflowState r2 = r3.overflow
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", overflowComposables="
            java.lang.StringBuilder r1 = r1.append(r2)
            java.util.List<kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>> r2 = r3.overflowComposables
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", getComposable="
            r1.append(r2)
            kotlin.jvm.functions.Function4<java.lang.Integer, androidx.compose.foundation.layout.FlowLineInfo, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> r1 = r3.getComposable
            java.lang.StringBuilder r1 = r0.append(r1)
            r2 = 41
            r1.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
