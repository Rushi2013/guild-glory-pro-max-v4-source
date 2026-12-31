package androidx.compose.animation;
/* compiled from: EnterExitTransition.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\f8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Landroidx/compose/animation/ContentScaleTransitionEffect;", "Landroidx/compose/animation/TransitionEffect;", "contentScale", "Landroidx/compose/ui/layout/ContentScale;", "alignment", "Landroidx/compose/ui/Alignment;", "(Landroidx/compose/ui/layout/ContentScale;Landroidx/compose/ui/Alignment;)V", "getAlignment", "()Landroidx/compose/ui/Alignment;", "getContentScale", "()Landroidx/compose/ui/layout/ContentScale;", "key", "Landroidx/compose/animation/TransitionEffectKey;", "getKey$animation_release", "()Landroidx/compose/animation/TransitionEffectKey;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Key", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ContentScaleTransitionEffect extends androidx.compose.animation.TransitionEffect {
    public static final int $stable = 0;
    public static final androidx.compose.animation.ContentScaleTransitionEffect.Key Key = null;
    private final androidx.compose.ui.Alignment alignment;
    private final androidx.compose.ui.layout.ContentScale contentScale;

    /* compiled from: EnterExitTransition.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/animation/ContentScaleTransitionEffect$Key;", "Landroidx/compose/animation/TransitionEffectKey;", "Landroidx/compose/animation/ContentScaleTransitionEffect;", "()V", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Key implements androidx.compose.animation.TransitionEffectKey<androidx.compose.animation.ContentScaleTransitionEffect> {
        private Key() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Key(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            androidx.compose.animation.ContentScaleTransitionEffect$Key r0 = new androidx.compose.animation.ContentScaleTransitionEffect$Key
            r1 = 0
            r0.<init>(r1)
            androidx.compose.animation.ContentScaleTransitionEffect.Key = r0
            return
    }

    public ContentScaleTransitionEffect(androidx.compose.ui.layout.ContentScale r2, androidx.compose.ui.Alignment r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.contentScale = r2
            r1.alignment = r3
            return
    }

    public static /* synthetic */ androidx.compose.animation.ContentScaleTransitionEffect copy$default(androidx.compose.animation.ContentScaleTransitionEffect r0, androidx.compose.ui.layout.ContentScale r1, androidx.compose.ui.Alignment r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            androidx.compose.ui.layout.ContentScale r1 = r0.contentScale
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            androidx.compose.ui.Alignment r2 = r0.alignment
        Lc:
            androidx.compose.animation.ContentScaleTransitionEffect r0 = r0.copy(r1, r2)
            return r0
    }

    public final androidx.compose.ui.layout.ContentScale component1() {
            r1 = this;
            androidx.compose.ui.layout.ContentScale r0 = r1.contentScale
            return r0
    }

    public final androidx.compose.ui.Alignment component2() {
            r1 = this;
            androidx.compose.ui.Alignment r0 = r1.alignment
            return r0
    }

    public final androidx.compose.animation.ContentScaleTransitionEffect copy(androidx.compose.ui.layout.ContentScale r2, androidx.compose.ui.Alignment r3) {
            r1 = this;
            androidx.compose.animation.ContentScaleTransitionEffect r0 = new androidx.compose.animation.ContentScaleTransitionEffect
            r0.<init>(r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.animation.ContentScaleTransitionEffect
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.animation.ContentScaleTransitionEffect r5 = (androidx.compose.animation.ContentScaleTransitionEffect) r5
            androidx.compose.ui.layout.ContentScale r1 = r4.contentScale
            androidx.compose.ui.layout.ContentScale r3 = r5.contentScale
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.ui.Alignment r1 = r4.alignment
            androidx.compose.ui.Alignment r5 = r5.alignment
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final androidx.compose.ui.Alignment getAlignment() {
            r1 = this;
            androidx.compose.ui.Alignment r0 = r1.alignment
            return r0
    }

    public final androidx.compose.ui.layout.ContentScale getContentScale() {
            r1 = this;
            androidx.compose.ui.layout.ContentScale r0 = r1.contentScale
            return r0
    }

    @Override // androidx.compose.animation.TransitionEffect
    public androidx.compose.animation.TransitionEffectKey<?> getKey$animation_release() {
            r1 = this;
            androidx.compose.animation.ContentScaleTransitionEffect$Key r0 = androidx.compose.animation.ContentScaleTransitionEffect.Key
            androidx.compose.animation.TransitionEffectKey r0 = (androidx.compose.animation.TransitionEffectKey) r0
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.ui.layout.ContentScale r0 = r2.contentScale
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.ui.Alignment r1 = r2.alignment
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ContentScaleTransitionEffect(contentScale="
            r0.<init>(r1)
            androidx.compose.ui.layout.ContentScale r1 = r2.contentScale
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", alignment="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.Alignment r1 = r2.alignment
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
