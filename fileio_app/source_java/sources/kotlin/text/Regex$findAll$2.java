package kotlin.text;
/* compiled from: Regex.kt */
@kotlin.Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
/* synthetic */ class Regex$findAll$2 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<kotlin.text.MatchResult, kotlin.text.MatchResult> {
    public static final kotlin.text.Regex$findAll$2 INSTANCE = null;

    static {
            kotlin.text.Regex$findAll$2 r0 = new kotlin.text.Regex$findAll$2
            r0.<init>()
            kotlin.text.Regex$findAll$2.INSTANCE = r0
            return
    }

    Regex$findAll$2() {
            r6 = this;
            r1 = 1
            java.lang.Class<kotlin.text.MatchResult> r2 = kotlin.text.MatchResult.class
            java.lang.String r3 = "next"
            java.lang.String r4 = "next()Lkotlin/text/MatchResult;"
            r5 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ kotlin.text.MatchResult invoke(kotlin.text.MatchResult r2) {
            r1 = this;
            r0 = r2
            kotlin.text.MatchResult r0 = (kotlin.text.MatchResult) r0
            kotlin.text.MatchResult r0 = r1.invoke2(r0)
            return r0
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final kotlin.text.MatchResult invoke2(kotlin.text.MatchResult r2) {
            r1 = this;
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            kotlin.text.MatchResult r0 = r2.next()
            return r0
    }
}
