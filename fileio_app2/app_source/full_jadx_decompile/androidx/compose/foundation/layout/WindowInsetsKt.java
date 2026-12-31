package androidx.compose.foundation.layout;
/* compiled from: WindowInsets.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a8\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a.\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\t2\b\b\u0002\u0010\u0004\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\t2\b\b\u0002\u0010\u0006\u001a\u00020\t\u001a\u0012\u0010\n\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0001\u001a\f\u0010\f\u001a\u00020\u0001*\u00020\rH\u0000\u001a\u0011\u0010\u000e\u001a\u00020\r*\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000f\u001a\u0012\u0010\u000e\u001a\u00020\r*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0011\u001a\u0012\u0010\u0012\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0001\u001a\u001c\u0010\u0013\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0015ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0012\u0010\u0018\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0001\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, d2 = {"WindowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "left", "Landroidx/compose/ui/unit/Dp;", "top", "right", "bottom", "WindowInsets-a9UjIt4", "(FFFF)Landroidx/compose/foundation/layout/WindowInsets;", "", "add", "insets", "asInsets", "Landroidx/compose/foundation/layout/PaddingValues;", "asPaddingValues", "(Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/PaddingValues;", "density", "Landroidx/compose/ui/unit/Density;", "exclude", "only", "sides", "Landroidx/compose/foundation/layout/WindowInsetsSides;", "only-bOOhFvg", "(Landroidx/compose/foundation/layout/WindowInsets;I)Landroidx/compose/foundation/layout/WindowInsets;", "union", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class WindowInsetsKt {
    public static final androidx.compose.foundation.layout.WindowInsets WindowInsets(int r1, int r2, int r3, int r4) {
            androidx.compose.foundation.layout.FixedIntInsets r0 = new androidx.compose.foundation.layout.FixedIntInsets
            r0.<init>(r1, r2, r3, r4)
            androidx.compose.foundation.layout.WindowInsets r0 = (androidx.compose.foundation.layout.WindowInsets) r0
            return r0
    }

    public static /* synthetic */ androidx.compose.foundation.layout.WindowInsets WindowInsets$default(int r1, int r2, int r3, int r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto L6
            r1 = r0
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lb
            r2 = r0
        Lb:
            r6 = r5 & 4
            if (r6 == 0) goto L10
            r3 = r0
        L10:
            r5 = r5 & 8
            if (r5 == 0) goto L15
            r4 = r0
        L15:
            androidx.compose.foundation.layout.WindowInsets r1 = WindowInsets(r1, r2, r3, r4)
            return r1
    }

    /* renamed from: WindowInsets-a9UjIt4  reason: not valid java name */
    public static final androidx.compose.foundation.layout.WindowInsets m750WindowInsetsa9UjIt4(float r7, float r8, float r9, float r10) {
            androidx.compose.foundation.layout.FixedDpInsets r6 = new androidx.compose.foundation.layout.FixedDpInsets
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.compose.foundation.layout.WindowInsets r6 = (androidx.compose.foundation.layout.WindowInsets) r6
            return r6
    }

    /* renamed from: WindowInsets-a9UjIt4$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.layout.WindowInsets m751WindowInsetsa9UjIt4$default(float r1, float r2, float r3, float r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto La
            float r1 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
        La:
            r6 = r5 & 2
            if (r6 == 0) goto L13
            float r2 = (float) r0
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
        L13:
            r6 = r5 & 4
            if (r6 == 0) goto L1c
            float r3 = (float) r0
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
        L1c:
            r5 = r5 & 8
            if (r5 == 0) goto L25
            float r4 = (float) r0
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r4)
        L25:
            androidx.compose.foundation.layout.WindowInsets r1 = m750WindowInsetsa9UjIt4(r1, r2, r3, r4)
            return r1
    }

    public static final androidx.compose.foundation.layout.WindowInsets add(androidx.compose.foundation.layout.WindowInsets r1, androidx.compose.foundation.layout.WindowInsets r2) {
            androidx.compose.foundation.layout.AddedInsets r0 = new androidx.compose.foundation.layout.AddedInsets
            r0.<init>(r1, r2)
            androidx.compose.foundation.layout.WindowInsets r0 = (androidx.compose.foundation.layout.WindowInsets) r0
            return r0
    }

    public static final androidx.compose.foundation.layout.WindowInsets asInsets(androidx.compose.foundation.layout.PaddingValues r1) {
            androidx.compose.foundation.layout.PaddingValuesInsets r0 = new androidx.compose.foundation.layout.PaddingValuesInsets
            r0.<init>(r1)
            androidx.compose.foundation.layout.WindowInsets r0 = (androidx.compose.foundation.layout.WindowInsets) r0
            return r0
    }

    public static final androidx.compose.foundation.layout.PaddingValues asPaddingValues(androidx.compose.foundation.layout.WindowInsets r3, androidx.compose.runtime.Composer r4, int r5) {
            java.lang.String r0 = "C(asPaddingValues)244@9228L7:WindowInsets.kt#2w3rfo"
            r1 = -1485016250(0xffffffffa77c7346, float:-3.5034515E-15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.layout.asPaddingValues (WindowInsets.kt:244)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.foundation.layout.InsetsPaddingValues r5 = new androidx.compose.foundation.layout.InsetsPaddingValues
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r2 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r2)
            java.lang.Object r0 = r4.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.ui.unit.Density r0 = (androidx.compose.ui.unit.Density) r0
            r5.<init>(r3, r0)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L39
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L39:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.foundation.layout.PaddingValues r5 = (androidx.compose.foundation.layout.PaddingValues) r5
            return r5
    }

    public static final androidx.compose.foundation.layout.PaddingValues asPaddingValues(androidx.compose.foundation.layout.WindowInsets r1, androidx.compose.ui.unit.Density r2) {
            androidx.compose.foundation.layout.InsetsPaddingValues r0 = new androidx.compose.foundation.layout.InsetsPaddingValues
            r0.<init>(r1, r2)
            androidx.compose.foundation.layout.PaddingValues r0 = (androidx.compose.foundation.layout.PaddingValues) r0
            return r0
    }

    public static final androidx.compose.foundation.layout.WindowInsets exclude(androidx.compose.foundation.layout.WindowInsets r1, androidx.compose.foundation.layout.WindowInsets r2) {
            androidx.compose.foundation.layout.ExcludeInsets r0 = new androidx.compose.foundation.layout.ExcludeInsets
            r0.<init>(r1, r2)
            androidx.compose.foundation.layout.WindowInsets r0 = (androidx.compose.foundation.layout.WindowInsets) r0
            return r0
    }

    /* renamed from: only-bOOhFvg  reason: not valid java name */
    public static final androidx.compose.foundation.layout.WindowInsets m752onlybOOhFvg(androidx.compose.foundation.layout.WindowInsets r2, int r3) {
            androidx.compose.foundation.layout.LimitInsets r0 = new androidx.compose.foundation.layout.LimitInsets
            r1 = 0
            r0.<init>(r2, r3, r1)
            androidx.compose.foundation.layout.WindowInsets r0 = (androidx.compose.foundation.layout.WindowInsets) r0
            return r0
    }

    public static final androidx.compose.foundation.layout.WindowInsets union(androidx.compose.foundation.layout.WindowInsets r1, androidx.compose.foundation.layout.WindowInsets r2) {
            androidx.compose.foundation.layout.UnionInsets r0 = new androidx.compose.foundation.layout.UnionInsets
            r0.<init>(r1, r2)
            androidx.compose.foundation.layout.WindowInsets r0 = (androidx.compose.foundation.layout.WindowInsets) r0
            return r0
    }
}
