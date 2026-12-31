package androidx.compose.foundation.layout;
/* compiled from: FlowLayoutOverflow.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0087\u0001\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u00120\b\u0002\u0010\u0007\u001a*\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000f\u0018\u00010\b\u00120\b\u0002\u0010\u0010\u001a*\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000f\u0018\u00010\b¢\u0006\u0002\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/layout/ContextualFlowColumnOverflow;", "Landroidx/compose/foundation/layout/FlowLayoutOverflow;", "type", "Landroidx/compose/foundation/layout/FlowLayoutOverflow$OverflowType;", "minLinesToShowCollapse", "", "minCrossAxisSizeToShowCollapse", "seeMoreGetter", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/FlowLayoutOverflowState;", "Lkotlin/ParameterName;", "name", "state", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "collapseGetter", "(Landroidx/compose/foundation/layout/FlowLayoutOverflow$OverflowType;IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Companion", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ContextualFlowColumnOverflow extends androidx.compose.foundation.layout.FlowLayoutOverflow {
    public static final int $stable = 0;
    private static final androidx.compose.foundation.layout.ContextualFlowColumnOverflow Clip = null;
    public static final androidx.compose.foundation.layout.ContextualFlowColumnOverflow.Companion Companion = null;
    private static final androidx.compose.foundation.layout.ContextualFlowColumnOverflow Visible = null;

    /* compiled from: FlowLayoutOverflow.kt */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J+\u0010\u000b\u001a\u00020\u00042\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0002\u0010\u0012Jb\u0010\u0013\u001a\u00020\u00042\u001c\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u00112\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0003\u001a\u00020\u00048GX\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u00020\u00048GX\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/layout/ContextualFlowColumnOverflow$Companion;", "", "()V", "Clip", "Landroidx/compose/foundation/layout/ContextualFlowColumnOverflow;", "getClip$annotations", "getClip", "()Landroidx/compose/foundation/layout/ContextualFlowColumnOverflow;", "Visible", "getVisible$annotations", "getVisible", "expandIndicator", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ContextualFlowColumnOverflowScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/layout/ContextualFlowColumnOverflow;", "expandOrCollapseIndicator", "collapseIndicator", "minColumnsToShowCollapse", "", "minWidthToShowCollapse", "Landroidx/compose/ui/unit/Dp;", "expandOrCollapseIndicator--jt2gSs", "(Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IFLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/layout/ContextualFlowColumnOverflow;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ void getClip$annotations() {
                return
        }

        public static /* synthetic */ void getVisible$annotations() {
                return
        }

        public final androidx.compose.foundation.layout.ContextualFlowColumnOverflow expandIndicator(kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ContextualFlowColumnOverflowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r10) {
                r9 = this;
                androidx.compose.foundation.layout.ContextualFlowColumnOverflow$Companion$expandIndicator$seeMoreGetter$1 r0 = new androidx.compose.foundation.layout.ContextualFlowColumnOverflow$Companion$expandIndicator$seeMoreGetter$1
                r0.<init>(r10)
                r5 = r0
                kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
                androidx.compose.foundation.layout.ContextualFlowColumnOverflow r10 = new androidx.compose.foundation.layout.ContextualFlowColumnOverflow
                androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r2 = androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.ExpandIndicator
                r7 = 22
                r8 = 0
                r3 = 0
                r4 = 0
                r6 = 0
                r1 = r10
                r1.<init>(r2, r3, r4, r5, r6, r7, r8)
                return r10
        }

        /* renamed from: expandOrCollapseIndicator--jt2gSs  reason: not valid java name */
        public final androidx.compose.foundation.layout.ContextualFlowColumnOverflow m597expandOrCollapseIndicatorjt2gSs(kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ContextualFlowColumnOverflowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r15, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ContextualFlowColumnOverflowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r16, int r17, float r18, androidx.compose.runtime.Composer r19, int r20, int r21) {
                r14 = this;
                r0 = r15
                r1 = r16
                r2 = r19
                r3 = r20
                java.lang.String r4 = "C(expandOrCollapseIndicator)P(1!,3:c#ui.unit.Dp)*609@26729L7,612@26824L1122:FlowLayoutOverflow.kt#2w3rfo"
                r5 = -1875330022(0xffffffff9038bc1a, float:-3.643251E-29)
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r5, r4)
                r4 = r21 & 4
                r6 = 1
                if (r4 == 0) goto L16
                r9 = r6
                goto L18
            L16:
                r9 = r17
            L18:
                r4 = r21 & 8
                r7 = 0
                if (r4 == 0) goto L23
                float r4 = (float) r7
                float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r4)
                goto L25
            L23:
                r4 = r18
            L25:
                boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r8 == 0) goto L31
                r8 = -1
                java.lang.String r10 = "androidx.compose.foundation.layout.ContextualFlowColumnOverflow.Companion.expandOrCollapseIndicator (FlowLayoutOverflow.kt:608)"
                androidx.compose.runtime.ComposerKt.traceEventStart(r5, r3, r8, r10)
            L31:
                androidx.compose.runtime.ProvidableCompositionLocal r5 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
                androidx.compose.runtime.CompositionLocal r5 = (androidx.compose.runtime.CompositionLocal) r5
                r8 = 2023513938(0x789c5f52, float:2.5372864E34)
                java.lang.String r10 = "CC:CompositionLocal.kt#9igjgp"
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r8, r10)
                java.lang.Object r5 = r2.consume(r5)
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r19)
                androidx.compose.ui.unit.Density r5 = (androidx.compose.ui.unit.Density) r5
                int r10 = r5.mo367roundToPx0680j_4(r4)
                r4 = -1286152232(0xffffffffb356dfd8, float:-5.0029342E-8)
                java.lang.String r5 = "CC(remember):FlowLayoutOverflow.kt#9igjgp"
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r4, r5)
                r4 = r3 & 896(0x380, float:1.256E-42)
                r4 = r4 ^ 384(0x180, float:5.38E-43)
                r5 = 256(0x100, float:3.59E-43)
                if (r4 <= r5) goto L62
                boolean r4 = r2.changed(r9)
                if (r4 != 0) goto L66
            L62:
                r4 = r3 & 384(0x180, float:5.38E-43)
                if (r4 != r5) goto L68
            L66:
                r4 = r6
                goto L69
            L68:
                r4 = r7
            L69:
                boolean r5 = r2.changed(r10)
                r4 = r4 | r5
                r5 = r3 & 14
                r5 = r5 ^ 6
                r8 = 4
                if (r5 <= r8) goto L7b
                boolean r5 = r2.changed(r15)
                if (r5 != 0) goto L7f
            L7b:
                r5 = r3 & 6
                if (r5 != r8) goto L81
            L7f:
                r5 = r6
                goto L82
            L81:
                r5 = r7
            L82:
                r4 = r4 | r5
                r5 = r3 & 112(0x70, float:1.57E-43)
                r5 = r5 ^ 48
                r8 = 32
                if (r5 <= r8) goto L91
                boolean r5 = r2.changed(r1)
                if (r5 != 0) goto L97
            L91:
                r3 = r3 & 48
                if (r3 != r8) goto L96
                goto L97
            L96:
                r6 = r7
            L97:
                r3 = r4 | r6
                java.lang.Object r4 = r19.rememberedValue()
                if (r3 != 0) goto La7
                androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
                java.lang.Object r3 = r3.getEmpty()
                if (r4 != r3) goto Lc3
            La7:
                androidx.compose.foundation.layout.ContextualFlowColumnOverflow$Companion$expandOrCollapseIndicator$1$seeMoreGetter$1 r3 = new androidx.compose.foundation.layout.ContextualFlowColumnOverflow$Companion$expandOrCollapseIndicator$1$seeMoreGetter$1
                r3.<init>(r15)
                r11 = r3
                kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
                androidx.compose.foundation.layout.ContextualFlowColumnOverflow$Companion$expandOrCollapseIndicator$1$collapseGetter$1 r0 = new androidx.compose.foundation.layout.ContextualFlowColumnOverflow$Companion$expandOrCollapseIndicator$1$collapseGetter$1
                r0.<init>(r1)
                r12 = r0
                kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
                androidx.compose.foundation.layout.ContextualFlowColumnOverflow r4 = new androidx.compose.foundation.layout.ContextualFlowColumnOverflow
                androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r8 = androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator
                r13 = 0
                r7 = r4
                r7.<init>(r8, r9, r10, r11, r12, r13)
                r2.updateRememberedValue(r4)
            Lc3:
                androidx.compose.foundation.layout.ContextualFlowColumnOverflow r4 = (androidx.compose.foundation.layout.ContextualFlowColumnOverflow) r4
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r19)
                boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r0 == 0) goto Ld1
                androidx.compose.runtime.ComposerKt.traceEventEnd()
            Ld1:
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r19)
                return r4
        }

        public final androidx.compose.foundation.layout.ContextualFlowColumnOverflow getClip() {
                r1 = this;
                androidx.compose.foundation.layout.ContextualFlowColumnOverflow r0 = androidx.compose.foundation.layout.ContextualFlowColumnOverflow.access$getClip$cp()
                return r0
        }

        public final androidx.compose.foundation.layout.ContextualFlowColumnOverflow getVisible() {
                r1 = this;
                androidx.compose.foundation.layout.ContextualFlowColumnOverflow r0 = androidx.compose.foundation.layout.ContextualFlowColumnOverflow.access$getVisible$cp()
                return r0
        }
    }

    static {
            androidx.compose.foundation.layout.ContextualFlowColumnOverflow$Companion r0 = new androidx.compose.foundation.layout.ContextualFlowColumnOverflow$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.layout.ContextualFlowColumnOverflow.Companion = r0
            androidx.compose.foundation.layout.ContextualFlowColumnOverflow r0 = new androidx.compose.foundation.layout.ContextualFlowColumnOverflow
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r3 = androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.Visible
            r8 = 30
            r9 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            androidx.compose.foundation.layout.ContextualFlowColumnOverflow.Visible = r0
            androidx.compose.foundation.layout.ContextualFlowColumnOverflow r0 = new androidx.compose.foundation.layout.ContextualFlowColumnOverflow
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r11 = androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType.Clip
            r16 = 30
            r17 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r10 = r0
            r10.<init>(r11, r12, r13, r14, r15, r16, r17)
            androidx.compose.foundation.layout.ContextualFlowColumnOverflow.Clip = r0
            return
    }

    private ContextualFlowColumnOverflow(androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType r8, int r9, int r10, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.layout.FlowLayoutOverflowState, ? extends kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>> r11, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.layout.FlowLayoutOverflowState, ? extends kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>> r12) {
            r7 = this;
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    /* synthetic */ ContextualFlowColumnOverflow(androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType r8, int r9, int r10, kotlin.jvm.functions.Function1 r11, kotlin.jvm.functions.Function1 r12, int r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
            r7 = this;
            r14 = r13 & 2
            r0 = 0
            if (r14 == 0) goto L7
            r3 = r0
            goto L8
        L7:
            r3 = r9
        L8:
            r9 = r13 & 4
            if (r9 == 0) goto Le
            r4 = r0
            goto Lf
        Le:
            r4 = r10
        Lf:
            r9 = r13 & 8
            r10 = 0
            if (r9 == 0) goto L16
            r5 = r10
            goto L17
        L16:
            r5 = r11
        L17:
            r9 = r13 & 16
            if (r9 == 0) goto L1d
            r6 = r10
            goto L1e
        L1d:
            r6 = r12
        L1e:
            r1 = r7
            r2 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            return
    }

    public /* synthetic */ ContextualFlowColumnOverflow(androidx.compose.foundation.layout.FlowLayoutOverflow.OverflowType r1, int r2, int r3, kotlin.jvm.functions.Function1 r4, kotlin.jvm.functions.Function1 r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.layout.ContextualFlowColumnOverflow access$getClip$cp() {
            androidx.compose.foundation.layout.ContextualFlowColumnOverflow r0 = androidx.compose.foundation.layout.ContextualFlowColumnOverflow.Clip
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.layout.ContextualFlowColumnOverflow access$getVisible$cp() {
            androidx.compose.foundation.layout.ContextualFlowColumnOverflow r0 = androidx.compose.foundation.layout.ContextualFlowColumnOverflow.Visible
            return r0
    }
}
