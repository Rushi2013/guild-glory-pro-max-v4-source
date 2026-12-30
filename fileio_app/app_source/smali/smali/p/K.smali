.class public final Lp/K;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:LD1/t;

.field public i:LD1/t;

.field public j:I

.field public synthetic k:Ljava/lang/Object;

.field public final synthetic l:Lp/l0;


# direct methods
.method public constructor <init>(Lp/l0;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp/K;->l:Lp/l0;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lx1/i;-><init>(ILv1/d;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 2

    .line 1
    new-instance v0, Lp/K;

    .line 2
    .line 3
    iget-object v1, p0, Lp/K;->l:Lp/l0;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, Lp/K;-><init>(Lp/l0;Lv1/d;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lp/K;->k:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lw1/a;->d:Lw1/a;

    .line 2
    .line 3
    iget v1, p0, Lp/K;->j:I

    .line 4
    .line 5
    sget-object v2, Lr1/m;->a:Lr1/m;

    .line 6
    .line 7
    iget-object v3, p0, Lp/K;->l:Lp/l0;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    packed-switch v1, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 14
    .line 15
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 16
    .line 17
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p1

    .line 21
    :pswitch_0
    iget-object v1, p0, Lp/K;->k:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v1, LM1/w;

    .line 24
    .line 25
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    goto :goto_1

    .line 29
    :pswitch_1
    iget-object v1, p0, Lp/K;->k:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v1, LM1/w;

    .line 32
    .line 33
    :goto_0
    :try_start_0
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_2

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :pswitch_2
    iget-object v1, p0, Lp/K;->k:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v1, LM1/w;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    :goto_1
    move-object v6, v1

    .line 43
    goto :goto_2

    .line 44
    :pswitch_3
    iget-object v1, p0, Lp/K;->h:LD1/t;

    .line 45
    .line 46
    iget-object v5, p0, Lp/K;->k:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v5, LM1/w;

    .line 49
    .line 50
    :try_start_1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    .line 51
    .line 52
    .line 53
    :cond_1
    move-object v6, v5

    .line 54
    goto/16 :goto_7

    .line 55
    .line 56
    :catch_0
    move-object v1, v5

    .line 57
    goto/16 :goto_8

    .line 58
    .line 59
    :pswitch_4
    iget-object v1, p0, Lp/K;->h:LD1/t;

    .line 60
    .line 61
    iget-object v5, p0, Lp/K;->k:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v5, LM1/w;

    .line 64
    .line 65
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto :goto_5

    .line 69
    :pswitch_5
    iget-object v1, p0, Lp/K;->i:LD1/t;

    .line 70
    .line 71
    iget-object v5, p0, Lp/K;->h:LD1/t;

    .line 72
    .line 73
    iget-object v6, p0, Lp/K;->k:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v6, LM1/w;

    .line 76
    .line 77
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    goto :goto_3

    .line 81
    :pswitch_6
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    iget-object p1, p0, Lp/K;->k:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast p1, LM1/w;

    .line 87
    .line 88
    move-object v6, p1

    .line 89
    :cond_2
    :goto_2
    invoke-static {v6}, LM1/x;->m(LM1/w;)Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-eqz p1, :cond_8

    .line 94
    .line 95
    new-instance v1, LD1/t;

    .line 96
    .line 97
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 98
    .line 99
    .line 100
    iget-object p1, v3, Lp/l0;->w:LO1/b;

    .line 101
    .line 102
    if-eqz p1, :cond_4

    .line 103
    .line 104
    iput-object v6, p0, Lp/K;->k:Ljava/lang/Object;

    .line 105
    .line 106
    iput-object v1, p0, Lp/K;->h:LD1/t;

    .line 107
    .line 108
    iput-object v1, p0, Lp/K;->i:LD1/t;

    .line 109
    .line 110
    const/4 v5, 0x1

    .line 111
    iput v5, p0, Lp/K;->j:I

    .line 112
    .line 113
    invoke-virtual {p1, p0}, LO1/b;->k(Lx1/i;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    if-ne p1, v0, :cond_3

    .line 118
    .line 119
    return-object v0

    .line 120
    :cond_3
    move-object v5, v1

    .line 121
    :goto_3
    check-cast p1, Lp/v;

    .line 122
    .line 123
    goto :goto_4

    .line 124
    :cond_4
    move-object v5, v1

    .line 125
    move-object p1, v4

    .line 126
    :goto_4
    iput-object p1, v1, LD1/t;->d:Ljava/lang/Object;

    .line 127
    .line 128
    iget-object p1, v5, LD1/t;->d:Ljava/lang/Object;

    .line 129
    .line 130
    instance-of v1, p1, Lp/t;

    .line 131
    .line 132
    if-eqz v1, :cond_2

    .line 133
    .line 134
    check-cast p1, Lp/t;

    .line 135
    .line 136
    iput-object v6, p0, Lp/K;->k:Ljava/lang/Object;

    .line 137
    .line 138
    iput-object v5, p0, Lp/K;->h:LD1/t;

    .line 139
    .line 140
    iput-object v4, p0, Lp/K;->i:LD1/t;

    .line 141
    .line 142
    const/4 v1, 0x2

    .line 143
    iput v1, p0, Lp/K;->j:I

    .line 144
    .line 145
    invoke-static {v3, p1, p0}, Lp/l0;->A0(Lp/l0;Lp/t;Lx1/c;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    if-ne p1, v0, :cond_5

    .line 150
    .line 151
    return-object v0

    .line 152
    :cond_5
    move-object v1, v5

    .line 153
    move-object v5, v6

    .line 154
    :goto_5
    :try_start_2
    new-instance p1, Lp/J;

    .line 155
    .line 156
    invoke-direct {p1, v1, v3, v4}, Lp/J;-><init>(LD1/t;Lp/l0;Lv1/d;)V

    .line 157
    .line 158
    .line 159
    iput-object v5, p0, Lp/K;->k:Ljava/lang/Object;

    .line 160
    .line 161
    iput-object v1, p0, Lp/K;->h:LD1/t;

    .line 162
    .line 163
    const/4 v6, 0x3

    .line 164
    iput v6, p0, Lp/K;->j:I

    .line 165
    .line 166
    sget-object v6, Ln/V;->e:Ln/V;

    .line 167
    .line 168
    new-instance v7, Lp/d0;

    .line 169
    .line 170
    iget-object v8, v3, Lp/l0;->F:Lp/u0;

    .line 171
    .line 172
    invoke-direct {v7, p1, v8, v4}, Lp/d0;-><init>(Lp/J;Lp/u0;Lv1/d;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v8, v6, v7, p0}, Lp/u0;->e(Ln/V;Lkotlin/jvm/functions/Function2;Lx1/c;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object p1
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0

    .line 179
    if-ne p1, v0, :cond_6

    .line 180
    .line 181
    goto :goto_6

    .line 182
    :cond_6
    move-object p1, v2

    .line 183
    :goto_6
    if-ne p1, v0, :cond_1

    .line 184
    .line 185
    return-object v0

    .line 186
    :goto_7
    :try_start_3
    iget-object p1, v1, LD1/t;->d:Ljava/lang/Object;

    .line 187
    .line 188
    instance-of v1, p1, Lp/u;

    .line 189
    .line 190
    if-eqz v1, :cond_7

    .line 191
    .line 192
    const-string v1, "null cannot be cast to non-null type androidx.compose.foundation.gestures.DragEvent.DragStopped"

    .line 193
    .line 194
    invoke-static {p1, v1}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    check-cast p1, Lp/u;

    .line 198
    .line 199
    iput-object v6, p0, Lp/K;->k:Ljava/lang/Object;

    .line 200
    .line 201
    iput-object v4, p0, Lp/K;->h:LD1/t;

    .line 202
    .line 203
    const/4 v1, 0x4

    .line 204
    iput v1, p0, Lp/K;->j:I

    .line 205
    .line 206
    invoke-static {v3, p1, p0}, Lp/l0;->B0(Lp/l0;Lp/u;Lx1/c;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    if-ne p1, v0, :cond_2

    .line 211
    .line 212
    return-object v0

    .line 213
    :catch_1
    move-object v1, v6

    .line 214
    goto :goto_8

    .line 215
    :cond_7
    instance-of p1, p1, Lp/r;

    .line 216
    .line 217
    if-eqz p1, :cond_2

    .line 218
    .line 219
    iput-object v6, p0, Lp/K;->k:Ljava/lang/Object;

    .line 220
    .line 221
    iput-object v4, p0, Lp/K;->h:LD1/t;

    .line 222
    .line 223
    const/4 p1, 0x5

    .line 224
    iput p1, p0, Lp/K;->j:I

    .line 225
    .line 226
    invoke-static {v3, p0}, Lp/l0;->z0(Lp/l0;Lx1/c;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object p1
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_1

    .line 230
    if-ne p1, v0, :cond_2

    .line 231
    .line 232
    return-object v0

    .line 233
    :catch_2
    :goto_8
    iput-object v1, p0, Lp/K;->k:Ljava/lang/Object;

    .line 234
    .line 235
    iput-object v4, p0, Lp/K;->h:LD1/t;

    .line 236
    .line 237
    const/4 p1, 0x6

    .line 238
    iput p1, p0, Lp/K;->j:I

    .line 239
    .line 240
    invoke-static {v3, p0}, Lp/l0;->z0(Lp/l0;Lx1/c;)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object p1

    .line 244
    if-ne p1, v0, :cond_0

    .line 245
    .line 246
    return-object v0

    .line 247
    :cond_8
    return-object v2

    .line 248
    nop

    .line 249
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
    invoke-virtual {p0, p1, p2}, Lp/K;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lp/K;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lp/K;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
