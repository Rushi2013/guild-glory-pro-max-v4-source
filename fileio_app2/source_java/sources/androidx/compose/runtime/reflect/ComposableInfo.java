package androidx.compose.runtime.reflect;
/* compiled from: ComposableMethod.jvm.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Landroidx/compose/runtime/reflect/ComposableInfo;", "", "isComposable", "", "realParamsCount", "", "changedParams", "defaultParams", "(ZIII)V", "getChangedParams", "()I", "getDefaultParams", "()Z", "getRealParamsCount", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ComposableInfo {
    public static final int $stable = 0;
    private final int changedParams;
    private final int defaultParams;
    private final boolean isComposable;
    private final int realParamsCount;

    static {
            return
    }

    public ComposableInfo(boolean r1, int r2, int r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.isComposable = r1
            r0.realParamsCount = r2
            r0.changedParams = r3
            r0.defaultParams = r4
            return
    }

    public static /* synthetic */ androidx.compose.runtime.reflect.ComposableInfo copy$default(androidx.compose.runtime.reflect.ComposableInfo r0, boolean r1, int r2, int r3, int r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            boolean r1 = r0.isComposable
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            int r2 = r0.realParamsCount
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            int r3 = r0.changedParams
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            int r4 = r0.defaultParams
        L18:
            androidx.compose.runtime.reflect.ComposableInfo r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public final boolean component1() {
            r1 = this;
            boolean r0 = r1.isComposable
            return r0
    }

    public final int component2() {
            r1 = this;
            int r0 = r1.realParamsCount
            return r0
    }

    public final int component3() {
            r1 = this;
            int r0 = r1.changedParams
            return r0
    }

    public final int component4() {
            r1 = this;
            int r0 = r1.defaultParams
            return r0
    }

    public final androidx.compose.runtime.reflect.ComposableInfo copy(boolean r2, int r3, int r4, int r5) {
            r1 = this;
            androidx.compose.runtime.reflect.ComposableInfo r0 = new androidx.compose.runtime.reflect.ComposableInfo
            r0.<init>(r2, r3, r4, r5)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.runtime.reflect.ComposableInfo
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.runtime.reflect.ComposableInfo r5 = (androidx.compose.runtime.reflect.ComposableInfo) r5
            boolean r1 = r4.isComposable
            boolean r3 = r5.isComposable
            if (r1 == r3) goto L13
            return r2
        L13:
            int r1 = r4.realParamsCount
            int r3 = r5.realParamsCount
            if (r1 == r3) goto L1a
            return r2
        L1a:
            int r1 = r4.changedParams
            int r3 = r5.changedParams
            if (r1 == r3) goto L21
            return r2
        L21:
            int r1 = r4.defaultParams
            int r5 = r5.defaultParams
            if (r1 == r5) goto L28
            return r2
        L28:
            return r0
    }

    public final int getChangedParams() {
            r1 = this;
            int r0 = r1.changedParams
            return r0
    }

    public final int getDefaultParams() {
            r1 = this;
            int r0 = r1.defaultParams
            return r0
    }

    public final int getRealParamsCount() {
            r1 = this;
            int r0 = r1.realParamsCount
            return r0
    }

    public int hashCode() {
            r2 = this;
            boolean r0 = r2.isComposable
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            int r1 = r2.realParamsCount
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.changedParams
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.defaultParams
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public final boolean isComposable() {
            r1 = this;
            boolean r0 = r1.isComposable
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ComposableInfo(isComposable="
            r0.<init>(r1)
            boolean r1 = r2.isComposable
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", realParamsCount="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.realParamsCount
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", changedParams="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.changedParams
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", defaultParams="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.defaultParams
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
