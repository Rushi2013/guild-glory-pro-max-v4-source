.class public final Lo1/L;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:I

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:Lq1/f;

.field public final synthetic k:Lkotlin/jvm/functions/Function1;

.field public final synthetic l:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lq1/f;Lkotlin/jvm/functions/Function1;Landroid/content/Context;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo1/L;->j:Lq1/f;

    .line 2
    .line 3
    iput-object p2, p0, Lo1/L;->k:Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    iput-object p3, p0, Lo1/L;->l:Landroid/content/Context;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lx1/i;-><init>(ILv1/d;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 4

    .line 1
    new-instance v0, Lo1/L;

    .line 2
    .line 3
    iget-object v1, p0, Lo1/L;->k:Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    iget-object v2, p0, Lo1/L;->l:Landroid/content/Context;

    .line 6
    .line 7
    iget-object v3, p0, Lo1/L;->j:Lq1/f;

    .line 8
    .line 9
    invoke-direct {v0, v3, v1, v2, p2}, Lo1/L;-><init>(Lq1/f;Lkotlin/jvm/functions/Function1;Landroid/content/Context;Lv1/d;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lo1/L;->i:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lw1/a;->d:Lw1/a;

    .line 2
    .line 3
    iget v1, p0, Lo1/L;->h:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lo1/L;->i:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, LM1/w;

    .line 16
    .line 17
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    goto :goto_2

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
    iget-object v1, p0, Lo1/L;->i:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v1, LM1/w;

    .line 32
    .line 33
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_2
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lo1/L;->i:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, LM1/w;

    .line 43
    .line 44
    :goto_0
    invoke-static {p1}, LM1/x;->m(LM1/w;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_7

    .line 49
    .line 50
    iput-object p1, p0, Lo1/L;->i:Ljava/lang/Object;

    .line 51
    .line 52
    iput v3, p0, Lo1/L;->h:I

    .line 53
    .line 54
    const-wide/32 v4, 0x493e0

    .line 55
    .line 56
    .line 57
    invoke-static {v4, v5, p0}, LM1/x;->e(JLx1/c;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    if-ne v1, v0, :cond_3

    .line 62
    .line 63
    return-object v0

    .line 64
    :cond_3
    move-object v1, p1

    .line 65
    :goto_1
    sget-object p1, LM1/D;->b:LT1/c;

    .line 66
    .line 67
    new-instance v4, Lo1/K;

    .line 68
    .line 69
    iget-object v5, p0, Lo1/L;->l:Landroid/content/Context;

    .line 70
    .line 71
    const/4 v6, 0x0

    .line 72
    invoke-direct {v4, v5, v6}, Lo1/K;-><init>(Landroid/content/Context;Lv1/d;)V

    .line 73
    .line 74
    .line 75
    iput-object v1, p0, Lo1/L;->i:Ljava/lang/Object;

    .line 76
    .line 77
    iput v2, p0, Lo1/L;->h:I

    .line 78
    .line 79
    invoke-static {p1, v4, p0}, LM1/x;->w(Lv1/i;Lkotlin/jvm/functions/Function2;Lv1/d;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    if-ne p1, v0, :cond_4

    .line 84
    .line 85
    return-object v0

    .line 86
    :cond_4
    :goto_2
    check-cast p1, Lp1/A;

    .line 87
    .line 88
    instance-of v4, p1, Lp1/z;

    .line 89
    .line 90
    if-eqz v4, :cond_6

    .line 91
    .line 92
    invoke-static {}, Lp1/r;->g()Z

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    if-nez v4, :cond_5

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_5
    move-object p1, v1

    .line 100
    goto :goto_0

    .line 101
    :cond_6
    :goto_3
    iget-object v0, p0, Lo1/L;->j:Lq1/f;

    .line 102
    .line 103
    invoke-virtual {v0}, Lq1/f;->g()V

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, Lo1/L;->k:Lkotlin/jvm/functions/Function1;

    .line 107
    .line 108
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    :cond_7
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 112
    .line 113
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
    invoke-virtual {p0, p1, p2}, Lo1/L;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lo1/L;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lo1/L;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
