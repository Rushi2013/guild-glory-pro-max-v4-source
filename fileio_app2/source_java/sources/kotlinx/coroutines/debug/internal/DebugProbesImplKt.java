package kotlinx.coroutines.debug.internal;
/* compiled from: DebugProbesImpl.kt */
@kotlin.Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0002¨\u0006\u0002"}, d2 = {"repr", "", "kotlinx-coroutines-core"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class DebugProbesImplKt {
    public static final /* synthetic */ java.lang.String access$repr(java.lang.String r0) {
            java.lang.String r0 = repr(r0)
            return r0
    }

    private static final java.lang.String repr(java.lang.String r5) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "\""
            r0.<init>(r1)
            int r1 = r5.length()
            r2 = 0
        Lc:
            r3 = 34
            if (r2 >= r1) goto L54
            char r4 = r5.charAt(r2)
            if (r4 != r3) goto L1c
            java.lang.String r3 = "\\\""
            r0.append(r3)
            goto L51
        L1c:
            r3 = 92
            if (r4 != r3) goto L26
            java.lang.String r3 = "\\\\"
            r0.append(r3)
            goto L51
        L26:
            r3 = 8
            if (r4 != r3) goto L30
            java.lang.String r3 = "\\b"
            r0.append(r3)
            goto L51
        L30:
            r3 = 10
            if (r4 != r3) goto L3a
            java.lang.String r3 = "\\n"
            r0.append(r3)
            goto L51
        L3a:
            r3 = 13
            if (r4 != r3) goto L44
            java.lang.String r3 = "\\r"
            r0.append(r3)
            goto L51
        L44:
            r3 = 9
            if (r4 != r3) goto L4e
            java.lang.String r3 = "\\t"
            r0.append(r3)
            goto L51
        L4e:
            r0.append(r4)
        L51:
            int r2 = r2 + 1
            goto Lc
        L54:
            r0.append(r3)
            java.lang.String r5 = r0.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            return r5
    }
}
