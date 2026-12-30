.class public final LD/x;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:I

.field public final synthetic i:Lm/d;

.field public final synthetic j:F

.field public final synthetic k:Z

.field public final synthetic l:Lq/h;


# direct methods
.method public constructor <init>(Lm/d;FZLD/k0;Lq/h;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LD/x;->i:Lm/d;

    .line 2
    .line 3
    iput p2, p0, LD/x;->j:F

    .line 4
    .line 5
    iput-boolean p3, p0, LD/x;->k:Z

    .line 6
    .line 7
    iput-object p5, p0, LD/x;->l:Lq/h;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p6}, Lx1/i;-><init>(ILv1/d;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 7

    .line 1
    new-instance p1, LD/x;

    .line 2
    .line 3
    const/4 v4, 0x0

    .line 4
    iget-object v5, p0, LD/x;->l:Lq/h;

    .line 5
    .line 6
    iget-object v1, p0, LD/x;->i:Lm/d;

    .line 7
    .line 8
    iget v2, p0, LD/x;->j:F

    .line 9
    .line 10
    iget-boolean v3, p0, LD/x;->k:Z

    .line 11
    .line 12
    move-object v0, p1

    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, LD/x;-><init>(Lm/d;FZLD/k0;Lq/h;Lv1/d;)V

    .line 15
    .line 16
    .line 17
    return-object p1
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Lw1/a;->d:Lw1/a;

    .line 3
    .line 4
    iget v2, p0, LD/x;->h:I

    .line 5
    .line 6
    sget-object v3, Lr1/m;->a:Lr1/m;

    .line 7
    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x1

    .line 10
    if-eqz v2, :cond_2

    .line 11
    .line 12
    if-eq v2, v5, :cond_1

    .line 13
    .line 14
    if-ne v2, v4, :cond_0

    .line 15
    .line 16
    goto :goto_0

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
    :goto_0
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    goto/16 :goto_7

    .line 29
    .line 30
    :cond_2
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, LD/x;->i:Lm/d;

    .line 34
    .line 35
    iget-object v2, p1, Lm/d;->e:LG/j0;

    .line 36
    .line 37
    invoke-virtual {v2}, LG/j0;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    check-cast v2, LL0/e;

    .line 42
    .line 43
    iget v2, v2, LL0/e;->d:F

    .line 44
    .line 45
    iget v6, p0, LD/x;->j:F

    .line 46
    .line 47
    invoke-static {v2, v6}, LL0/e;->a(FF)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-nez v2, :cond_11

    .line 52
    .line 53
    iget-boolean v2, p0, LD/x;->k:Z

    .line 54
    .line 55
    if-nez v2, :cond_3

    .line 56
    .line 57
    new-instance v0, LL0/e;

    .line 58
    .line 59
    invoke-direct {v0, v6}, LL0/e;-><init>(F)V

    .line 60
    .line 61
    .line 62
    iput v5, p0, LD/x;->h:I

    .line 63
    .line 64
    invoke-virtual {p1, v0, p0}, Lm/d;->e(Ljava/lang/Object;Lv1/d;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    if-ne p1, v1, :cond_11

    .line 69
    .line 70
    return-object v1

    .line 71
    :cond_3
    iget-object p1, p1, Lm/d;->e:LG/j0;

    .line 72
    .line 73
    invoke-virtual {p1}, LG/j0;->getValue()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    check-cast p1, LL0/e;

    .line 78
    .line 79
    iget p1, p1, LL0/e;->d:F

    .line 80
    .line 81
    invoke-static {p1, v0}, LL0/e;->a(FF)Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    const/4 v5, 0x0

    .line 86
    if-eqz v2, :cond_4

    .line 87
    .line 88
    new-instance p1, Lq/k;

    .line 89
    .line 90
    const-wide/16 v7, 0x0

    .line 91
    .line 92
    invoke-direct {p1, v7, v8}, Lq/k;-><init>(J)V

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_4
    invoke-static {p1, v0}, LL0/e;->a(FF)Z

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-eqz v2, :cond_5

    .line 101
    .line 102
    new-instance p1, Lq/f;

    .line 103
    .line 104
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_5
    invoke-static {p1, v0}, LL0/e;->a(FF)Z

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    if-eqz p1, :cond_6

    .line 113
    .line 114
    new-instance p1, Lq/d;

    .line 115
    .line 116
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 117
    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_6
    move-object p1, v5

    .line 121
    :goto_1
    iput v4, p0, LD/x;->h:I

    .line 122
    .line 123
    sget-object v0, LE/e;->a:Lm/m0;

    .line 124
    .line 125
    iget-object v0, p0, LD/x;->l:Lq/h;

    .line 126
    .line 127
    if-eqz v0, :cond_b

    .line 128
    .line 129
    instance-of p1, v0, Lq/k;

    .line 130
    .line 131
    sget-object v2, LE/e;->a:Lm/m0;

    .line 132
    .line 133
    if-eqz p1, :cond_7

    .line 134
    .line 135
    :goto_2
    move-object v5, v2

    .line 136
    goto :goto_3

    .line 137
    :cond_7
    instance-of p1, v0, Lq/b;

    .line 138
    .line 139
    if-eqz p1, :cond_8

    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_8
    instance-of p1, v0, Lq/f;

    .line 143
    .line 144
    if-eqz p1, :cond_9

    .line 145
    .line 146
    goto :goto_2

    .line 147
    :cond_9
    instance-of p1, v0, Lq/d;

    .line 148
    .line 149
    if-eqz p1, :cond_a

    .line 150
    .line 151
    goto :goto_2

    .line 152
    :cond_a
    :goto_3
    move-object v9, v5

    .line 153
    goto :goto_5

    .line 154
    :cond_b
    if-eqz p1, :cond_a

    .line 155
    .line 156
    instance-of v0, p1, Lq/k;

    .line 157
    .line 158
    sget-object v2, LE/e;->b:Lm/m0;

    .line 159
    .line 160
    if-eqz v0, :cond_c

    .line 161
    .line 162
    :goto_4
    goto :goto_2

    .line 163
    :cond_c
    instance-of v0, p1, Lq/b;

    .line 164
    .line 165
    if-eqz v0, :cond_d

    .line 166
    .line 167
    goto :goto_4

    .line 168
    :cond_d
    instance-of v0, p1, Lq/f;

    .line 169
    .line 170
    if-eqz v0, :cond_e

    .line 171
    .line 172
    sget-object v5, LE/e;->c:Lm/m0;

    .line 173
    .line 174
    goto :goto_3

    .line 175
    :cond_e
    instance-of p1, p1, Lq/d;

    .line 176
    .line 177
    if-eqz p1, :cond_a

    .line 178
    .line 179
    goto :goto_4

    .line 180
    :goto_5
    iget-object v7, p0, LD/x;->i:Lm/d;

    .line 181
    .line 182
    if-eqz v9, :cond_10

    .line 183
    .line 184
    new-instance v8, LL0/e;

    .line 185
    .line 186
    invoke-direct {v8, v6}, LL0/e;-><init>(F)V

    .line 187
    .line 188
    .line 189
    const/4 v10, 0x0

    .line 190
    const/16 v12, 0xc

    .line 191
    .line 192
    move-object v11, p0

    .line 193
    invoke-static/range {v7 .. v12}, Lm/d;->c(Lm/d;Ljava/lang/Object;Lm/y;Lkotlin/jvm/functions/Function1;Lv1/d;I)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    if-ne p1, v1, :cond_f

    .line 198
    .line 199
    goto :goto_6

    .line 200
    :cond_f
    move-object p1, v3

    .line 201
    goto :goto_6

    .line 202
    :cond_10
    new-instance p1, LL0/e;

    .line 203
    .line 204
    invoke-direct {p1, v6}, LL0/e;-><init>(F)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v7, p1, p0}, Lm/d;->e(Ljava/lang/Object;Lv1/d;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    if-ne p1, v1, :cond_f

    .line 212
    .line 213
    :goto_6
    if-ne p1, v1, :cond_11

    .line 214
    .line 215
    return-object v1

    .line 216
    :cond_11
    :goto_7
    return-object v3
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
    invoke-virtual {p0, p1, p2}, LD/x;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LD/x;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, LD/x;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
