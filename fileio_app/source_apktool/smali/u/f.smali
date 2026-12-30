.class public final Lu/f;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:I

.field public final synthetic i:Lu/i;

.field public final synthetic j:Lq0/Z;

.field public final synthetic k:LD1/j;


# direct methods
.method public constructor <init>(Lu/i;Lq0/Z;Lkotlin/jvm/functions/Function0;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu/f;->i:Lu/i;

    .line 2
    .line 3
    iput-object p2, p0, Lu/f;->j:Lq0/Z;

    .line 4
    .line 5
    check-cast p3, LD1/j;

    .line 6
    .line 7
    iput-object p3, p0, Lu/f;->k:LD1/j;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p4}, Lx1/i;-><init>(ILv1/d;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 3

    .line 1
    new-instance p1, Lu/f;

    .line 2
    .line 3
    iget-object v0, p0, Lu/f;->j:Lq0/Z;

    .line 4
    .line 5
    iget-object v1, p0, Lu/f;->k:LD1/j;

    .line 6
    .line 7
    iget-object v2, p0, Lu/f;->i:Lu/i;

    .line 8
    .line 9
    invoke-direct {p1, v2, v0, v1, p2}, Lu/f;-><init>(Lu/i;Lq0/Z;Lkotlin/jvm/functions/Function0;Lv1/d;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lw1/a;->d:Lw1/a;

    .line 2
    .line 3
    iget v1, p0, Lu/f;->h:I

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
    goto/16 :goto_6

    .line 16
    .line 17
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p1

    .line 25
    :cond_1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lu/f;->i:Lu/i;

    .line 29
    .line 30
    iget-object v1, p1, Lu/i;->q:Lp/k;

    .line 31
    .line 32
    new-instance v4, Lu/e;

    .line 33
    .line 34
    iget-object v5, p0, Lu/f;->j:Lq0/Z;

    .line 35
    .line 36
    iget-object v6, p0, Lu/f;->k:LD1/j;

    .line 37
    .line 38
    invoke-direct {v4, p1, v5, v6}, Lu/e;-><init>(Lu/i;Lq0/Z;Lkotlin/jvm/functions/Function0;)V

    .line 39
    .line 40
    .line 41
    iput v3, p0, Lu/f;->h:I

    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v4}, Lu/e;->invoke()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p1, LY/e;

    .line 51
    .line 52
    if-eqz p1, :cond_8

    .line 53
    .line 54
    iget-wide v5, v1, Lp/k;->y:J

    .line 55
    .line 56
    invoke-virtual {v1, p1, v5, v6}, Lp/k;->y0(LY/e;J)Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-nez p1, :cond_8

    .line 61
    .line 62
    new-instance p1, LM1/f;

    .line 63
    .line 64
    invoke-static {p0}, LY/h;->w(Lv1/d;)Lv1/d;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    invoke-direct {p1, v3, v5}, LM1/f;-><init>(ILv1/d;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1}, LM1/f;->q()V

    .line 72
    .line 73
    .line 74
    new-instance v5, Lp/h;

    .line 75
    .line 76
    invoke-direct {v5, v4, p1}, Lp/h;-><init>(Lu/e;LM1/f;)V

    .line 77
    .line 78
    .line 79
    iget-object v6, v1, Lp/k;->u:Lk0/h;

    .line 80
    .line 81
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v4}, Lu/e;->invoke()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    check-cast v4, LY/e;

    .line 89
    .line 90
    if-nez v4, :cond_2

    .line 91
    .line 92
    invoke-virtual {p1, v2}, LM1/f;->r(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_2
    new-instance v7, LA/y;

    .line 97
    .line 98
    const/16 v8, 0x15

    .line 99
    .line 100
    invoke-direct {v7, v6, v8, v5}, LA/y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, v7}, LM1/f;->t(Lkotlin/jvm/functions/Function1;)V

    .line 104
    .line 105
    .line 106
    new-instance v7, LI1/d;

    .line 107
    .line 108
    iget-object v6, v6, Lk0/h;->a:LI/d;

    .line 109
    .line 110
    iget v8, v6, LI/d;->f:I

    .line 111
    .line 112
    sub-int/2addr v8, v3

    .line 113
    const/4 v9, 0x0

    .line 114
    invoke-direct {v7, v9, v8, v3}, LI1/b;-><init>(III)V

    .line 115
    .line 116
    .line 117
    iget v7, v7, LI1/b;->e:I

    .line 118
    .line 119
    if-ltz v7, :cond_6

    .line 120
    .line 121
    :goto_0
    iget-object v8, v6, LI/d;->d:[Ljava/lang/Object;

    .line 122
    .line 123
    aget-object v8, v8, v7

    .line 124
    .line 125
    check-cast v8, Lp/h;

    .line 126
    .line 127
    iget-object v8, v8, Lp/h;->a:Lu/e;

    .line 128
    .line 129
    invoke-virtual {v8}, Lu/e;->invoke()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v8

    .line 133
    check-cast v8, LY/e;

    .line 134
    .line 135
    if-nez v8, :cond_3

    .line 136
    .line 137
    goto :goto_2

    .line 138
    :cond_3
    invoke-virtual {v4, v8}, LY/e;->d(LY/e;)LY/e;

    .line 139
    .line 140
    .line 141
    move-result-object v10

    .line 142
    invoke-virtual {v10, v4}, LY/e;->equals(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v11

    .line 146
    if-eqz v11, :cond_4

    .line 147
    .line 148
    add-int/2addr v7, v3

    .line 149
    invoke-virtual {v6, v7, v5}, LI/d;->a(ILjava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    goto :goto_3

    .line 153
    :cond_4
    invoke-virtual {v10, v8}, LY/e;->equals(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v8

    .line 157
    if-nez v8, :cond_5

    .line 158
    .line 159
    new-instance v8, Ljava/util/concurrent/CancellationException;

    .line 160
    .line 161
    const-string v10, "bringIntoView call interrupted by a newer, non-overlapping call"

    .line 162
    .line 163
    invoke-direct {v8, v10}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    iget v10, v6, LI/d;->f:I

    .line 167
    .line 168
    sub-int/2addr v10, v3

    .line 169
    if-gt v10, v7, :cond_5

    .line 170
    .line 171
    :goto_1
    iget-object v11, v6, LI/d;->d:[Ljava/lang/Object;

    .line 172
    .line 173
    aget-object v11, v11, v7

    .line 174
    .line 175
    check-cast v11, Lp/h;

    .line 176
    .line 177
    iget-object v11, v11, Lp/h;->b:LM1/f;

    .line 178
    .line 179
    invoke-virtual {v11, v8}, LM1/f;->C(Ljava/lang/Throwable;)Z

    .line 180
    .line 181
    .line 182
    if-eq v10, v7, :cond_5

    .line 183
    .line 184
    add-int/lit8 v10, v10, 0x1

    .line 185
    .line 186
    goto :goto_1

    .line 187
    :cond_5
    :goto_2
    if-eqz v7, :cond_6

    .line 188
    .line 189
    add-int/lit8 v7, v7, -0x1

    .line 190
    .line 191
    goto :goto_0

    .line 192
    :cond_6
    invoke-virtual {v6, v9, v5}, LI/d;->a(ILjava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    :goto_3
    iget-boolean v3, v1, Lp/k;->z:Z

    .line 196
    .line 197
    if-nez v3, :cond_7

    .line 198
    .line 199
    invoke-virtual {v1}, Lp/k;->z0()V

    .line 200
    .line 201
    .line 202
    :cond_7
    :goto_4
    invoke-virtual {p1}, LM1/f;->p()Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    if-ne p1, v0, :cond_8

    .line 207
    .line 208
    goto :goto_5

    .line 209
    :cond_8
    move-object p1, v2

    .line 210
    :goto_5
    if-ne p1, v0, :cond_9

    .line 211
    .line 212
    return-object v0

    .line 213
    :cond_9
    :goto_6
    return-object v2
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
    invoke-virtual {p0, p1, p2}, Lu/f;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lu/f;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lu/f;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
