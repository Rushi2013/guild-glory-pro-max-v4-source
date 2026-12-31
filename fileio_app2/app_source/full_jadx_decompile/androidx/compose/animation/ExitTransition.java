package androidx.compose.animation;
/* compiled from: EnterExitTransition.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007\b\u0004¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0011\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000H\u0087\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0012\u0010\u0003\u001a\u00020\u0004X \u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0001\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/animation/ExitTransition;", "", "()V", "data", "Landroidx/compose/animation/TransitionData;", "getData$animation_release", "()Landroidx/compose/animation/TransitionData;", "equals", "", "other", "hashCode", "", "plus", "exit", "toString", "", "Companion", "Landroidx/compose/animation/ExitTransitionImpl;", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class ExitTransition {
    public static final int $stable = 0;
    public static final androidx.compose.animation.ExitTransition.Companion Companion = null;
    private static final androidx.compose.animation.ExitTransition KeepUntilTransitionsFinished = null;
    private static final androidx.compose.animation.ExitTransition None = null;

    /* compiled from: EnterExitTransition.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/compose/animation/ExitTransition$Companion;", "", "()V", "KeepUntilTransitionsFinished", "Landroidx/compose/animation/ExitTransition;", "getKeepUntilTransitionsFinished$animation_release", "()Landroidx/compose/animation/ExitTransition;", "None", "getNone", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.animation.ExitTransition getKeepUntilTransitionsFinished$animation_release() {
                r1 = this;
                androidx.compose.animation.ExitTransition r0 = androidx.compose.animation.ExitTransition.access$getKeepUntilTransitionsFinished$cp()
                return r0
        }

        public final androidx.compose.animation.ExitTransition getNone() {
                r1 = this;
                androidx.compose.animation.ExitTransition r0 = androidx.compose.animation.ExitTransition.access$getNone$cp()
                return r0
        }
    }

    static {
            androidx.compose.animation.ExitTransition$Companion r0 = new androidx.compose.animation.ExitTransition$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.animation.ExitTransition.Companion = r0
            androidx.compose.animation.ExitTransitionImpl r0 = new androidx.compose.animation.ExitTransitionImpl
            androidx.compose.animation.TransitionData r10 = new androidx.compose.animation.TransitionData
            r8 = 63
            r9 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r1 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r0.<init>(r10)
            androidx.compose.animation.ExitTransition r0 = (androidx.compose.animation.ExitTransition) r0
            androidx.compose.animation.ExitTransition.None = r0
            androidx.compose.animation.ExitTransitionImpl r0 = new androidx.compose.animation.ExitTransitionImpl
            androidx.compose.animation.TransitionData r10 = new androidx.compose.animation.TransitionData
            r8 = 47
            r6 = 1
            r1 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r0.<init>(r10)
            androidx.compose.animation.ExitTransition r0 = (androidx.compose.animation.ExitTransition) r0
            androidx.compose.animation.ExitTransition.KeepUntilTransitionsFinished = r0
            return
    }

    private ExitTransition() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ ExitTransition(kotlin.jvm.internal.DefaultConstructorMarker r1) {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ androidx.compose.animation.ExitTransition access$getKeepUntilTransitionsFinished$cp() {
            androidx.compose.animation.ExitTransition r0 = androidx.compose.animation.ExitTransition.KeepUntilTransitionsFinished
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.ExitTransition access$getNone$cp() {
            androidx.compose.animation.ExitTransition r0 = androidx.compose.animation.ExitTransition.None
            return r0
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.animation.ExitTransition
            if (r0 == 0) goto L16
            androidx.compose.animation.ExitTransition r2 = (androidx.compose.animation.ExitTransition) r2
            androidx.compose.animation.TransitionData r2 = r2.getData$animation_release()
            androidx.compose.animation.TransitionData r0 = r1.getData$animation_release()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r2 == 0) goto L16
            r2 = 1
            goto L17
        L16:
            r2 = 0
        L17:
            return r2
    }

    public abstract androidx.compose.animation.TransitionData getData$animation_release();

    public int hashCode() {
            r1 = this;
            androidx.compose.animation.TransitionData r0 = r1.getData$animation_release()
            int r0 = r0.hashCode()
            return r0
    }

    public final androidx.compose.animation.ExitTransition plus(androidx.compose.animation.ExitTransition r10) {
            r9 = this;
            androidx.compose.animation.ExitTransitionImpl r0 = new androidx.compose.animation.ExitTransitionImpl
            androidx.compose.animation.TransitionData r8 = new androidx.compose.animation.TransitionData
            androidx.compose.animation.TransitionData r1 = r10.getData$animation_release()
            androidx.compose.animation.Fade r1 = r1.getFade()
            if (r1 != 0) goto L16
            androidx.compose.animation.TransitionData r1 = r9.getData$animation_release()
            androidx.compose.animation.Fade r1 = r1.getFade()
        L16:
            r2 = r1
            androidx.compose.animation.TransitionData r1 = r10.getData$animation_release()
            androidx.compose.animation.Slide r1 = r1.getSlide()
            if (r1 != 0) goto L29
            androidx.compose.animation.TransitionData r1 = r9.getData$animation_release()
            androidx.compose.animation.Slide r1 = r1.getSlide()
        L29:
            r3 = r1
            androidx.compose.animation.TransitionData r1 = r10.getData$animation_release()
            androidx.compose.animation.ChangeSize r1 = r1.getChangeSize()
            if (r1 != 0) goto L3c
            androidx.compose.animation.TransitionData r1 = r9.getData$animation_release()
            androidx.compose.animation.ChangeSize r1 = r1.getChangeSize()
        L3c:
            r4 = r1
            androidx.compose.animation.TransitionData r1 = r10.getData$animation_release()
            androidx.compose.animation.Scale r1 = r1.getScale()
            if (r1 != 0) goto L4f
            androidx.compose.animation.TransitionData r1 = r9.getData$animation_release()
            androidx.compose.animation.Scale r1 = r1.getScale()
        L4f:
            r5 = r1
            androidx.compose.animation.TransitionData r1 = r10.getData$animation_release()
            boolean r1 = r1.getHold()
            if (r1 != 0) goto L67
            androidx.compose.animation.TransitionData r1 = r9.getData$animation_release()
            boolean r1 = r1.getHold()
            if (r1 == 0) goto L65
            goto L67
        L65:
            r1 = 0
            goto L68
        L67:
            r1 = 1
        L68:
            r6 = r1
            androidx.compose.animation.TransitionData r1 = r9.getData$animation_release()
            java.util.Map r1 = r1.getEffectsMap()
            androidx.compose.animation.TransitionData r10 = r10.getData$animation_release()
            java.util.Map r10 = r10.getEffectsMap()
            java.util.Map r7 = kotlin.collections.MapsKt.plus(r1, r10)
            r1 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0.<init>(r8)
            androidx.compose.animation.ExitTransition r0 = (androidx.compose.animation.ExitTransition) r0
            return r0
    }

    public java.lang.String toString() {
            r4 = this;
            androidx.compose.animation.ExitTransition r0 = androidx.compose.animation.ExitTransition.None
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto Lc
            java.lang.String r0 = "ExitTransition.None"
            goto L86
        Lc:
            androidx.compose.animation.ExitTransition r0 = androidx.compose.animation.ExitTransition.KeepUntilTransitionsFinished
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L18
            java.lang.String r0 = "ExitTransition.KeepUntilTransitionsFinished"
            goto L86
        L18:
            androidx.compose.animation.TransitionData r0 = r4.getData$animation_release()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "ExitTransition: \nFade - "
            r1.<init>(r2)
            androidx.compose.animation.Fade r2 = r0.getFade()
            r3 = 0
            if (r2 == 0) goto L2f
            java.lang.String r2 = r2.toString()
            goto L30
        L2f:
            r2 = r3
        L30:
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ",\nSlide - "
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.animation.Slide r2 = r0.getSlide()
            if (r2 == 0) goto L45
            java.lang.String r2 = r2.toString()
            goto L46
        L45:
            r2 = r3
        L46:
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ",\nShrink - "
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.animation.ChangeSize r2 = r0.getChangeSize()
            if (r2 == 0) goto L5b
            java.lang.String r2 = r2.toString()
            goto L5c
        L5b:
            r2 = r3
        L5c:
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ",\nScale - "
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.animation.Scale r2 = r0.getScale()
            if (r2 == 0) goto L70
            java.lang.String r3 = r2.toString()
        L70:
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r2 = ",\nKeepUntilTransitionsFinished - "
            java.lang.StringBuilder r1 = r1.append(r2)
            boolean r0 = r0.getHold()
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r0 = r0.toString()
        L86:
            return r0
    }
}
