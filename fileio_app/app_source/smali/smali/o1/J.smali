.class public final Lo1/J;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:I

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:Lq1/f;

.field public final synthetic k:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Lq1/f;Lkotlin/jvm/functions/Function1;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo1/J;->j:Lq1/f;

    .line 2
    .line 3
    iput-object p2, p0, Lo1/J;->k:Lkotlin/jvm/functions/Function1;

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
    new-instance v0, Lo1/J;

    .line 2
    .line 3
    iget-object v1, p0, Lo1/J;->j:Lq1/f;

    .line 4
    .line 5
    iget-object v2, p0, Lo1/J;->k:Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p2}, Lo1/J;-><init>(Lq1/f;Lkotlin/jvm/functions/Function1;Lv1/d;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lo1/J;->i:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lw1/a;->d:Lw1/a;

    .line 2
    .line 3
    iget v1, p0, Lo1/J;->h:I

    .line 4
    .line 5
    iget-object v2, p0, Lo1/J;->j:Lq1/f;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    if-ne v1, v4, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lo1/J;->i:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, LM1/w;

    .line 16
    .line 17
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p1

    .line 29
    :cond_1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lo1/J;->i:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p1, LM1/w;

    .line 35
    .line 36
    iget-object v1, v2, Lq1/f;->d:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 37
    .line 38
    invoke-virtual {v1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->requestHonorRefresh()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2}, Lq1/f;->k()V

    .line 42
    .line 43
    .line 44
    iget-boolean v1, v2, Lq1/f;->f:Z

    .line 45
    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    iput-boolean v4, v2, Lq1/f;->f:Z

    .line 50
    .line 51
    invoke-static {v2}, Landroidx/lifecycle/J;->g(Landroidx/lifecycle/O;)Li1/a;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    new-instance v5, Lq1/e;

    .line 56
    .line 57
    invoke-direct {v5, v2, v3}, Lq1/e;-><init>(Lq1/f;Lv1/d;)V

    .line 58
    .line 59
    .line 60
    const/4 v6, 0x3

    .line 61
    const/4 v7, 0x0

    .line 62
    invoke-static {v1, v3, v7, v5, v6}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 63
    .line 64
    .line 65
    :goto_0
    move-object v1, p1

    .line 66
    :cond_3
    invoke-static {v1}, LM1/x;->m(LM1/w;)Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    if-eqz p1, :cond_6

    .line 71
    .line 72
    iput-object v1, p0, Lo1/J;->i:Ljava/lang/Object;

    .line 73
    .line 74
    iput v4, p0, Lo1/J;->h:I

    .line 75
    .line 76
    const-wide/16 v5, 0x3e8

    .line 77
    .line 78
    invoke-static {v5, v6, p0}, LM1/x;->e(JLx1/c;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-ne p1, v0, :cond_4

    .line 83
    .line 84
    return-object v0

    .line 85
    :cond_4
    :goto_1
    invoke-static {}, Lp1/r;->g()Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-eqz p1, :cond_5

    .line 90
    .line 91
    invoke-static {}, Lp1/r;->j()Z

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    if-nez p1, :cond_3

    .line 96
    .line 97
    :cond_5
    invoke-virtual {v2}, Lq1/f;->g()V

    .line 98
    .line 99
    .line 100
    new-instance p1, Lp1/y;

    .line 101
    .line 102
    invoke-direct {p1, v3}, Lp1/y;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    iget-object v0, p0, Lo1/J;->k:Lkotlin/jvm/functions/Function1;

    .line 106
    .line 107
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    :cond_6
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 111
    .line 112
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
    invoke-virtual {p0, p1, p2}, Lo1/J;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lo1/J;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lo1/J;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
