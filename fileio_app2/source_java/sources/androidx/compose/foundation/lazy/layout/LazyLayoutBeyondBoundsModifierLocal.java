package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutBeyondBoundsModifierLocal.kt */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 ,2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0002:\u0001,B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\"\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ=\u0010\u001c\u001a\u0004\u0018\u0001H\u001d\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u0018\u001a\u00020\u00192\u0019\u0010\u001e\u001a\u0015\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u0001H\u001d0\u001f¢\u0006\u0002\b!H\u0016ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u001e\u0010$\u001a\u00020\b*\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\b%\u0010&J\u0016\u0010'\u001a\u00020\b*\u00020\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\b(\u0010)J\u0016\u0010*\u001a\u00020\b*\u00020\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\b+\u0010)R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006-"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsModifierLocal;", "Landroidx/compose/ui/modifier/ModifierLocalProvider;", "Landroidx/compose/ui/layout/BeyondBoundsLayout;", "state", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;", "beyondBoundsInfo", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "reverseLayout", "", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;ZLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/foundation/gestures/Orientation;)V", "key", "Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "getKey", "()Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "value", "getValue", "()Landroidx/compose/ui/layout/BeyondBoundsLayout;", "addNextInterval", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo$Interval;", "currentInterval", "direction", "Landroidx/compose/ui/layout/BeyondBoundsLayout$LayoutDirection;", "addNextInterval-FR3nfPY", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo$Interval;I)Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo$Interval;", "layout", "T", "block", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/BeyondBoundsLayout$BeyondBoundsScope;", "Lkotlin/ExtensionFunctionType;", "layout-o7g1Pn8", "(ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "hasMoreContent", "hasMoreContent-FR3nfPY", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo$Interval;I)Z", "isForward", "isForward-4vf7U8o", "(I)Z", "isOppositeToOrientation", "isOppositeToOrientation-4vf7U8o", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyLayoutBeyondBoundsModifierLocal implements androidx.compose.ui.modifier.ModifierLocalProvider<androidx.compose.ui.layout.BeyondBoundsLayout>, androidx.compose.ui.layout.BeyondBoundsLayout {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal.Companion Companion = null;
    private static final androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal$Companion$emptyBeyondBoundsScope$1 emptyBeyondBoundsScope = null;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo;
    private final androidx.compose.ui.unit.LayoutDirection layoutDirection;
    private final androidx.compose.foundation.gestures.Orientation orientation;
    private final boolean reverseLayout;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState state;

    /* compiled from: LazyLayoutBeyondBoundsModifierLocal.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0013\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsModifierLocal$Companion;", "", "()V", "emptyBeyondBoundsScope", "androidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsModifierLocal$Companion$emptyBeyondBoundsScope$1", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsModifierLocal$Companion$emptyBeyondBoundsScope$1;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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
    }

    /* compiled from: LazyLayoutBeyondBoundsModifierLocal.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.unit.LayoutDirection[] r0 = androidx.compose.ui.unit.LayoutDirection.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Ltr     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Rtl     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal$Companion r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal.Companion = r0
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal$Companion$emptyBeyondBoundsScope$1 r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal$Companion$emptyBeyondBoundsScope$1
            r0.<init>()
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal.emptyBeyondBoundsScope = r0
            return
    }

    public LazyLayoutBeyondBoundsModifierLocal(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState r1, androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo r2, boolean r3, androidx.compose.ui.unit.LayoutDirection r4, androidx.compose.foundation.gestures.Orientation r5) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            r0.beyondBoundsInfo = r2
            r0.reverseLayout = r3
            r0.layoutDirection = r4
            r0.orientation = r5
            return
    }

    /* renamed from: access$hasMoreContent-FR3nfPY  reason: not valid java name */
    public static final /* synthetic */ boolean m829access$hasMoreContentFR3nfPY(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal r0, androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo.Interval r1, int r2) {
            boolean r0 = r0.m831hasMoreContentFR3nfPY(r1, r2)
            return r0
    }

    /* renamed from: addNextInterval-FR3nfPY  reason: not valid java name */
    private final androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo.Interval m830addNextIntervalFR3nfPY(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo.Interval r2, int r3) {
            r1 = this;
            int r0 = r2.getStart()
            int r2 = r2.getEnd()
            boolean r3 = r1.m832isForward4vf7U8o(r3)
            if (r3 == 0) goto L11
            int r2 = r2 + 1
            goto L13
        L11:
            int r0 = r0 + (-1)
        L13:
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo r3 = r1.beyondBoundsInfo
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo$Interval r2 = r3.addInterval(r0, r2)
            return r2
    }

    /* renamed from: hasMoreContent-FR3nfPY  reason: not valid java name */
    private final boolean m831hasMoreContentFR3nfPY(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo.Interval r3, int r4) {
            r2 = this;
            boolean r0 = r2.m833isOppositeToOrientation4vf7U8o(r4)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            boolean r4 = r2.m832isForward4vf7U8o(r4)
            r0 = 1
            if (r4 == 0) goto L1d
            int r3 = r3.getEnd()
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState r4 = r2.state
            int r4 = r4.getItemCount()
            int r4 = r4 - r0
            if (r3 >= r4) goto L24
            goto L23
        L1d:
            int r3 = r3.getStart()
            if (r3 <= 0) goto L24
        L23:
            r1 = r0
        L24:
            return r1
    }

    /* renamed from: isForward-4vf7U8o  reason: not valid java name */
    private final boolean m832isForward4vf7U8o(int r5) {
            r4 = this;
            androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion
            int r0 = r0.m5161getBeforehoxUOeE()
            boolean r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.m5155equalsimpl0(r5, r0)
            r1 = 0
            if (r0 == 0) goto Lf
            goto L90
        Lf:
            androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion
            int r0 = r0.m5160getAfterhoxUOeE()
            boolean r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.m5155equalsimpl0(r5, r0)
            r2 = 1
            if (r0 == 0) goto L1f
        L1c:
            r1 = r2
            goto L90
        L1f:
            androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion
            int r0 = r0.m5159getAbovehoxUOeE()
            boolean r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.m5155equalsimpl0(r5, r0)
            if (r0 == 0) goto L2e
            boolean r1 = r4.reverseLayout
            goto L90
        L2e:
            androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion
            int r0 = r0.m5162getBelowhoxUOeE()
            boolean r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.m5155equalsimpl0(r5, r0)
            if (r0 == 0) goto L3f
            boolean r5 = r4.reverseLayout
            if (r5 != 0) goto L90
            goto L1c
        L3f:
            androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion
            int r0 = r0.m5163getLefthoxUOeE()
            boolean r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.m5155equalsimpl0(r5, r0)
            r3 = 2
            if (r0 == 0) goto L68
            androidx.compose.ui.unit.LayoutDirection r5 = r4.layoutDirection
            int[] r0 = androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal.WhenMappings.$EnumSwitchMapping$0
            int r5 = r5.ordinal()
            r5 = r0[r5]
            if (r5 == r2) goto L65
            if (r5 != r3) goto L5f
            boolean r5 = r4.reverseLayout
            if (r5 != 0) goto L90
            goto L1c
        L5f:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L65:
            boolean r1 = r4.reverseLayout
            goto L90
        L68:
            androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion
            int r0 = r0.m5164getRighthoxUOeE()
            boolean r5 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.m5155equalsimpl0(r5, r0)
            if (r5 == 0) goto L91
            androidx.compose.ui.unit.LayoutDirection r5 = r4.layoutDirection
            int[] r0 = androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal.WhenMappings.$EnumSwitchMapping$0
            int r5 = r5.ordinal()
            r5 = r0[r5]
            if (r5 == r2) goto L8b
            if (r5 != r3) goto L85
            boolean r1 = r4.reverseLayout
            goto L90
        L85:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L8b:
            boolean r5 = r4.reverseLayout
            if (r5 != 0) goto L90
            goto L1c
        L90:
            return r1
        L91:
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.access$unsupportedDirection()
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
            r5.<init>()
            throw r5
    }

    /* renamed from: isOppositeToOrientation-4vf7U8o  reason: not valid java name */
    private final boolean m833isOppositeToOrientation4vf7U8o(int r4) {
            r3 = this;
            androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion
            int r0 = r0.m5159getAbovehoxUOeE()
            boolean r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.m5155equalsimpl0(r4, r0)
            r1 = 1
            if (r0 == 0) goto Lf
            r0 = r1
            goto L19
        Lf:
            androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion
            int r0 = r0.m5162getBelowhoxUOeE()
            boolean r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.m5155equalsimpl0(r4, r0)
        L19:
            r2 = 0
            if (r0 == 0) goto L25
            androidx.compose.foundation.gestures.Orientation r4 = r3.orientation
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Horizontal
            if (r4 != r0) goto L23
            goto L60
        L23:
            r1 = r2
            goto L60
        L25:
            androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion
            int r0 = r0.m5163getLefthoxUOeE()
            boolean r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.m5155equalsimpl0(r4, r0)
            if (r0 == 0) goto L33
            r0 = r1
            goto L3d
        L33:
            androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion
            int r0 = r0.m5164getRighthoxUOeE()
            boolean r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.m5155equalsimpl0(r4, r0)
        L3d:
            if (r0 == 0) goto L46
            androidx.compose.foundation.gestures.Orientation r4 = r3.orientation
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r4 != r0) goto L23
            goto L60
        L46:
            androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion
            int r0 = r0.m5161getBeforehoxUOeE()
            boolean r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.m5155equalsimpl0(r4, r0)
            if (r0 == 0) goto L53
            goto L5d
        L53:
            androidx.compose.ui.layout.BeyondBoundsLayout$LayoutDirection$Companion r0 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.Companion
            int r0 = r0.m5160getAfterhoxUOeE()
            boolean r1 = androidx.compose.ui.layout.BeyondBoundsLayout.LayoutDirection.m5155equalsimpl0(r4, r0)
        L5d:
            if (r1 == 0) goto L61
            goto L23
        L60:
            return r1
        L61:
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.access$unsupportedDirection()
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalProvider
    public androidx.compose.ui.modifier.ProvidableModifierLocal<androidx.compose.ui.layout.BeyondBoundsLayout> getKey() {
            r1 = this;
            androidx.compose.ui.modifier.ProvidableModifierLocal r0 = androidx.compose.ui.layout.BeyondBoundsLayoutKt.getModifierLocalBeyondBoundsLayout()
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.modifier.ModifierLocalProvider
    public androidx.compose.ui.layout.BeyondBoundsLayout getValue() {
            r1 = this;
            r0 = r1
            androidx.compose.ui.layout.BeyondBoundsLayout r0 = (androidx.compose.ui.layout.BeyondBoundsLayout) r0
            return r0
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalProvider
    public /* bridge */ /* synthetic */ androidx.compose.ui.layout.BeyondBoundsLayout getValue() {
            r1 = this;
            androidx.compose.ui.layout.BeyondBoundsLayout r0 = r1.getValue()
            return r0
    }

    @Override // androidx.compose.ui.layout.BeyondBoundsLayout
    /* renamed from: layout-o7g1Pn8  reason: not valid java name */
    public <T> T mo834layouto7g1Pn8(int r5, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.BeyondBoundsLayout.BeyondBoundsScope, ? extends T> r6) {
            r4 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState r0 = r4.state
            int r0 = r0.getItemCount()
            if (r0 <= 0) goto L6f
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState r0 = r4.state
            boolean r0 = r0.getHasVisibleItems()
            if (r0 != 0) goto L11
            goto L6f
        L11:
            boolean r0 = r4.m832isForward4vf7U8o(r5)
            if (r0 == 0) goto L1e
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState r0 = r4.state
            int r0 = r0.getLastPlacedIndex()
            goto L24
        L1e:
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState r0 = r4.state
            int r0 = r0.getFirstPlacedIndex()
        L24:
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
            r1.<init>()
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo r2 = r4.beyondBoundsInfo
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo$Interval r0 = r2.addInterval(r0, r0)
            r1.element = r0
            r0 = 0
        L32:
            if (r0 != 0) goto L60
            T r2 = r1.element
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo$Interval r2 = (androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo.Interval) r2
            boolean r2 = r4.m831hasMoreContentFR3nfPY(r2, r5)
            if (r2 == 0) goto L60
            T r0 = r1.element
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo$Interval r0 = (androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo.Interval) r0
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo$Interval r0 = r4.m830addNextIntervalFR3nfPY(r0, r5)
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo r2 = r4.beyondBoundsInfo
            T r3 = r1.element
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo$Interval r3 = (androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo.Interval) r3
            r2.removeInterval(r3)
            r1.element = r0
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState r0 = r4.state
            r0.remeasure()
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal$layout$2 r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal$layout$2
            r0.<init>(r4, r1, r5)
            java.lang.Object r0 = r6.invoke(r0)
            goto L32
        L60:
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo r5 = r4.beyondBoundsInfo
            T r6 = r1.element
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo$Interval r6 = (androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo.Interval) r6
            r5.removeInterval(r6)
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState r5 = r4.state
            r5.remeasure()
            return r0
        L6f:
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal$Companion$emptyBeyondBoundsScope$1 r5 = androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal.emptyBeyondBoundsScope
            java.lang.Object r5 = r6.invoke(r5)
            return r5
    }
}
