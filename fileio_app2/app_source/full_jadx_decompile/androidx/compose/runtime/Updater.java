package androidx.compose.runtime;
/* compiled from: Composer.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J&\u0010\u0012\u001a\u00020\u00132\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00130\u0015¢\u0006\u0002\b\u0016¢\u0006\u0004\b\u0017\u0010\u0018J&\u0010\u0019\u001a\u00020\u00132\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00130\u0015¢\u0006\u0002\b\u0016¢\u0006\u0004\b\u001a\u0010\u0018JI\u0010\u001b\u001a\u00020\u0013\"\u0004\b\u0001\u0010\u001c2\u0006\u0010\u001d\u001a\u0002H\u001c2,\u0010\u0014\u001a(\u0012\u0004\u0012\u00028\u0000\u0012\u0013\u0012\u0011H\u001c¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00130\u001e¢\u0006\u0002\b\u0016¢\u0006\u0004\b!\u0010\"JH\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u000f2.\b\b\u0010\u0014\u001a(\u0012\u0004\u0012\u00028\u0000\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00130\u001e¢\u0006\u0002\b\u0016H\u0086\b¢\u0006\u0004\b!\u0010#J\u0010\u0010$\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'JI\u0010(\u001a\u00020\u0013\"\u0004\b\u0001\u0010\u001c2\u0006\u0010\u001d\u001a\u0002H\u001c2,\u0010\u0014\u001a(\u0012\u0004\u0012\u00028\u0000\u0012\u0013\u0012\u0011H\u001c¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00130\u001e¢\u0006\u0002\b\u0016¢\u0006\u0004\b)\u0010\"JH\u0010(\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u000f2.\b\b\u0010\u0014\u001a(\u0012\u0004\u0012\u00028\u0000\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00130\u001e¢\u0006\u0002\b\u0016H\u0086\b¢\u0006\u0004\b)\u0010#R\u0016\u0010\u0003\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\b\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006*"}, d2 = {"Landroidx/compose/runtime/Updater;", "T", "", "composer", "Landroidx/compose/runtime/Composer;", "constructor-impl", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/Composer;", "getComposer$annotations", "()V", "equals", "", "other", "equals-impl", "(Landroidx/compose/runtime/Composer;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Landroidx/compose/runtime/Composer;)I", "init", "", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "init-impl", "(Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V", "reconcile", "reconcile-impl", "set", "V", "value", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "set-impl", "(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "(Landroidx/compose/runtime/Composer;ILkotlin/jvm/functions/Function2;)V", "toString", "", "toString-impl", "(Landroidx/compose/runtime/Composer;)Ljava/lang/String;", "update", "update-impl", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Updater<T> {
    private final androidx.compose.runtime.Composer composer;

    private /* synthetic */ Updater(androidx.compose.runtime.Composer r1) {
            r0 = this;
            r0.<init>()
            r0.composer = r1
            return
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.runtime.Updater m3332boximpl(androidx.compose.runtime.Composer r1) {
            androidx.compose.runtime.Updater r0 = new androidx.compose.runtime.Updater
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static <T> androidx.compose.runtime.Composer m3333constructorimpl(androidx.compose.runtime.Composer r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m3334equalsimpl(androidx.compose.runtime.Composer r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.runtime.Updater
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.runtime.Updater r3 = (androidx.compose.runtime.Updater) r3
            androidx.compose.runtime.Composer r3 = r3.m3344unboximpl()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L13
            return r1
        L13:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m3335equalsimpl0(androidx.compose.runtime.Composer r0, androidx.compose.runtime.Composer r1) {
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            return r0
    }

    public static /* synthetic */ void getComposer$annotations() {
            return
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m3336hashCodeimpl(androidx.compose.runtime.Composer r0) {
            int r0 = r0.hashCode()
            return r0
    }

    /* renamed from: init-impl  reason: not valid java name */
    public static final void m3337initimpl(androidx.compose.runtime.Composer r2, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r3) {
            boolean r0 = r2.getInserting()
            if (r0 == 0) goto L12
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            androidx.compose.runtime.Updater$init$1 r1 = new androidx.compose.runtime.Updater$init$1
            r1.<init>(r3)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r2.apply(r0, r1)
        L12:
            return
    }

    /* renamed from: reconcile-impl  reason: not valid java name */
    public static final void m3338reconcileimpl(androidx.compose.runtime.Composer r2, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r3) {
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            androidx.compose.runtime.Updater$reconcile$1 r1 = new androidx.compose.runtime.Updater$reconcile$1
            r1.<init>(r3)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r2.apply(r0, r1)
            return
    }

    /* renamed from: set-impl  reason: not valid java name */
    public static final void m3339setimpl(androidx.compose.runtime.Composer r2, int r3, kotlin.jvm.functions.Function2<? super T, ? super java.lang.Integer, kotlin.Unit> r4) {
            boolean r0 = r2.getInserting()
            if (r0 != 0) goto L14
            java.lang.Object r0 = r2.rememberedValue()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L22
        L14:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r2.updateRememberedValue(r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.apply(r3, r4)
        L22:
            return
    }

    /* renamed from: set-impl  reason: not valid java name */
    public static final <V> void m3340setimpl(androidx.compose.runtime.Composer r1, V r2, kotlin.jvm.functions.Function2<? super T, ? super V, kotlin.Unit> r3) {
            boolean r0 = r1.getInserting()
            if (r0 != 0) goto L10
            java.lang.Object r0 = r1.rememberedValue()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L16
        L10:
            r1.updateRememberedValue(r2)
            r1.apply(r2, r3)
        L16:
            return
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m3341toStringimpl(androidx.compose.runtime.Composer r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Updater(composer="
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 41
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
    }

    /* renamed from: update-impl  reason: not valid java name */
    public static final void m3342updateimpl(androidx.compose.runtime.Composer r3, int r4, kotlin.jvm.functions.Function2<? super T, ? super java.lang.Integer, kotlin.Unit> r5) {
            boolean r0 = r3.getInserting()
            if (r0 != 0) goto L14
            java.lang.Object r1 = r3.rememberedValue()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L24
        L14:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            r3.updateRememberedValue(r1)
            if (r0 != 0) goto L24
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.apply(r4, r5)
        L24:
            return
    }

    /* renamed from: update-impl  reason: not valid java name */
    public static final <V> void m3343updateimpl(androidx.compose.runtime.Composer r2, V r3, kotlin.jvm.functions.Function2<? super T, ? super V, kotlin.Unit> r4) {
            boolean r0 = r2.getInserting()
            if (r0 != 0) goto L10
            java.lang.Object r1 = r2.rememberedValue()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L18
        L10:
            r2.updateRememberedValue(r3)
            if (r0 != 0) goto L18
            r2.apply(r3, r4)
        L18:
            return
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            androidx.compose.runtime.Composer r0 = r1.composer
            boolean r2 = m3334equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            androidx.compose.runtime.Composer r0 = r1.composer
            int r0 = m3336hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            androidx.compose.runtime.Composer r0 = r1.composer
            java.lang.String r0 = m3341toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ androidx.compose.runtime.Composer m3344unboximpl() {
            r1 = this;
            androidx.compose.runtime.Composer r0 = r1.composer
            return r0
    }
}
