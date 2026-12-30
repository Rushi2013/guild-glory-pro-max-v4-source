.class public final Lw/T;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:I

.field public final synthetic i:Lk0/C;

.field public final synthetic j:Lw/Z;


# direct methods
.method public constructor <init>(Lk0/C;Lw/Z;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw/T;->i:Lk0/C;

    .line 2
    .line 3
    iput-object p2, p0, Lw/T;->j:Lw/Z;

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
    .locals 2

    .line 1
    new-instance p1, Lw/T;

    .line 2
    .line 3
    iget-object v0, p0, Lw/T;->i:Lk0/C;

    .line 4
    .line 5
    iget-object v1, p0, Lw/T;->j:Lw/Z;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1, p2}, Lw/T;-><init>(Lk0/C;Lw/Z;Lv1/d;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    sget-object v2, Lw1/a;->d:Lw1/a;

    .line 5
    .line 6
    iget v3, v0, Lw/T;->h:I

    .line 7
    .line 8
    sget-object v4, Lr1/m;->a:Lr1/m;

    .line 9
    .line 10
    if-eqz v3, :cond_1

    .line 11
    .line 12
    if-ne v3, v1, :cond_0

    .line 13
    .line 14
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto :goto_3

    .line 18
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v1

    .line 26
    :cond_1
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iput v1, v0, Lw/T;->h:I

    .line 30
    .line 31
    new-instance v3, LA/C;

    .line 32
    .line 33
    iget-object v5, v0, Lw/T;->j:Lw/Z;

    .line 34
    .line 35
    invoke-direct {v3, v5, v1}, LA/C;-><init>(Lw/Z;I)V

    .line 36
    .line 37
    .line 38
    new-instance v6, Lw/V;

    .line 39
    .line 40
    const/4 v7, 0x0

    .line 41
    invoke-direct {v6, v5, v7}, Lw/V;-><init>(Lw/Z;I)V

    .line 42
    .line 43
    .line 44
    new-instance v14, Lw/V;

    .line 45
    .line 46
    invoke-direct {v14, v5, v1}, Lw/V;-><init>(Lw/Z;I)V

    .line 47
    .line 48
    .line 49
    new-instance v13, LD/z;

    .line 50
    .line 51
    const/16 v1, 0xc

    .line 52
    .line 53
    invoke-direct {v13, v1, v5}, LD/z;-><init>(ILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    sget v1, Lp/C;->a:F

    .line 57
    .line 58
    new-instance v12, LA/j0;

    .line 59
    .line 60
    const/4 v1, 0x2

    .line 61
    invoke-direct {v12, v1, v3}, LA/j0;-><init>(ILjava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    new-instance v15, LA/h0;

    .line 65
    .line 66
    const/16 v1, 0x16

    .line 67
    .line 68
    invoke-direct {v15, v1, v6}, LA/h0;-><init>(ILjava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    sget-object v9, Lp/z;->e:Lp/z;

    .line 72
    .line 73
    new-instance v10, LD1/s;

    .line 74
    .line 75
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 76
    .line 77
    .line 78
    new-instance v1, Lp/A;

    .line 79
    .line 80
    const/16 v16, 0x0

    .line 81
    .line 82
    const/4 v11, 0x0

    .line 83
    move-object v8, v1

    .line 84
    invoke-direct/range {v8 .. v16}, Lp/A;-><init>(Lkotlin/jvm/functions/Function0;LD1/s;Lp/N;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lv1/d;)V

    .line 85
    .line 86
    .line 87
    iget-object v3, v0, Lw/T;->i:Lk0/C;

    .line 88
    .line 89
    invoke-static {v3, v1, v0}, LY/f;->k(Lk0/C;Lkotlin/jvm/functions/Function2;Lv1/d;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    if-ne v1, v2, :cond_2

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_2
    move-object v1, v4

    .line 97
    :goto_0
    if-ne v1, v2, :cond_3

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_3
    move-object v1, v4

    .line 101
    :goto_1
    if-ne v1, v2, :cond_4

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_4
    move-object v1, v4

    .line 105
    :goto_2
    if-ne v1, v2, :cond_5

    .line 106
    .line 107
    return-object v2

    .line 108
    :cond_5
    :goto_3
    return-object v4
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
    invoke-virtual {p0, p1, p2}, Lw/T;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lw/T;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lw/T;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
