package androidx.compose.animation;
/* compiled from: AnimationModifier.kt */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001:\u0001>BY\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012:\b\u0002\u0010\u0007\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\b¢\u0006\u0002\u0010\u000eJ\u0018\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b/\u00100J\b\u00101\u001a\u00020\rH\u0016J\b\u00102\u001a\u00020\rH\u0016J\u001a\u00103\u001a\u00020%2\u0006\u00104\u001a\u00020%H\u0002ø\u0001\u0000¢\u0006\u0004\b5\u00100J&\u00106\u001a\u000207*\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020%H\u0016ø\u0001\u0000¢\u0006\u0004\b<\u0010=R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R/\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fRL\u0010\u0007\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R&\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020%@BX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010)\"\u0004\b'\u0010(R\u000e\u0010*\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010,\u001a\u00020\u0004X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010)\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006?"}, d2 = {"Landroidx/compose/animation/SizeAnimationModifierNode;", "Landroidx/compose/animation/LayoutModifierNodeWithPassThroughIntrinsics;", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "Landroidx/compose/ui/unit/IntSize;", "alignment", "Landroidx/compose/ui/Alignment;", "listener", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "startSize", "endSize", "", "(Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/ui/Alignment;Lkotlin/jvm/functions/Function2;)V", "getAlignment", "()Landroidx/compose/ui/Alignment;", "setAlignment", "(Landroidx/compose/ui/Alignment;)V", "<set-?>", "Landroidx/compose/animation/SizeAnimationModifierNode$AnimData;", "animData", "getAnimData", "()Landroidx/compose/animation/SizeAnimationModifierNode$AnimData;", "setAnimData", "(Landroidx/compose/animation/SizeAnimationModifierNode$AnimData;)V", "animData$delegate", "Landroidx/compose/runtime/MutableState;", "getAnimationSpec", "()Landroidx/compose/animation/core/AnimationSpec;", "setAnimationSpec", "(Landroidx/compose/animation/core/AnimationSpec;)V", "getListener", "()Lkotlin/jvm/functions/Function2;", "setListener", "(Lkotlin/jvm/functions/Function2;)V", "value", "Landroidx/compose/ui/unit/Constraints;", "lookaheadConstraints", "setLookaheadConstraints-BRTryo0", "(J)V", "J", "lookaheadConstraintsAvailable", "", "lookaheadSize", "animateTo", "targetSize", "animateTo-mzRDjE0", "(J)J", "onAttach", "onReset", "targetConstraints", "default", "targetConstraints-ZezNO4M", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "AnimData", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SizeAnimationModifierNode extends androidx.compose.animation.LayoutModifierNodeWithPassThroughIntrinsics {
    private androidx.compose.ui.Alignment alignment;
    private final androidx.compose.runtime.MutableState animData$delegate;
    private androidx.compose.animation.core.AnimationSpec<androidx.compose.ui.unit.IntSize> animationSpec;
    private kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.IntSize, ? super androidx.compose.ui.unit.IntSize, kotlin.Unit> listener;
    private long lookaheadConstraints;
    private boolean lookaheadConstraintsAvailable;
    private long lookaheadSize;

    /* compiled from: AnimationModifier.kt */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0002\u0010\u0007J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u0016\u0010\u0010\u001a\u00020\u0004HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u000bJ3\u0010\u0012\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\"\u0010\u0006\u001a\u00020\u0004X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001c"}, d2 = {"Landroidx/compose/animation/SizeAnimationModifierNode$AnimData;", "", "anim", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/animation/core/AnimationVector2D;", "startSize", "(Landroidx/compose/animation/core/Animatable;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAnim", "()Landroidx/compose/animation/core/Animatable;", "getStartSize-YbymL2g", "()J", "setStartSize-ozmzZPI", "(J)V", "J", "component1", "component2", "component2-YbymL2g", "copy", "copy-O0kMr_c", "(Landroidx/compose/animation/core/Animatable;J)Landroidx/compose/animation/SizeAnimationModifierNode$AnimData;", "equals", "", "other", "hashCode", "", "toString", "", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class AnimData {
        public static final int $stable = 8;
        private final androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> anim;
        private long startSize;

        static {
                return
        }

        private AnimData(androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r1, long r2) {
                r0 = this;
                r0.<init>()
                r0.anim = r1
                r0.startSize = r2
                return
        }

        public /* synthetic */ AnimData(androidx.compose.animation.core.Animatable r1, long r2, kotlin.jvm.internal.DefaultConstructorMarker r4) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        /* renamed from: copy-O0kMr_c$default  reason: not valid java name */
        public static /* synthetic */ androidx.compose.animation.SizeAnimationModifierNode.AnimData m118copyO0kMr_c$default(androidx.compose.animation.SizeAnimationModifierNode.AnimData r0, androidx.compose.animation.core.Animatable r1, long r2, int r4, java.lang.Object r5) {
                r5 = r4 & 1
                if (r5 == 0) goto L6
                androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r1 = r0.anim
            L6:
                r4 = r4 & 2
                if (r4 == 0) goto Lc
                long r2 = r0.startSize
            Lc:
                androidx.compose.animation.SizeAnimationModifierNode$AnimData r0 = r0.m120copyO0kMr_c(r1, r2)
                return r0
        }

        public final androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> component1() {
                r1 = this;
                androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r0 = r1.anim
                return r0
        }

        /* renamed from: component2-YbymL2g  reason: not valid java name */
        public final long m119component2YbymL2g() {
                r2 = this;
                long r0 = r2.startSize
                return r0
        }

        /* renamed from: copy-O0kMr_c  reason: not valid java name */
        public final androidx.compose.animation.SizeAnimationModifierNode.AnimData m120copyO0kMr_c(androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r3, long r4) {
                r2 = this;
                androidx.compose.animation.SizeAnimationModifierNode$AnimData r0 = new androidx.compose.animation.SizeAnimationModifierNode$AnimData
                r1 = 0
                r0.<init>(r3, r4, r1)
                return r0
        }

        public boolean equals(java.lang.Object r8) {
                r7 = this;
                r0 = 1
                if (r7 != r8) goto L4
                return r0
            L4:
                boolean r1 = r8 instanceof androidx.compose.animation.SizeAnimationModifierNode.AnimData
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.animation.SizeAnimationModifierNode$AnimData r8 = (androidx.compose.animation.SizeAnimationModifierNode.AnimData) r8
                androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r1 = r7.anim
                androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r3 = r8.anim
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                long r3 = r7.startSize
                long r5 = r8.startSize
                boolean r8 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r3, r5)
                if (r8 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> getAnim() {
                r1 = this;
                androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r0 = r1.anim
                return r0
        }

        /* renamed from: getStartSize-YbymL2g  reason: not valid java name */
        public final long m121getStartSizeYbymL2g() {
                r2 = this;
                long r0 = r2.startSize
                return r0
        }

        public int hashCode() {
                r3 = this;
                androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r0 = r3.anim
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                long r1 = r3.startSize
                int r1 = androidx.compose.ui.unit.IntSize.m6470hashCodeimpl(r1)
                int r0 = r0 + r1
                return r0
        }

        /* renamed from: setStartSize-ozmzZPI  reason: not valid java name */
        public final void m122setStartSizeozmzZPI(long r1) {
                r0 = this;
                r0.startSize = r1
                return
        }

        public java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "AnimData(anim="
                r0.<init>(r1)
                androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r1 = r3.anim
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", startSize="
                java.lang.StringBuilder r0 = r0.append(r1)
                long r1 = r3.startSize
                java.lang.String r1 = androidx.compose.ui.unit.IntSize.m6472toStringimpl(r1)
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    public SizeAnimationModifierNode(androidx.compose.animation.core.AnimationSpec<androidx.compose.ui.unit.IntSize> r7, androidx.compose.ui.Alignment r8, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.IntSize, ? super androidx.compose.ui.unit.IntSize, kotlin.Unit> r9) {
            r6 = this;
            r6.<init>()
            r6.animationSpec = r7
            r6.alignment = r8
            r6.listener = r9
            long r7 = androidx.compose.animation.AnimationModifierKt.getInvalidSize()
            r6.lookaheadSize = r7
            r4 = 15
            r5 = 0
            r0 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            long r7 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r0, r1, r2, r3, r4, r5)
            r6.lookaheadConstraints = r7
            r7 = 0
            r8 = 2
            androidx.compose.runtime.MutableState r7 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r7, r7, r8, r7)
            r6.animData$delegate = r7
            return
    }

    public /* synthetic */ SizeAnimationModifierNode(androidx.compose.animation.core.AnimationSpec r1, androidx.compose.ui.Alignment r2, kotlin.jvm.functions.Function2 r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r5 = r4 & 2
            if (r5 == 0) goto La
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r2 = r2.getTopStart()
        La:
            r4 = r4 & 4
            if (r4 == 0) goto Lf
            r3 = 0
        Lf:
            r0.<init>(r1, r2, r3)
            return
    }

    /* renamed from: setLookaheadConstraints-BRTryo0  reason: not valid java name */
    private final void m115setLookaheadConstraintsBRTryo0(long r1) {
            r0 = this;
            r0.lookaheadConstraints = r1
            r1 = 1
            r0.lookaheadConstraintsAvailable = r1
            return
    }

    /* renamed from: targetConstraints-ZezNO4M  reason: not valid java name */
    private final long m116targetConstraintsZezNO4M(long r2) {
            r1 = this;
            boolean r0 = r1.lookaheadConstraintsAvailable
            if (r0 == 0) goto L6
            long r2 = r1.lookaheadConstraints
        L6:
            return r2
    }

    /* renamed from: animateTo-mzRDjE0  reason: not valid java name */
    public final long m117animateTomzRDjE0(long r15) {
            r14 = this;
            r2 = r15
            androidx.compose.animation.SizeAnimationModifierNode$AnimData r6 = r14.getAnimData()
            r0 = 1
            if (r6 == 0) goto L68
            androidx.compose.animation.core.Animatable r1 = r6.getAnim()
            java.lang.Object r1 = r1.getValue()
            androidx.compose.ui.unit.IntSize r1 = (androidx.compose.ui.unit.IntSize) r1
            long r4 = r1.m6473unboximpl()
            boolean r1 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r2, r4)
            if (r1 != 0) goto L27
            androidx.compose.animation.core.Animatable r1 = r6.getAnim()
            boolean r1 = r1.isRunning()
            if (r1 != 0) goto L27
            goto L28
        L27:
            r0 = 0
        L28:
            androidx.compose.animation.core.Animatable r1 = r6.getAnim()
            java.lang.Object r1 = r1.getTargetValue()
            androidx.compose.ui.unit.IntSize r1 = (androidx.compose.ui.unit.IntSize) r1
            long r4 = r1.m6473unboximpl()
            boolean r1 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r2, r4)
            if (r1 == 0) goto L3e
            if (r0 == 0) goto L8a
        L3e:
            androidx.compose.animation.core.Animatable r0 = r6.getAnim()
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.unit.IntSize r0 = (androidx.compose.ui.unit.IntSize) r0
            long r0 = r0.m6473unboximpl()
            r6.m122setStartSizeozmzZPI(r0)
            kotlinx.coroutines.CoroutineScope r7 = r14.getCoroutineScope()
            androidx.compose.animation.SizeAnimationModifierNode$animateTo$data$1$1 r8 = new androidx.compose.animation.SizeAnimationModifierNode$animateTo$data$1$1
            r5 = 0
            r0 = r8
            r1 = r6
            r2 = r15
            r4 = r14
            r0.<init>(r1, r2, r4, r5)
            r10 = r8
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r11 = 3
            r12 = 0
            r8 = 0
            r9 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r7, r8, r9, r10, r11, r12)
            goto L8a
        L68:
            androidx.compose.animation.SizeAnimationModifierNode$AnimData r6 = new androidx.compose.animation.SizeAnimationModifierNode$AnimData
            androidx.compose.animation.core.Animatable r1 = new androidx.compose.animation.core.Animatable
            androidx.compose.ui.unit.IntSize r8 = androidx.compose.ui.unit.IntSize.m6461boximpl(r15)
            androidx.compose.ui.unit.IntSize$Companion r4 = androidx.compose.ui.unit.IntSize.Companion
            androidx.compose.animation.core.TwoWayConverter r9 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r4)
            long r4 = androidx.compose.ui.unit.IntSizeKt.IntSize(r0, r0)
            androidx.compose.ui.unit.IntSize r10 = androidx.compose.ui.unit.IntSize.m6461boximpl(r4)
            r12 = 8
            r13 = 0
            r11 = 0
            r7 = r1
            r7.<init>(r8, r9, r10, r11, r12, r13)
            r0 = 0
            r6.<init>(r1, r2, r0)
        L8a:
            r0 = r14
            r14.setAnimData(r6)
            androidx.compose.animation.core.Animatable r1 = r6.getAnim()
            java.lang.Object r1 = r1.getValue()
            androidx.compose.ui.unit.IntSize r1 = (androidx.compose.ui.unit.IntSize) r1
            long r1 = r1.m6473unboximpl()
            return r1
    }

    public final androidx.compose.ui.Alignment getAlignment() {
            r1 = this;
            androidx.compose.ui.Alignment r0 = r1.alignment
            return r0
    }

    public final androidx.compose.animation.SizeAnimationModifierNode.AnimData getAnimData() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.animData$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.animation.SizeAnimationModifierNode$AnimData r0 = (androidx.compose.animation.SizeAnimationModifierNode.AnimData) r0
            return r0
    }

    public final androidx.compose.animation.core.AnimationSpec<androidx.compose.ui.unit.IntSize> getAnimationSpec() {
            r1 = this;
            androidx.compose.animation.core.AnimationSpec<androidx.compose.ui.unit.IntSize> r0 = r1.animationSpec
            return r0
    }

    public final kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize, kotlin.Unit> getListener() {
            r1 = this;
            kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.IntSize, ? super androidx.compose.ui.unit.IntSize, kotlin.Unit> r0 = r1.listener
            return r0
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r17, androidx.compose.ui.layout.Measurable r18, long r19) {
            r16 = this;
            r8 = r16
            r0 = r19
            boolean r2 = r17.isLookingAhead()
            if (r2 == 0) goto L12
            r8.m115setLookaheadConstraintsBRTryo0(r0)
            androidx.compose.ui.layout.Placeable r2 = r18.mo5175measureBRTryo0(r19)
            goto L1c
        L12:
            long r2 = r8.m116targetConstraintsZezNO4M(r0)
            r4 = r18
            androidx.compose.ui.layout.Placeable r2 = r4.mo5175measureBRTryo0(r2)
        L1c:
            r7 = r2
            int r2 = r7.getWidth()
            int r3 = r7.getHeight()
            long r2 = androidx.compose.ui.unit.IntSizeKt.IntSize(r2, r3)
            boolean r4 = r17.isLookingAhead()
            if (r4 == 0) goto L33
            r8.lookaheadSize = r2
            r0 = r2
            goto L47
        L33:
            long r4 = r8.lookaheadSize
            boolean r4 = androidx.compose.animation.AnimationModifierKt.m68isValidozmzZPI(r4)
            if (r4 == 0) goto L3e
            long r4 = r8.lookaheadSize
            goto L3f
        L3e:
            r4 = r2
        L3f:
            long r4 = r8.m117animateTomzRDjE0(r4)
            long r0 = androidx.compose.ui.unit.ConstraintsKt.m6266constrain4WqzIAM(r0, r4)
        L47:
            int r10 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r0)
            int r11 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r0)
            androidx.compose.animation.SizeAnimationModifierNode$measure$2 r9 = new androidx.compose.animation.SizeAnimationModifierNode$measure$2
            r0 = r9
            r1 = r16
            r4 = r10
            r5 = r11
            r6 = r17
            r0.<init>(r1, r2, r4, r5, r6, r7)
            r13 = r9
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            r14 = 4
            r15 = 0
            r12 = 0
            r9 = r17
            androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.layout$default(r9, r10, r11, r12, r13, r14, r15)
            return r0
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
            r2 = this;
            super.onAttach()
            long r0 = androidx.compose.animation.AnimationModifierKt.getInvalidSize()
            r2.lookaheadSize = r0
            r0 = 0
            r2.lookaheadConstraintsAvailable = r0
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onReset() {
            r1 = this;
            super.onReset()
            r0 = 0
            r1.setAnimData(r0)
            return
    }

    public final void setAlignment(androidx.compose.ui.Alignment r1) {
            r0 = this;
            r0.alignment = r1
            return
    }

    public final void setAnimData(androidx.compose.animation.SizeAnimationModifierNode.AnimData r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.animData$delegate
            r0.setValue(r2)
            return
    }

    public final void setAnimationSpec(androidx.compose.animation.core.AnimationSpec<androidx.compose.ui.unit.IntSize> r1) {
            r0 = this;
            r0.animationSpec = r1
            return
    }

    public final void setListener(kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.IntSize, ? super androidx.compose.ui.unit.IntSize, kotlin.Unit> r1) {
            r0 = this;
            r0.listener = r1
            return
    }
}
