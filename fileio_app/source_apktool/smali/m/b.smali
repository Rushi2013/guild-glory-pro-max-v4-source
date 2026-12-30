.class public final Lm/b;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public h:Lm/j;

.field public i:LD1/p;

.field public j:I

.field public final synthetic k:Lm/d;

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Lm/Y;

.field public final synthetic n:J

.field public final synthetic o:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Lm/d;Ljava/lang/Object;Lm/Y;JLkotlin/jvm/functions/Function1;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm/b;->k:Lm/d;

    .line 2
    .line 3
    iput-object p2, p0, Lm/b;->l:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lm/b;->m:Lm/Y;

    .line 6
    .line 7
    iput-wide p4, p0, Lm/b;->n:J

    .line 8
    .line 9
    iput-object p6, p0, Lm/b;->o:Lkotlin/jvm/functions/Function1;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1, p7}, Lx1/i;-><init>(ILv1/d;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 25

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    sget-object v0, Lw1/a;->d:Lw1/a;

    .line 4
    .line 5
    iget v1, v7, Lm/b;->j:I

    .line 6
    .line 7
    const/4 v8, 0x1

    .line 8
    iget-object v15, v7, Lm/b;->k:Lm/d;

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v8, :cond_0

    .line 13
    .line 14
    iget-object v0, v7, Lm/b;->i:LD1/p;

    .line 15
    .line 16
    iget-object v1, v7, Lm/b;->h:Lm/j;

    .line 17
    .line 18
    :try_start_0
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    goto/16 :goto_0

    .line 22
    .line 23
    :catch_0
    move-exception v0

    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 29
    .line 30
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw v0

    .line 34
    :cond_1
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    :try_start_1
    iget-object v1, v15, Lm/d;->c:Lm/j;

    .line 38
    .line 39
    iget-object v2, v15, Lm/d;->a:Ly/s;

    .line 40
    .line 41
    iget-object v2, v2, Ly/s;->e:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 44
    .line 45
    iget-object v3, v7, Lm/b;->l:Ljava/lang/Object;

    .line 46
    .line 47
    invoke-interface {v2, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    check-cast v2, Lm/o;

    .line 52
    .line 53
    iput-object v2, v1, Lm/j;->f:Lm/o;
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    .line 54
    .line 55
    iget-object v2, v7, Lm/b;->m:Lm/Y;

    .line 56
    .line 57
    :try_start_2
    iget-object v1, v2, Lm/Y;->c:Ljava/lang/Object;

    .line 58
    .line 59
    iget-object v3, v15, Lm/d;->e:LG/j0;

    .line 60
    .line 61
    invoke-virtual {v3, v1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 65
    .line 66
    iget-object v3, v15, Lm/d;->d:LG/j0;

    .line 67
    .line 68
    invoke-virtual {v3, v1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iget-object v1, v15, Lm/d;->c:Lm/j;

    .line 72
    .line 73
    iget-object v3, v1, Lm/j;->e:LG/j0;

    .line 74
    .line 75
    invoke-virtual {v3}, LG/j0;->getValue()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v18

    .line 79
    iget-object v3, v1, Lm/j;->f:Lm/o;

    .line 80
    .line 81
    invoke-static {v3}, Lm/e;->f(Lm/o;)Lm/o;

    .line 82
    .line 83
    .line 84
    move-result-object v19

    .line 85
    iget-wide v3, v1, Lm/j;->g:J

    .line 86
    .line 87
    iget-boolean v5, v1, Lm/j;->i:Z

    .line 88
    .line 89
    new-instance v6, Lm/j;

    .line 90
    .line 91
    iget-object v1, v1, Lm/j;->d:Ly/s;

    .line 92
    .line 93
    const-wide/high16 v22, -0x8000000000000000L

    .line 94
    .line 95
    move-object/from16 v16, v6

    .line 96
    .line 97
    move-object/from16 v17, v1

    .line 98
    .line 99
    move-wide/from16 v20, v3

    .line 100
    .line 101
    move/from16 v24, v5

    .line 102
    .line 103
    invoke-direct/range {v16 .. v24}, Lm/j;-><init>(Ly/s;Ljava/lang/Object;Lm/o;JJZ)V

    .line 104
    .line 105
    .line 106
    new-instance v5, LD1/p;

    .line 107
    .line 108
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 109
    .line 110
    .line 111
    iget-wide v3, v7, Lm/b;->n:J

    .line 112
    .line 113
    new-instance v16, Lm/a;

    .line 114
    .line 115
    iget-object v12, v7, Lm/b;->o:Lkotlin/jvm/functions/Function1;

    .line 116
    .line 117
    const/4 v14, 0x0

    .line 118
    move-object/from16 v9, v16

    .line 119
    .line 120
    move-object v10, v15

    .line 121
    move-object v11, v6

    .line 122
    move-object v13, v5

    .line 123
    invoke-direct/range {v9 .. v14}, Lm/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 124
    .line 125
    .line 126
    iput-object v6, v7, Lm/b;->h:Lm/j;

    .line 127
    .line 128
    iput-object v5, v7, Lm/b;->i:LD1/p;

    .line 129
    .line 130
    iput v8, v7, Lm/b;->j:I

    .line 131
    .line 132
    move-object v1, v6

    .line 133
    move-object v9, v5

    .line 134
    move-object/from16 v5, v16

    .line 135
    .line 136
    move-object v10, v6

    .line 137
    move-object/from16 v6, p0

    .line 138
    .line 139
    invoke-static/range {v1 .. v6}, Lm/e;->b(Lm/j;Lm/f;JLkotlin/jvm/functions/Function1;Lv1/d;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    if-ne v1, v0, :cond_2

    .line 144
    .line 145
    return-object v0

    .line 146
    :cond_2
    move-object v0, v9

    .line 147
    move-object v1, v10

    .line 148
    :goto_0
    iget-boolean v0, v0, LD1/p;->d:Z

    .line 149
    .line 150
    if-eqz v0, :cond_3

    .line 151
    .line 152
    goto :goto_1

    .line 153
    :cond_3
    const/4 v8, 0x2

    .line 154
    :goto_1
    invoke-static {v15}, Lm/d;->b(Lm/d;)V

    .line 155
    .line 156
    .line 157
    new-instance v0, LL/m;

    .line 158
    .line 159
    const/4 v2, 0x3

    .line 160
    invoke-direct {v0, v8, v2, v1}, LL/m;-><init>(IILjava/lang/Object;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0

    .line 161
    .line 162
    .line 163
    return-object v0

    .line 164
    :goto_2
    invoke-static {v15}, Lm/d;->b(Lm/d;)V

    .line 165
    .line 166
    .line 167
    throw v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v7, p1

    .line 2
    check-cast v7, Lv1/d;

    .line 3
    .line 4
    new-instance p1, Lm/b;

    .line 5
    .line 6
    iget-object v3, p0, Lm/b;->m:Lm/Y;

    .line 7
    .line 8
    iget-object v1, p0, Lm/b;->k:Lm/d;

    .line 9
    .line 10
    iget-object v2, p0, Lm/b;->l:Ljava/lang/Object;

    .line 11
    .line 12
    iget-wide v4, p0, Lm/b;->n:J

    .line 13
    .line 14
    iget-object v6, p0, Lm/b;->o:Lkotlin/jvm/functions/Function1;

    .line 15
    .line 16
    move-object v0, p1

    .line 17
    invoke-direct/range {v0 .. v7}, Lm/b;-><init>(Lm/d;Ljava/lang/Object;Lm/Y;JLkotlin/jvm/functions/Function1;Lv1/d;)V

    .line 18
    .line 19
    .line 20
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Lm/b;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method
