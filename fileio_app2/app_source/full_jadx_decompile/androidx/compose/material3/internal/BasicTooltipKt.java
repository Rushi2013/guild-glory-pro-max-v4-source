package androidx.compose.material3.internal;
/* compiled from: BasicTooltip.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a&\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0001\u001a+\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"BasicTooltipState", "Landroidx/compose/material3/TooltipState;", "initialIsVisible", "", "isPersistent", "mutatorMutex", "Landroidx/compose/foundation/MutatorMutex;", "rememberBasicTooltipState", "(ZZLandroidx/compose/foundation/MutatorMutex;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material3/TooltipState;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BasicTooltipKt {
    public static final androidx.compose.material3.TooltipState BasicTooltipState(boolean r1, boolean r2, androidx.compose.foundation.MutatorMutex r3) {
            androidx.compose.material3.internal.BasicTooltipStateImpl r0 = new androidx.compose.material3.internal.BasicTooltipStateImpl
            r0.<init>(r1, r2, r3)
            androidx.compose.material3.TooltipState r0 = (androidx.compose.material3.TooltipState) r0
            return r0
    }

    public static /* synthetic */ androidx.compose.material3.TooltipState BasicTooltipState$default(boolean r0, boolean r1, androidx.compose.foundation.MutatorMutex r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L5
            r0 = 0
        L5:
            r4 = r3 & 2
            if (r4 == 0) goto La
            r1 = 1
        La:
            r3 = r3 & 4
            if (r3 == 0) goto L14
            androidx.compose.material3.internal.BasicTooltipDefaults r2 = androidx.compose.material3.internal.BasicTooltipDefaults.INSTANCE
            androidx.compose.foundation.MutatorMutex r2 = r2.getGlobalMutatorMutex()
        L14:
            androidx.compose.material3.TooltipState r0 = BasicTooltipState(r0, r1, r2)
            return r0
    }

    public static final androidx.compose.material3.TooltipState rememberBasicTooltipState(boolean r4, boolean r5, androidx.compose.foundation.MutatorMutex r6, androidx.compose.runtime.Composer r7, int r8, int r9) {
            java.lang.String r0 = "C(rememberBasicTooltipState)88@4062L215:BasicTooltip.kt#mqatfk"
            r1 = -1483057531(0xffffffffa79a5685, float:-4.283739E-15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r1, r0)
            r0 = r9 & 1
            r2 = 0
            if (r0 == 0) goto Le
            r4 = r2
        Le:
            r0 = r9 & 2
            r3 = 1
            if (r0 == 0) goto L14
            r5 = r3
        L14:
            r9 = r9 & 4
            if (r9 == 0) goto L1e
            androidx.compose.material3.internal.BasicTooltipDefaults r6 = androidx.compose.material3.internal.BasicTooltipDefaults.INSTANCE
            androidx.compose.foundation.MutatorMutex r6 = r6.getGlobalMutatorMutex()
        L1e:
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L2a
            r9 = -1
            java.lang.String r0 = "androidx.compose.material3.internal.rememberBasicTooltipState (BasicTooltip.kt:88)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r8, r9, r0)
        L2a:
            r9 = -1300278280(0xffffffffb27f53f8, float:-1.4862046E-8)
            java.lang.String r0 = "CC(remember):BasicTooltip.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r9, r0)
            r9 = r8 & 112(0x70, float:1.57E-43)
            r9 = r9 ^ 48
            r0 = 32
            if (r9 <= r0) goto L40
            boolean r9 = r7.changed(r5)
            if (r9 != 0) goto L44
        L40:
            r9 = r8 & 48
            if (r9 != r0) goto L46
        L44:
            r9 = r3
            goto L47
        L46:
            r9 = r2
        L47:
            r0 = r8 & 896(0x380, float:1.256E-42)
            r0 = r0 ^ 384(0x180, float:5.38E-43)
            r1 = 256(0x100, float:3.59E-43)
            if (r0 <= r1) goto L55
            boolean r0 = r7.changed(r6)
            if (r0 != 0) goto L59
        L55:
            r8 = r8 & 384(0x180, float:5.38E-43)
            if (r8 != r1) goto L5a
        L59:
            r2 = r3
        L5a:
            r8 = r9 | r2
            java.lang.Object r9 = r7.rememberedValue()
            if (r8 != 0) goto L6a
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r9 != r8) goto L72
        L6a:
            androidx.compose.material3.internal.BasicTooltipStateImpl r9 = new androidx.compose.material3.internal.BasicTooltipStateImpl
            r9.<init>(r4, r5, r6)
            r7.updateRememberedValue(r9)
        L72:
            androidx.compose.material3.internal.BasicTooltipStateImpl r9 = (androidx.compose.material3.internal.BasicTooltipStateImpl) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L80
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L80:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.material3.TooltipState r9 = (androidx.compose.material3.TooltipState) r9
            return r9
    }
}
