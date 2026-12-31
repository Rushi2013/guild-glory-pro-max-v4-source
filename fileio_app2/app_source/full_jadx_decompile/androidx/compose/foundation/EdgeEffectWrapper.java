package androidx.compose.foundation;
/* compiled from: AndroidOverscroll.android.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0017\u001a\u00020\bH\u0002J\u001d\u0010\u0018\u001a\u00020\u00192\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00190\u001bH\u0086\bJ\u0006\u0010\u001c\u001a\u00020\bJ\u0006\u0010\u001d\u001a\u00020\bJ\u0006\u0010\u001e\u001a\u00020\bJ\u0006\u0010\u001f\u001a\u00020\bJ\u0006\u0010 \u001a\u00020\bJ\u0006\u0010!\u001a\u00020\bJ\u0006\u0010\"\u001a\u00020\bJ\u0006\u0010#\u001a\u00020\bJ\u0006\u0010$\u001a\u00020\u0014J\u0006\u0010%\u001a\u00020\u0014J\u0006\u0010&\u001a\u00020\u0014J\u0006\u0010'\u001a\u00020\u0014J\u0006\u0010(\u001a\u00020\u0014J\u0006\u0010)\u001a\u00020\u0014J\u0006\u0010*\u001a\u00020\u0014J\u0006\u0010+\u001a\u00020\u0014J\u0006\u0010,\u001a\u00020\u0014J\u0006\u0010-\u001a\u00020\u0014J\u0006\u0010.\u001a\u00020\u0014J\u0006\u0010/\u001a\u00020\u0014J\u0018\u00100\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b1\u00102R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\u00020\u000fX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u00020\u0014*\u0004\u0018\u00010\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0014*\u0004\u0018\u00010\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00063"}, d2 = {"Landroidx/compose/foundation/EdgeEffectWrapper;", "", "context", "Landroid/content/Context;", "glowColor", "", "(Landroid/content/Context;I)V", "bottomEffect", "Landroid/widget/EdgeEffect;", "bottomEffectNegation", "leftEffect", "leftEffectNegation", "rightEffect", "rightEffectNegation", "size", "Landroidx/compose/ui/unit/IntSize;", "J", "topEffect", "topEffectNegation", "isAnimating", "", "(Landroid/widget/EdgeEffect;)Z", "isStretched", "createEdgeEffect", "forEachEffect", "", "action", "Lkotlin/Function1;", "getOrCreateBottomEffect", "getOrCreateBottomEffectNegation", "getOrCreateLeftEffect", "getOrCreateLeftEffectNegation", "getOrCreateRightEffect", "getOrCreateRightEffectNegation", "getOrCreateTopEffect", "getOrCreateTopEffectNegation", "isBottomAnimating", "isBottomNegationStretched", "isBottomStretched", "isLeftAnimating", "isLeftNegationStretched", "isLeftStretched", "isRightAnimating", "isRightNegationStretched", "isRightStretched", "isTopAnimating", "isTopNegationStretched", "isTopStretched", "setSize", "setSize-ozmzZPI", "(J)V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class EdgeEffectWrapper {
    private android.widget.EdgeEffect bottomEffect;
    private android.widget.EdgeEffect bottomEffectNegation;
    private final android.content.Context context;
    private final int glowColor;
    private android.widget.EdgeEffect leftEffect;
    private android.widget.EdgeEffect leftEffectNegation;
    private android.widget.EdgeEffect rightEffect;
    private android.widget.EdgeEffect rightEffectNegation;
    private long size;
    private android.widget.EdgeEffect topEffect;
    private android.widget.EdgeEffect topEffectNegation;

    public EdgeEffectWrapper(android.content.Context r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.context = r1
            r0.glowColor = r2
            androidx.compose.ui.unit.IntSize$Companion r1 = androidx.compose.ui.unit.IntSize.Companion
            long r1 = r1.m6474getZeroYbymL2g()
            r0.size = r1
            return
    }

    public static final /* synthetic */ android.widget.EdgeEffect access$getBottomEffect$p(androidx.compose.foundation.EdgeEffectWrapper r0) {
            android.widget.EdgeEffect r0 = r0.bottomEffect
            return r0
    }

    public static final /* synthetic */ android.widget.EdgeEffect access$getLeftEffect$p(androidx.compose.foundation.EdgeEffectWrapper r0) {
            android.widget.EdgeEffect r0 = r0.leftEffect
            return r0
    }

    public static final /* synthetic */ android.widget.EdgeEffect access$getRightEffect$p(androidx.compose.foundation.EdgeEffectWrapper r0) {
            android.widget.EdgeEffect r0 = r0.rightEffect
            return r0
    }

    public static final /* synthetic */ android.widget.EdgeEffect access$getTopEffect$p(androidx.compose.foundation.EdgeEffectWrapper r0) {
            android.widget.EdgeEffect r0 = r0.topEffect
            return r0
    }

    private final android.widget.EdgeEffect createEdgeEffect() {
            r5 = this;
            androidx.compose.foundation.EdgeEffectCompat r0 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            android.content.Context r1 = r5.context
            android.widget.EdgeEffect r0 = r0.create(r1)
            int r1 = r5.glowColor
            r0.setColor(r1)
            long r1 = r5.size
            androidx.compose.ui.unit.IntSize$Companion r3 = androidx.compose.ui.unit.IntSize.Companion
            long r3 = r3.m6474getZeroYbymL2g()
            boolean r1 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r1, r3)
            if (r1 != 0) goto L2a
            long r1 = r5.size
            int r1 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r1)
            long r2 = r5.size
            int r2 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r2)
            r0.setSize(r1, r2)
        L2a:
            return r0
    }

    private final boolean isAnimating(android.widget.EdgeEffect r1) {
            r0 = this;
            if (r1 != 0) goto L4
            r1 = 0
            return r1
        L4:
            boolean r1 = r1.isFinished()
            r1 = r1 ^ 1
            return r1
    }

    private final boolean isStretched(android.widget.EdgeEffect r3) {
            r2 = this;
            r0 = 0
            if (r3 != 0) goto L4
            return r0
        L4:
            androidx.compose.foundation.EdgeEffectCompat r1 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            float r3 = r1.getDistanceCompat(r3)
            r1 = 0
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r1 = 1
            if (r3 != 0) goto L11
            r0 = r1
        L11:
            r3 = r0 ^ 1
            return r3
    }

    public final void forEachEffect(kotlin.jvm.functions.Function1<? super android.widget.EdgeEffect, kotlin.Unit> r2) {
            r1 = this;
            android.widget.EdgeEffect r0 = access$getTopEffect$p(r1)
            if (r0 == 0) goto L9
            r2.invoke(r0)
        L9:
            android.widget.EdgeEffect r0 = access$getBottomEffect$p(r1)
            if (r0 == 0) goto L12
            r2.invoke(r0)
        L12:
            android.widget.EdgeEffect r0 = access$getLeftEffect$p(r1)
            if (r0 == 0) goto L1b
            r2.invoke(r0)
        L1b:
            android.widget.EdgeEffect r0 = access$getRightEffect$p(r1)
            if (r0 == 0) goto L24
            r2.invoke(r0)
        L24:
            return
    }

    public final android.widget.EdgeEffect getOrCreateBottomEffect() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.bottomEffect
            if (r0 != 0) goto La
            android.widget.EdgeEffect r0 = r1.createEdgeEffect()
            r1.bottomEffect = r0
        La:
            return r0
    }

    public final android.widget.EdgeEffect getOrCreateBottomEffectNegation() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.bottomEffectNegation
            if (r0 != 0) goto La
            android.widget.EdgeEffect r0 = r1.createEdgeEffect()
            r1.bottomEffectNegation = r0
        La:
            return r0
    }

    public final android.widget.EdgeEffect getOrCreateLeftEffect() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.leftEffect
            if (r0 != 0) goto La
            android.widget.EdgeEffect r0 = r1.createEdgeEffect()
            r1.leftEffect = r0
        La:
            return r0
    }

    public final android.widget.EdgeEffect getOrCreateLeftEffectNegation() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.leftEffectNegation
            if (r0 != 0) goto La
            android.widget.EdgeEffect r0 = r1.createEdgeEffect()
            r1.leftEffectNegation = r0
        La:
            return r0
    }

    public final android.widget.EdgeEffect getOrCreateRightEffect() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.rightEffect
            if (r0 != 0) goto La
            android.widget.EdgeEffect r0 = r1.createEdgeEffect()
            r1.rightEffect = r0
        La:
            return r0
    }

    public final android.widget.EdgeEffect getOrCreateRightEffectNegation() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.rightEffectNegation
            if (r0 != 0) goto La
            android.widget.EdgeEffect r0 = r1.createEdgeEffect()
            r1.rightEffectNegation = r0
        La:
            return r0
    }

    public final android.widget.EdgeEffect getOrCreateTopEffect() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.topEffect
            if (r0 != 0) goto La
            android.widget.EdgeEffect r0 = r1.createEdgeEffect()
            r1.topEffect = r0
        La:
            return r0
    }

    public final android.widget.EdgeEffect getOrCreateTopEffectNegation() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.topEffectNegation
            if (r0 != 0) goto La
            android.widget.EdgeEffect r0 = r1.createEdgeEffect()
            r1.topEffectNegation = r0
        La:
            return r0
    }

    public final boolean isBottomAnimating() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.bottomEffect
            boolean r0 = r1.isAnimating(r0)
            return r0
    }

    public final boolean isBottomNegationStretched() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.bottomEffectNegation
            boolean r0 = r1.isStretched(r0)
            return r0
    }

    public final boolean isBottomStretched() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.bottomEffect
            boolean r0 = r1.isStretched(r0)
            return r0
    }

    public final boolean isLeftAnimating() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.leftEffect
            boolean r0 = r1.isAnimating(r0)
            return r0
    }

    public final boolean isLeftNegationStretched() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.leftEffectNegation
            boolean r0 = r1.isStretched(r0)
            return r0
    }

    public final boolean isLeftStretched() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.leftEffect
            boolean r0 = r1.isStretched(r0)
            return r0
    }

    public final boolean isRightAnimating() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.rightEffect
            boolean r0 = r1.isAnimating(r0)
            return r0
    }

    public final boolean isRightNegationStretched() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.rightEffectNegation
            boolean r0 = r1.isStretched(r0)
            return r0
    }

    public final boolean isRightStretched() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.rightEffect
            boolean r0 = r1.isStretched(r0)
            return r0
    }

    public final boolean isTopAnimating() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.topEffect
            boolean r0 = r1.isAnimating(r0)
            return r0
    }

    public final boolean isTopNegationStretched() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.topEffectNegation
            boolean r0 = r1.isStretched(r0)
            return r0
    }

    public final boolean isTopStretched() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.topEffect
            boolean r0 = r1.isStretched(r0)
            return r0
    }

    /* renamed from: setSize-ozmzZPI  reason: not valid java name */
    public final void m291setSizeozmzZPI(long r4) {
            r3 = this;
            r3.size = r4
            android.widget.EdgeEffect r0 = r3.topEffect
            if (r0 == 0) goto L11
            int r1 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r4)
            int r2 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r4)
            r0.setSize(r1, r2)
        L11:
            android.widget.EdgeEffect r0 = r3.bottomEffect
            if (r0 == 0) goto L20
            int r1 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r4)
            int r2 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r4)
            r0.setSize(r1, r2)
        L20:
            android.widget.EdgeEffect r0 = r3.leftEffect
            if (r0 == 0) goto L2f
            int r1 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r4)
            int r2 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r4)
            r0.setSize(r1, r2)
        L2f:
            android.widget.EdgeEffect r0 = r3.rightEffect
            if (r0 == 0) goto L3e
            int r1 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r4)
            int r2 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r4)
            r0.setSize(r1, r2)
        L3e:
            android.widget.EdgeEffect r0 = r3.topEffectNegation
            if (r0 == 0) goto L4d
            int r1 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r4)
            int r2 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r4)
            r0.setSize(r1, r2)
        L4d:
            android.widget.EdgeEffect r0 = r3.bottomEffectNegation
            if (r0 == 0) goto L5c
            int r1 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r4)
            int r2 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r4)
            r0.setSize(r1, r2)
        L5c:
            android.widget.EdgeEffect r0 = r3.leftEffectNegation
            if (r0 == 0) goto L6b
            int r1 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r4)
            int r2 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r4)
            r0.setSize(r1, r2)
        L6b:
            android.widget.EdgeEffect r0 = r3.rightEffectNegation
            if (r0 == 0) goto L7a
            int r1 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r4)
            int r4 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r4)
            r0.setSize(r1, r4)
        L7a:
            return
    }
}
