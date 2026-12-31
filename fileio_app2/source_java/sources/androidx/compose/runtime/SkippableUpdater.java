package androidx.compose.runtime;
/* compiled from: Composer.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0016\u001a\u00020\u00172\u001d\u0010\u0018\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001a\u0012\u0004\u0012\u00020\u00170\u0019¢\u0006\u0002\b\u001bH\u0086\b¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0003\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\b\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u001e"}, d2 = {"Landroidx/compose/runtime/SkippableUpdater;", "T", "", "composer", "Landroidx/compose/runtime/Composer;", "constructor-impl", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/Composer;", "getComposer$annotations", "()V", "equals", "", "other", "equals-impl", "(Landroidx/compose/runtime/Composer;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Landroidx/compose/runtime/Composer;)I", "toString", "", "toString-impl", "(Landroidx/compose/runtime/Composer;)Ljava/lang/String;", "update", "", "block", "Lkotlin/Function1;", "Landroidx/compose/runtime/Updater;", "Lkotlin/ExtensionFunctionType;", "update-impl", "(Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SkippableUpdater<T> {
    private final androidx.compose.runtime.Composer composer;

    private /* synthetic */ SkippableUpdater(androidx.compose.runtime.Composer r1) {
            r0 = this;
            r0.<init>()
            r0.composer = r1
            return
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.runtime.SkippableUpdater m3324boximpl(androidx.compose.runtime.Composer r1) {
            androidx.compose.runtime.SkippableUpdater r0 = new androidx.compose.runtime.SkippableUpdater
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static <T> androidx.compose.runtime.Composer m3325constructorimpl(androidx.compose.runtime.Composer r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m3326equalsimpl(androidx.compose.runtime.Composer r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.runtime.SkippableUpdater
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.runtime.SkippableUpdater r3 = (androidx.compose.runtime.SkippableUpdater) r3
            androidx.compose.runtime.Composer r3 = r3.m3331unboximpl()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L13
            return r1
        L13:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m3327equalsimpl0(androidx.compose.runtime.Composer r0, androidx.compose.runtime.Composer r1) {
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            return r0
    }

    public static /* synthetic */ void getComposer$annotations() {
            return
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m3328hashCodeimpl(androidx.compose.runtime.Composer r0) {
            int r0 = r0.hashCode()
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m3329toStringimpl(androidx.compose.runtime.Composer r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SkippableUpdater(composer="
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 41
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
    }

    /* renamed from: update-impl  reason: not valid java name */
    public static final void m3330updateimpl(androidx.compose.runtime.Composer r1, kotlin.jvm.functions.Function1<? super androidx.compose.runtime.Updater<T>, kotlin.Unit> r2) {
            r0 = 509942095(0x1e65194f, float:1.2128393E-20)
            r1.startReplaceableGroup(r0)
            androidx.compose.runtime.Composer r0 = androidx.compose.runtime.Updater.m3333constructorimpl(r1)
            androidx.compose.runtime.Updater r0 = androidx.compose.runtime.Updater.m3332boximpl(r0)
            r2.invoke(r0)
            r1.endReplaceableGroup()
            return
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            androidx.compose.runtime.Composer r0 = r1.composer
            boolean r2 = m3326equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            androidx.compose.runtime.Composer r0 = r1.composer
            int r0 = m3328hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            androidx.compose.runtime.Composer r0 = r1.composer
            java.lang.String r0 = m3329toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ androidx.compose.runtime.Composer m3331unboximpl() {
            r1 = this;
            androidx.compose.runtime.Composer r0 = r1.composer
            return r0
    }
}
