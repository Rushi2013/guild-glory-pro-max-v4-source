.class public final Lr0/k1;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:I

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:LD1/t;

.field public final synthetic k:LG/z0;

.field public final synthetic l:Landroidx/lifecycle/u;

.field public final synthetic m:Lr0/l1;

.field public final synthetic n:Landroid/view/View;


# direct methods
.method public constructor <init>(LD1/t;LG/z0;Landroidx/lifecycle/u;Lr0/l1;Landroid/view/View;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr0/k1;->j:LD1/t;

    .line 2
    .line 3
    iput-object p2, p0, Lr0/k1;->k:LG/z0;

    .line 4
    .line 5
    iput-object p3, p0, Lr0/k1;->l:Landroidx/lifecycle/u;

    .line 6
    .line 7
    iput-object p4, p0, Lr0/k1;->m:Lr0/l1;

    .line 8
    .line 9
    iput-object p5, p0, Lr0/k1;->n:Landroid/view/View;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lx1/i;-><init>(ILv1/d;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 8

    .line 1
    new-instance v7, Lr0/k1;

    .line 2
    .line 3
    iget-object v4, p0, Lr0/k1;->m:Lr0/l1;

    .line 4
    .line 5
    iget-object v5, p0, Lr0/k1;->n:Landroid/view/View;

    .line 6
    .line 7
    iget-object v1, p0, Lr0/k1;->j:LD1/t;

    .line 8
    .line 9
    iget-object v2, p0, Lr0/k1;->k:LG/z0;

    .line 10
    .line 11
    iget-object v3, p0, Lr0/k1;->l:Landroidx/lifecycle/u;

    .line 12
    .line 13
    move-object v0, v7

    .line 14
    move-object v6, p2

    .line 15
    invoke-direct/range {v0 .. v6}, Lr0/k1;-><init>(LD1/t;LG/z0;Landroidx/lifecycle/u;Lr0/l1;Landroid/view/View;Lv1/d;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, v7, Lr0/k1;->i:Ljava/lang/Object;

    .line 19
    .line 20
    return-object v7
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lw1/a;->d:Lw1/a;

    .line 2
    .line 3
    iget v1, p0, Lr0/k1;->h:I

    .line 4
    .line 5
    iget-object v2, p0, Lr0/k1;->l:Landroidx/lifecycle/u;

    .line 6
    .line 7
    sget-object v3, Lr1/m;->a:Lr1/m;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    iget-object v5, p0, Lr0/k1;->m:Lr0/l1;

    .line 11
    .line 12
    const/4 v6, 0x1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    if-ne v1, v6, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lr0/k1;->i:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, LM1/U;

    .line 20
    .line 21
    :try_start_0
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    goto/16 :goto_4

    .line 25
    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto/16 :goto_6

    .line 28
    .line 29
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 30
    .line 31
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 32
    .line 33
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p1

    .line 37
    :cond_1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lr0/k1;->i:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, LM1/w;

    .line 43
    .line 44
    :try_start_1
    iget-object v1, p0, Lr0/k1;->j:LD1/t;

    .line 45
    .line 46
    iget-object v1, v1, LD1/t;->d:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v1, Lr0/C0;

    .line 49
    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    iget-object v7, p0, Lr0/k1;->n:Landroid/view/View;

    .line 53
    .line 54
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    invoke-virtual {v7}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 59
    .line 60
    .line 61
    move-result-object v7

    .line 62
    invoke-static {v7}, Lr0/o1;->a(Landroid/content/Context;)LP1/E;

    .line 63
    .line 64
    .line 65
    move-result-object v7

    .line 66
    invoke-interface {v7}, LP1/E;->getValue()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v8

    .line 70
    check-cast v8, Ljava/lang/Number;

    .line 71
    .line 72
    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    .line 73
    .line 74
    .line 75
    move-result v8

    .line 76
    iget-object v9, v1, Lr0/C0;->d:LG/f0;

    .line 77
    .line 78
    invoke-virtual {v9, v8}, LG/f0;->h(F)V

    .line 79
    .line 80
    .line 81
    new-instance v8, Lr0/j1;

    .line 82
    .line 83
    invoke-direct {v8, v7, v1, v4}, Lr0/j1;-><init>(LP1/E;Lr0/C0;Lv1/d;)V

    .line 84
    .line 85
    .line 86
    const/4 v1, 0x0

    .line 87
    const/4 v7, 0x3

    .line 88
    invoke-static {p1, v4, v1, v8, v7}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 89
    .line 90
    .line 91
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 92
    goto :goto_1

    .line 93
    :goto_0
    move-object v0, v4

    .line 94
    goto :goto_6

    .line 95
    :catchall_1
    move-exception p1

    .line 96
    goto :goto_0

    .line 97
    :cond_2
    move-object p1, v4

    .line 98
    :goto_1
    :try_start_2
    iget-object v1, p0, Lr0/k1;->k:LG/z0;

    .line 99
    .line 100
    iput-object p1, p0, Lr0/k1;->i:Ljava/lang/Object;

    .line 101
    .line 102
    iput v6, p0, Lr0/k1;->h:I

    .line 103
    .line 104
    new-instance v6, LG/y0;

    .line 105
    .line 106
    invoke-direct {v6, v1, v4}, LG/y0;-><init>(LG/z0;Lv1/d;)V

    .line 107
    .line 108
    .line 109
    iget-object v7, p0, Lx1/c;->e:Lv1/i;

    .line 110
    .line 111
    invoke-static {v7}, LD1/i;->b(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    invoke-static {v7}, LG/d;->E(Lv1/i;)LG/X;

    .line 115
    .line 116
    .line 117
    move-result-object v7

    .line 118
    new-instance v8, LG/w0;

    .line 119
    .line 120
    invoke-direct {v8, v1, v6, v7, v4}, LG/w0;-><init>(LG/z0;LG/y0;LG/X;Lv1/d;)V

    .line 121
    .line 122
    .line 123
    iget-object v1, v1, LG/z0;->a:LG/g;

    .line 124
    .line 125
    invoke-static {v1, v8, p0}, LM1/x;->w(Lv1/i;Lkotlin/jvm/functions/Function2;Lv1/d;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 129
    if-ne v1, v0, :cond_3

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_3
    move-object v1, v3

    .line 133
    :goto_2
    if-ne v1, v0, :cond_4

    .line 134
    .line 135
    goto :goto_3

    .line 136
    :cond_4
    move-object v1, v3

    .line 137
    :goto_3
    if-ne v1, v0, :cond_5

    .line 138
    .line 139
    return-object v0

    .line 140
    :cond_5
    move-object v0, p1

    .line 141
    :goto_4
    if-eqz v0, :cond_6

    .line 142
    .line 143
    invoke-interface {v0, v4}, LM1/U;->a(Ljava/util/concurrent/CancellationException;)V

    .line 144
    .line 145
    .line 146
    :cond_6
    invoke-interface {v2}, Landroidx/lifecycle/u;->getLifecycle()Landroidx/lifecycle/p;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    invoke-virtual {p1, v5}, Landroidx/lifecycle/p;->b(Landroidx/lifecycle/t;)V

    .line 151
    .line 152
    .line 153
    return-object v3

    .line 154
    :goto_5
    move-object v10, v0

    .line 155
    move-object v0, p1

    .line 156
    move-object p1, v10

    .line 157
    goto :goto_6

    .line 158
    :catchall_2
    move-exception v0

    .line 159
    goto :goto_5

    .line 160
    :goto_6
    if-eqz v0, :cond_7

    .line 161
    .line 162
    invoke-interface {v0, v4}, LM1/U;->a(Ljava/util/concurrent/CancellationException;)V

    .line 163
    .line 164
    .line 165
    :cond_7
    invoke-interface {v2}, Landroidx/lifecycle/u;->getLifecycle()Landroidx/lifecycle/p;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    invoke-virtual {v0, v5}, Landroidx/lifecycle/p;->b(Landroidx/lifecycle/t;)V

    .line 170
    .line 171
    .line 172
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
    invoke-virtual {p0, p1, p2}, Lr0/k1;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lr0/k1;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lr0/k1;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
