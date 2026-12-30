.class public final LQ1/n;
.super LQ1/h;
.source "SourceFile"


# instance fields
.field public final h:Lx1/i;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function3;LP1/e;Lv1/i;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p2, p3, p4, p5}, LQ1/h;-><init>(LP1/e;Lv1/i;II)V

    .line 2
    .line 3
    .line 4
    check-cast p1, Lx1/i;

    .line 5
    .line 6
    iput-object p1, p0, LQ1/n;->h:Lx1/i;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lv1/i;II)LQ1/h;
    .locals 7

    .line 1
    new-instance v6, LQ1/n;

    .line 2
    .line 3
    iget-object v1, p0, LQ1/n;->h:Lx1/i;

    .line 4
    .line 5
    iget-object v2, p0, LQ1/h;->g:LP1/e;

    .line 6
    .line 7
    move-object v0, v6

    .line 8
    move-object v3, p1

    .line 9
    move v4, p2

    .line 10
    move v5, p3

    .line 11
    invoke-direct/range {v0 .. v5}, LQ1/n;-><init>(Lkotlin/jvm/functions/Function3;LP1/e;Lv1/i;II)V

    .line 12
    .line 13
    .line 14
    return-object v6
.end method

.method public final c(LP1/f;Lx1/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LQ1/m;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v1}, LQ1/m;-><init>(LQ1/n;LP1/f;Lv1/d;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0, p2}, LM1/x;->d(Lkotlin/jvm/functions/Function2;Lv1/d;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    sget-object p2, Lw1/a;->d:Lw1/a;

    .line 12
    .line 13
    if-ne p1, p2, :cond_0

    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 17
    .line 18
    return-object p1
.end method
