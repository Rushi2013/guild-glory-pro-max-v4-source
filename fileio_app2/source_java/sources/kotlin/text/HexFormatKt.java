package kotlin.text;
/* compiled from: HexFormat.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0000\u001a%\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000\u001a\f\u0010\u0007\u001a\u00020\b*\u00020\tH\u0002\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\n"}, d2 = {"HexFormat", "Lkotlin/text/HexFormat;", "builderAction", "Lkotlin/Function1;", "Lkotlin/text/HexFormat$Builder;", "", "Lkotlin/ExtensionFunctionType;", "isCaseSensitive", "", "", "kotlin-stdlib"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class HexFormatKt {
    private static final kotlin.text.HexFormat HexFormat(kotlin.jvm.functions.Function1<? super kotlin.text.HexFormat.Builder, kotlin.Unit> r1) {
            java.lang.String r0 = "builderAction"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            kotlin.text.HexFormat$Builder r0 = new kotlin.text.HexFormat$Builder
            r0.<init>()
            r1.invoke(r0)
            kotlin.text.HexFormat r1 = r0.build()
            return r1
    }

    public static final /* synthetic */ boolean access$isCaseSensitive(java.lang.String r0) {
            boolean r0 = isCaseSensitive(r0)
            return r0
    }

    private static final boolean isCaseSensitive(java.lang.String r4) {
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r0 = 0
            r1 = r0
        L4:
            int r2 = r4.length()
            if (r1 >= r2) goto L21
            char r2 = r4.charAt(r1)
            r3 = 128(0x80, float:1.8E-43)
            int r3 = kotlin.jvm.internal.Intrinsics.compare(r2, r3)
            if (r3 >= 0) goto L20
            boolean r2 = java.lang.Character.isLetter(r2)
            if (r2 == 0) goto L1d
            goto L20
        L1d:
            int r1 = r1 + 1
            goto L4
        L20:
            r0 = 1
        L21:
            return r0
    }
}
