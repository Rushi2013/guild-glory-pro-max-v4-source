.class public final Lw/i0;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:I

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:LR1/d;

.field public final synthetic k:LG/c0;

.field public final synthetic l:Lq/i;

.field public final synthetic m:LG/c0;


# direct methods
.method public constructor <init>(LR1/d;LG/c0;Lq/i;LG/c0;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw/i0;->j:LR1/d;

    .line 2
    .line 3
    iput-object p2, p0, Lw/i0;->k:LG/c0;

    .line 4
    .line 5
    iput-object p3, p0, Lw/i0;->l:Lq/i;

    .line 6
    .line 7
    iput-object p4, p0, Lw/i0;->m:LG/c0;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lx1/i;-><init>(ILv1/d;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 7

    .line 1
    new-instance v6, Lw/i0;

    .line 2
    .line 3
    iget-object v4, p0, Lw/i0;->m:LG/c0;

    .line 4
    .line 5
    iget-object v1, p0, Lw/i0;->j:LR1/d;

    .line 6
    .line 7
    iget-object v2, p0, Lw/i0;->k:LG/c0;

    .line 8
    .line 9
    iget-object v3, p0, Lw/i0;->l:Lq/i;

    .line 10
    .line 11
    move-object v0, v6

    .line 12
    move-object v5, p2

    .line 13
    invoke-direct/range {v0 .. v5}, Lw/i0;-><init>(LR1/d;LG/c0;Lq/i;LG/c0;Lv1/d;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, v6, Lw/i0;->i:Ljava/lang/Object;

    .line 17
    .line 18
    return-object v6
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lw1/a;->d:Lw1/a;

    .line 2
    .line 3
    iget v1, p0, Lw/i0;->h:I

    .line 4
    .line 5
    sget-object v2, Lr1/m;->a:Lr1/m;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v3, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lw/i0;->i:Ljava/lang/Object;

    .line 28
    .line 29
    move-object v5, p1

    .line 30
    check-cast v5, Lk0/C;

    .line 31
    .line 32
    new-instance v6, Lw/h0;

    .line 33
    .line 34
    iget-object p1, p0, Lw/i0;->j:LR1/d;

    .line 35
    .line 36
    iget-object v1, p0, Lw/i0;->k:LG/c0;

    .line 37
    .line 38
    iget-object v4, p0, Lw/i0;->l:Lq/i;

    .line 39
    .line 40
    const/4 v7, 0x0

    .line 41
    invoke-direct {v6, p1, v1, v4, v7}, Lw/h0;-><init>(LR1/d;LG/c0;Lq/i;Lv1/d;)V

    .line 42
    .line 43
    .line 44
    new-instance v7, Lp/n0;

    .line 45
    .line 46
    iget-object p1, p0, Lw/i0;->m:LG/c0;

    .line 47
    .line 48
    const/4 v1, 0x2

    .line 49
    invoke-direct {v7, p1, v1}, Lp/n0;-><init>(LG/c0;I)V

    .line 50
    .line 51
    .line 52
    iput v3, p0, Lw/i0;->h:I

    .line 53
    .line 54
    sget-object p1, Lp/U0;->a:Lp/v0;

    .line 55
    .line 56
    new-instance v8, Lp/Q;

    .line 57
    .line 58
    invoke-direct {v8, v5}, Lp/Q;-><init>(LL0/b;)V

    .line 59
    .line 60
    .line 61
    new-instance p1, Lp/E0;

    .line 62
    .line 63
    const/4 v9, 0x0

    .line 64
    move-object v4, p1

    .line 65
    invoke-direct/range {v4 .. v9}, Lp/E0;-><init>(Lk0/C;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lp/Q;Lv1/d;)V

    .line 66
    .line 67
    .line 68
    invoke-static {p1, p0}, LM1/x;->d(Lkotlin/jvm/functions/Function2;Lv1/d;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-ne p1, v0, :cond_2

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_2
    move-object p1, v2

    .line 76
    :goto_0
    if-ne p1, v0, :cond_3

    .line 77
    .line 78
    return-object v0

    .line 79
    :cond_3
    :goto_1
    return-object v2
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lk0/C;

    .line 2
    .line 3
    check-cast p2, Lv1/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lw/i0;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lw/i0;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lw/i0;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
