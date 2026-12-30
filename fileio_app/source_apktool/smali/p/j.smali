.class public final Lp/j;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:I

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:Lp/k;

.field public final synthetic k:Lp/Y0;

.field public final synthetic l:Lp/d;


# direct methods
.method public constructor <init>(Lp/k;Lp/Y0;Lp/d;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp/j;->j:Lp/k;

    .line 2
    .line 3
    iput-object p2, p0, Lp/j;->k:Lp/Y0;

    .line 4
    .line 5
    iput-object p3, p0, Lp/j;->l:Lp/d;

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
    new-instance v0, Lp/j;

    .line 2
    .line 3
    iget-object v1, p0, Lp/j;->k:Lp/Y0;

    .line 4
    .line 5
    iget-object v2, p0, Lp/j;->l:Lp/d;

    .line 6
    .line 7
    iget-object v3, p0, Lp/j;->j:Lp/k;

    .line 8
    .line 9
    invoke-direct {v0, v3, v1, v2, p2}, Lp/j;-><init>(Lp/k;Lp/Y0;Lp/d;Lv1/d;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lp/j;->i:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v0, Lw1/a;->d:Lw1/a;

    .line 2
    .line 3
    iget v1, p0, Lp/j;->h:I

    .line 4
    .line 5
    iget-object v8, p0, Lp/j;->j:Lp/k;

    .line 6
    .line 7
    const/4 v9, 0x1

    .line 8
    const/4 v10, 0x0

    .line 9
    const/4 v11, 0x0

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v9, :cond_0

    .line 13
    .line 14
    :try_start_0
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    goto :goto_2

    .line 20
    :catch_0
    move-exception p1

    .line 21
    move-object v11, p1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    .line 27
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p1

    .line 31
    :cond_1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lp/j;->i:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p1, LM1/w;

    .line 37
    .line 38
    invoke-interface {p1}, LM1/w;->n()Lv1/i;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {p1}, LM1/x;->i(Lv1/i;)LM1/U;

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    :try_start_1
    iput-boolean v9, v8, Lp/k;->z:Z

    .line 47
    .line 48
    iget-object p1, v8, Lp/k;->r:Lp/u0;

    .line 49
    .line 50
    sget-object v1, Ln/V;->d:Ln/V;

    .line 51
    .line 52
    new-instance v12, Lp/i;

    .line 53
    .line 54
    iget-object v3, p0, Lp/j;->k:Lp/Y0;

    .line 55
    .line 56
    iget-object v5, p0, Lp/j;->l:Lp/d;

    .line 57
    .line 58
    const/4 v7, 0x0

    .line 59
    move-object v2, v12

    .line 60
    move-object v4, v8

    .line 61
    invoke-direct/range {v2 .. v7}, Lp/i;-><init>(Lp/Y0;Lp/k;Lp/d;LM1/U;Lv1/d;)V

    .line 62
    .line 63
    .line 64
    iput v9, p0, Lp/j;->h:I

    .line 65
    .line 66
    invoke-virtual {p1, v1, v12, p0}, Lp/u0;->e(Ln/V;Lkotlin/jvm/functions/Function2;Lx1/c;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-ne p1, v0, :cond_2

    .line 71
    .line 72
    return-object v0

    .line 73
    :cond_2
    :goto_0
    iget-object p1, v8, Lp/k;->u:Lk0/h;

    .line 74
    .line 75
    invoke-virtual {p1}, Lk0/h;->e()V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 76
    .line 77
    .line 78
    iput-boolean v10, v8, Lp/k;->z:Z

    .line 79
    .line 80
    iget-object p1, v8, Lp/k;->u:Lk0/h;

    .line 81
    .line 82
    invoke-virtual {p1, v11}, Lk0/h;->b(Ljava/util/concurrent/CancellationException;)V

    .line 83
    .line 84
    .line 85
    iput-boolean v10, v8, Lp/k;->x:Z

    .line 86
    .line 87
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 88
    .line 89
    return-object p1

    .line 90
    :goto_1
    :try_start_2
    throw v11
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 91
    :goto_2
    iput-boolean v10, v8, Lp/k;->z:Z

    .line 92
    .line 93
    iget-object v0, v8, Lp/k;->u:Lk0/h;

    .line 94
    .line 95
    invoke-virtual {v0, v11}, Lk0/h;->b(Ljava/util/concurrent/CancellationException;)V

    .line 96
    .line 97
    .line 98
    iput-boolean v10, v8, Lp/k;->x:Z

    .line 99
    .line 100
    throw p1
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
    invoke-virtual {p0, p1, p2}, Lp/j;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lp/j;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lp/j;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
