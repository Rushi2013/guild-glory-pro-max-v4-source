package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridState.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a!\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"rememberLazyStaggeredGridState", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "initialFirstVisibleItemIndex", "", "initialFirstVisibleItemScrollOffset", "(IILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyStaggeredGridStateKt {
    public static final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState rememberLazyStaggeredGridState(int r10, int r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            java.lang.String r0 = "C(rememberLazyStaggeredGridState)73@3626L139,73@3571L194:LazyStaggeredGridState.kt#fzvcnm"
            r1 = 161145796(0x99ae3c4, float:3.728834E-33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r0)
            r0 = r14 & 1
            r2 = 0
            if (r0 == 0) goto Le
            r10 = r2
        Le:
            r14 = r14 & 2
            if (r14 == 0) goto L13
            r11 = r2
        L13:
            boolean r14 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r14 == 0) goto L1f
            r14 = -1
            java.lang.String r0 = "androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridState (LazyStaggeredGridState.kt:73)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r13, r14, r0)
        L1f:
            java.lang.Object[] r3 = new java.lang.Object[r2]
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$Companion r14 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState.Companion
            androidx.compose.runtime.saveable.Saver r4 = r14.getSaver()
            r14 = -1334922713(0xffffffffb06eb227, float:-8.6837065E-10)
            java.lang.String r0 = "CC(remember):LazyStaggeredGridState.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r14, r0)
            r14 = r13 & 14
            r14 = r14 ^ 6
            r0 = 4
            r1 = 1
            if (r14 <= r0) goto L3d
            boolean r14 = r12.changed(r10)
            if (r14 != 0) goto L41
        L3d:
            r14 = r13 & 6
            if (r14 != r0) goto L43
        L41:
            r14 = r1
            goto L44
        L43:
            r14 = r2
        L44:
            r0 = r13 & 112(0x70, float:1.57E-43)
            r0 = r0 ^ 48
            r5 = 32
            if (r0 <= r5) goto L52
            boolean r0 = r12.changed(r11)
            if (r0 != 0) goto L56
        L52:
            r13 = r13 & 48
            if (r13 != r5) goto L57
        L56:
            r2 = r1
        L57:
            r13 = r14 | r2
            java.lang.Object r14 = r12.rememberedValue()
            if (r13 != 0) goto L67
            androidx.compose.runtime.Composer$Companion r13 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r13 = r13.getEmpty()
            if (r14 != r13) goto L72
        L67:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt$rememberLazyStaggeredGridState$1$1 r13 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt$rememberLazyStaggeredGridState$1$1
            r13.<init>(r10, r11)
            r14 = r13
            kotlin.jvm.functions.Function0 r14 = (kotlin.jvm.functions.Function0) r14
            r12.updateRememberedValue(r14)
        L72:
            r6 = r14
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            r8 = 0
            r9 = 4
            r5 = 0
            r7 = r12
            java.lang.Object r10 = androidx.compose.runtime.saveable.RememberSaveableKt.m3426rememberSaveable(r3, r4, r5, r6, r7, r8, r9)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r10 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState) r10
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L8b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L8b:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            return r10
    }
}
