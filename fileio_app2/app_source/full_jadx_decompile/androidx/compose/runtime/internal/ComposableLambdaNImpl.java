package androidx.compose.runtime.internal;
/* compiled from: ComposableLambdaN.jvm.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J(\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0016\u0010\u0012\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\t0\u0013\"\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u0018H\u0002J\u000e\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\tR\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Landroidx/compose/runtime/internal/ComposableLambdaNImpl;", "Landroidx/compose/runtime/internal/ComposableLambdaN;", "key", "", "tracked", "", "arity", "(IZI)V", "_block", "", "getArity", "()I", "getKey", "scope", "Landroidx/compose/runtime/RecomposeScope;", "scopes", "", "invoke", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "realParamCount", "params", "trackRead", "", "composer", "Landroidx/compose/runtime/Composer;", "trackWrite", "update", "block", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ComposableLambdaNImpl implements androidx.compose.runtime.internal.ComposableLambdaN {
    public static final int $stable = 0;
    private java.lang.Object _block;
    private final int arity;
    private final int key;
    private androidx.compose.runtime.RecomposeScope scope;
    private java.util.List<androidx.compose.runtime.RecomposeScope> scopes;
    private final boolean tracked;

    static {
            return
    }

    public ComposableLambdaNImpl(int r1, boolean r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.key = r1
            r0.tracked = r2
            r0.arity = r3
            return
    }

    private final int realParamCount(int r3) {
            r2 = this;
            int r3 = r3 + (-2)
            r0 = 1
        L3:
            int r1 = r0 * 10
            if (r1 >= r3) goto Lc
            int r3 = r3 + (-1)
            int r0 = r0 + 1
            goto L3
        Lc:
            return r3
    }

    private final void trackRead(androidx.compose.runtime.Composer r5) {
            r4 = this;
            boolean r0 = r4.tracked
            if (r0 == 0) goto L46
            androidx.compose.runtime.RecomposeScope r0 = r5.getRecomposeScope()
            if (r0 == 0) goto L46
            r5.recordUsed(r0)
            androidx.compose.runtime.RecomposeScope r5 = r4.scope
            boolean r5 = androidx.compose.runtime.internal.ComposableLambdaKt.replacableWith(r5, r0)
            if (r5 == 0) goto L18
            r4.scope = r0
            goto L46
        L18:
            java.util.List<androidx.compose.runtime.RecomposeScope> r5 = r4.scopes
            if (r5 != 0) goto L29
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.List r5 = (java.util.List) r5
            r4.scopes = r5
            r5.add(r0)
            goto L46
        L29:
            int r1 = r5.size()
            r2 = 0
        L2e:
            if (r2 >= r1) goto L43
            java.lang.Object r3 = r5.get(r2)
            androidx.compose.runtime.RecomposeScope r3 = (androidx.compose.runtime.RecomposeScope) r3
            boolean r3 = androidx.compose.runtime.internal.ComposableLambdaKt.replacableWith(r3, r0)
            if (r3 == 0) goto L40
            r5.set(r2, r0)
            return
        L40:
            int r2 = r2 + 1
            goto L2e
        L43:
            r5.add(r0)
        L46:
            return
    }

    private final void trackWrite() {
            r4 = this;
            boolean r0 = r4.tracked
            if (r0 == 0) goto L28
            androidx.compose.runtime.RecomposeScope r0 = r4.scope
            if (r0 == 0) goto Le
            r0.invalidate()
            r0 = 0
            r4.scope = r0
        Le:
            java.util.List<androidx.compose.runtime.RecomposeScope> r0 = r4.scopes
            if (r0 == 0) goto L28
            int r1 = r0.size()
            r2 = 0
        L17:
            if (r2 >= r1) goto L25
            java.lang.Object r3 = r0.get(r2)
            androidx.compose.runtime.RecomposeScope r3 = (androidx.compose.runtime.RecomposeScope) r3
            r3.invalidate()
            int r2 = r2 + 1
            goto L17
        L25:
            r0.clear()
        L28:
            return
    }

    @Override // kotlin.jvm.functions.FunctionN, kotlin.jvm.internal.FunctionBase
    public int getArity() {
            r1 = this;
            int r0 = r1.arity
            return r0
    }

    public final int getKey() {
            r1 = this;
            int r0 = r1.key
            return r0
    }

    @Override // kotlin.jvm.functions.FunctionN
    public java.lang.Object invoke(java.lang.Object... r8) {
            r7 = this;
            int r0 = r8.length
            int r0 = r7.realParamCount(r0)
            r1 = r8[r0]
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.Composer"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            androidx.compose.runtime.Composer r1 = (androidx.compose.runtime.Composer) r1
            int r2 = r8.length
            int r2 = r2 + (-1)
            r3 = 0
            kotlin.ranges.IntRange r2 = kotlin.ranges.RangesKt.until(r3, r2)
            java.util.List r2 = kotlin.collections.ArraysKt.slice(r8, r2)
            java.util.Collection r2 = (java.util.Collection) r2
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.Object[] r2 = r2.toArray(r3)
            int r3 = r8.length
            int r3 = r3 + (-1)
            r3 = r8[r3]
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r4)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r4 = r7.key
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r4)
            r7.trackRead(r1)
            boolean r4 = r1.changed(r7)
            if (r4 == 0) goto L46
            int r4 = androidx.compose.runtime.internal.ComposableLambdaKt.differentBits(r0)
            goto L4a
        L46:
            int r4 = androidx.compose.runtime.internal.ComposableLambdaKt.sameBits(r0)
        L4a:
            r3 = r3 | r4
            java.lang.Object r4 = r7._block
            java.lang.String r5 = "null cannot be cast to non-null type kotlin.jvm.functions.FunctionN<*>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r5)
            kotlin.jvm.functions.FunctionN r4 = (kotlin.jvm.functions.FunctionN) r4
            kotlin.jvm.internal.SpreadBuilder r5 = new kotlin.jvm.internal.SpreadBuilder
            r6 = 2
            r5.<init>(r6)
            r5.addSpread(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            r5.add(r2)
            int r2 = r5.size()
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.Object[] r2 = r5.toArray(r2)
            java.lang.Object r2 = r4.invoke(r2)
            androidx.compose.runtime.ScopeUpdateScope r1 = r1.endRestartGroup()
            if (r1 == 0) goto L82
            androidx.compose.runtime.internal.ComposableLambdaNImpl$invoke$1 r3 = new androidx.compose.runtime.internal.ComposableLambdaNImpl$invoke$1
            r3.<init>(r8, r0, r7)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r1.updateScope(r3)
        L82:
            return r2
    }

    public final void update(java.lang.Object r3) {
            r2 = this;
            java.lang.Object r0 = r2._block
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L1d
            java.lang.Object r0 = r2._block
            if (r0 != 0) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.jvm.functions.FunctionN<*>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r1)
            kotlin.jvm.functions.FunctionN r3 = (kotlin.jvm.functions.FunctionN) r3
            r2._block = r3
            if (r0 != 0) goto L1d
            r2.trackWrite()
        L1d:
            return
    }
}
