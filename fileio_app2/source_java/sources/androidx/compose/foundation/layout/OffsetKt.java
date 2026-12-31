package androidx.compose.foundation.layout;
/* compiled from: Offset.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a#\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a*\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a#\u0010\u0002\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u001a*\u0010\u0002\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, d2 = {"absoluteOffset", "Landroidx/compose/ui/Modifier;", "offset", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/unit/IntOffset;", "Lkotlin/ExtensionFunctionType;", "x", "Landroidx/compose/ui/unit/Dp;", "y", "absoluteOffset-VpY3zN4", "(Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;", "offset-VpY3zN4", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class OffsetKt {
    public static final androidx.compose.ui.Modifier absoluteOffset(androidx.compose.ui.Modifier r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, androidx.compose.ui.unit.IntOffset> r4) {
            androidx.compose.foundation.layout.OffsetPxElement r0 = new androidx.compose.foundation.layout.OffsetPxElement
            androidx.compose.foundation.layout.OffsetKt$absoluteOffset$2 r1 = new androidx.compose.foundation.layout.OffsetKt$absoluteOffset$2
            r1.<init>(r4)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r2 = 0
            r0.<init>(r4, r2, r1)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r3 = r3.then(r0)
            return r3
    }

    /* renamed from: absoluteOffset-VpY3zN4  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m639absoluteOffsetVpY3zN4(androidx.compose.ui.Modifier r7, float r8, float r9) {
            androidx.compose.foundation.layout.OffsetElement r6 = new androidx.compose.foundation.layout.OffsetElement
            androidx.compose.foundation.layout.OffsetKt$absoluteOffset$1 r0 = new androidx.compose.foundation.layout.OffsetKt$absoluteOffset$1
            r0.<init>(r8, r9)
            r4 = r0
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5 = 0
            r3 = 0
            r0 = r6
            r1 = r8
            r2 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            androidx.compose.ui.Modifier r7 = r7.then(r6)
            return r7
    }

    /* renamed from: absoluteOffset-VpY3zN4$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m640absoluteOffsetVpY3zN4$default(androidx.compose.ui.Modifier r1, float r2, float r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto La
            float r2 = (float) r0
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
        La:
            r4 = r4 & 2
            if (r4 == 0) goto L13
            float r3 = (float) r0
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
        L13:
            androidx.compose.ui.Modifier r1 = m639absoluteOffsetVpY3zN4(r1, r2, r3)
            return r1
    }

    public static final androidx.compose.ui.Modifier offset(androidx.compose.ui.Modifier r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, androidx.compose.ui.unit.IntOffset> r4) {
            androidx.compose.foundation.layout.OffsetPxElement r0 = new androidx.compose.foundation.layout.OffsetPxElement
            androidx.compose.foundation.layout.OffsetKt$offset$2 r1 = new androidx.compose.foundation.layout.OffsetKt$offset$2
            r1.<init>(r4)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r2 = 1
            r0.<init>(r4, r2, r1)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r3 = r3.then(r0)
            return r3
    }

    /* renamed from: offset-VpY3zN4  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m641offsetVpY3zN4(androidx.compose.ui.Modifier r7, float r8, float r9) {
            androidx.compose.foundation.layout.OffsetElement r6 = new androidx.compose.foundation.layout.OffsetElement
            androidx.compose.foundation.layout.OffsetKt$offset$1 r0 = new androidx.compose.foundation.layout.OffsetKt$offset$1
            r0.<init>(r8, r9)
            r4 = r0
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5 = 0
            r3 = 1
            r0 = r6
            r1 = r8
            r2 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            androidx.compose.ui.Modifier r7 = r7.then(r6)
            return r7
    }

    /* renamed from: offset-VpY3zN4$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m642offsetVpY3zN4$default(androidx.compose.ui.Modifier r1, float r2, float r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto La
            float r2 = (float) r0
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
        La:
            r4 = r4 & 2
            if (r4 == 0) goto L13
            float r3 = (float) r0
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
        L13:
            androidx.compose.ui.Modifier r1 = m641offsetVpY3zN4(r1, r2, r3)
            return r1
    }
}
