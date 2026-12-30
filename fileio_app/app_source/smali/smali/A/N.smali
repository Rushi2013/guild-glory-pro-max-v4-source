.class public final LA/N;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:I

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:LG/S0;

.field public final synthetic k:Lm/d;


# direct methods
.method public constructor <init>(LG/S0;Lm/d;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA/N;->j:LG/S0;

    .line 2
    .line 3
    iput-object p2, p0, LA/N;->k:Lm/d;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lx1/i;-><init>(ILv1/d;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 3

    .line 1
    new-instance v0, LA/N;

    .line 2
    .line 3
    iget-object v1, p0, LA/N;->j:LG/S0;

    .line 4
    .line 5
    iget-object v2, p0, LA/N;->k:Lm/d;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p2}, LA/N;-><init>(LG/S0;Lm/d;Lv1/d;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LA/N;->i:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lw1/a;->d:Lw1/a;

    .line 2
    .line 3
    iget v1, p0, LA/N;->h:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p1

    .line 22
    :cond_1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, LA/N;->i:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, LM1/w;

    .line 28
    .line 29
    new-instance v1, LA/K;

    .line 30
    .line 31
    iget-object v3, p0, LA/N;->j:LG/S0;

    .line 32
    .line 33
    const/4 v4, 0x0

    .line 34
    invoke-direct {v1, v4, v3}, LA/K;-><init>(ILjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    new-instance v3, LG/P0;

    .line 38
    .line 39
    const/4 v4, 0x0

    .line 40
    invoke-direct {v3, v1, v4}, LG/P0;-><init>(Lkotlin/jvm/functions/Function0;Lv1/d;)V

    .line 41
    .line 42
    .line 43
    new-instance v1, LA/Z;

    .line 44
    .line 45
    invoke-direct {v1, v3}, LA/Z;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 46
    .line 47
    .line 48
    new-instance v3, LA/M;

    .line 49
    .line 50
    iget-object v4, p0, LA/N;->k:Lm/d;

    .line 51
    .line 52
    const/4 v5, 0x0

    .line 53
    invoke-direct {v3, v4, p1, v5}, LA/M;-><init>(Ljava/lang/Object;LM1/w;I)V

    .line 54
    .line 55
    .line 56
    iput v2, p0, LA/N;->h:I

    .line 57
    .line 58
    invoke-virtual {v1, v3, p0}, LA/Z;->i(LP1/f;Lv1/d;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    if-ne p1, v0, :cond_2

    .line 63
    .line 64
    return-object v0

    .line 65
    :cond_2
    :goto_0
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 66
    .line 67
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LM1/w;

    .line 2
    .line 3
    check-cast p2, Lv1/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LA/N;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LA/N;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, LA/N;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
