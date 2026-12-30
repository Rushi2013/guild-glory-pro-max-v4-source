.class public final LG/l0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG/X;


# instance fields
.field public final synthetic d:I

.field public final e:Ljava/lang/Object;

.field public final f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LG/X;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LG/l0;->d:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, LG/l0;->e:Ljava/lang/Object;

    .line 6
    new-instance p1, LG/S;

    invoke-direct {p1}, LG/S;-><init>()V

    iput-object p1, p0, LG/l0;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/view/Choreographer;Lr0/b0;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LG/l0;->d:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LG/l0;->e:Ljava/lang/Object;

    .line 3
    iput-object p2, p0, LG/l0;->f:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final d(Lv1/h;)Lv1/i;
    .locals 1

    .line 1
    iget v0, p0, LG/l0;->d:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, LY/d;->f0(Lv1/g;Lv1/h;)Lv1/i;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1

    .line 11
    :pswitch_0
    invoke-static {p0, p1}, LY/d;->f0(Lv1/g;Lv1/h;)Lv1/i;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    nop

    .line 17
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final g(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, LG/l0;->d:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-interface {p2, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1

    .line 11
    :pswitch_0
    invoke-interface {p2, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    nop

    .line 17
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final j(Lv1/h;)Lv1/g;
    .locals 1

    .line 1
    iget v0, p0, LG/l0;->d:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, LY/d;->R(Lv1/g;Lv1/h;)Lv1/g;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1

    .line 11
    :pswitch_0
    invoke-static {p0, p1}, LY/d;->R(Lv1/g;Lv1/h;)Lv1/g;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    nop

    .line 17
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final o(Lv1/i;)Lv1/i;
    .locals 1

    .line 1
    iget v0, p0, LG/l0;->d:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, LY/d;->g0(Lv1/g;Lv1/i;)Lv1/i;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1

    .line 11
    :pswitch_0
    invoke-static {p0, p1}, LY/d;->g0(Lv1/g;Lv1/i;)Lv1/i;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    nop

    .line 17
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final v(Lkotlin/jvm/functions/Function1;Lx1/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, LG/l0;->d:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG/l0;->f:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lr0/b0;

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-interface {p2}, Lv1/d;->l()Lv1/i;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sget-object v1, Lv1/e;->d:Lv1/e;

    .line 17
    .line 18
    invoke-interface {v0, v1}, Lv1/i;->j(Lv1/h;)Lv1/g;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    instance-of v1, v0, Lr0/b0;

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    check-cast v0, Lr0/b0;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    :cond_1
    :goto_0
    new-instance v1, LM1/f;

    .line 31
    .line 32
    invoke-static {p2}, LY/h;->w(Lv1/d;)Lv1/d;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    const/4 v2, 0x1

    .line 37
    invoke-direct {v1, v2, p2}, LM1/f;-><init>(ILv1/d;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, LM1/f;->q()V

    .line 41
    .line 42
    .line 43
    new-instance p2, LG/C;

    .line 44
    .line 45
    invoke-direct {p2, v1, p0, p1}, LG/C;-><init>(LM1/f;LG/l0;Lkotlin/jvm/functions/Function1;)V

    .line 46
    .line 47
    .line 48
    if-eqz v0, :cond_3

    .line 49
    .line 50
    iget-object p1, v0, Lr0/b0;->f:Landroid/view/Choreographer;

    .line 51
    .line 52
    iget-object v3, p0, LG/l0;->e:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v3, Landroid/view/Choreographer;

    .line 55
    .line 56
    invoke-static {p1, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_3

    .line 61
    .line 62
    iget-object p1, v0, Lr0/b0;->h:Ljava/lang/Object;

    .line 63
    .line 64
    monitor-enter p1

    .line 65
    :try_start_0
    iget-object v3, v0, Lr0/b0;->j:Ljava/util/ArrayList;

    .line 66
    .line 67
    invoke-virtual {v3, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    iget-boolean v3, v0, Lr0/b0;->m:Z

    .line 71
    .line 72
    if-nez v3, :cond_2

    .line 73
    .line 74
    iput-boolean v2, v0, Lr0/b0;->m:Z

    .line 75
    .line 76
    iget-object v2, v0, Lr0/b0;->f:Landroid/view/Choreographer;

    .line 77
    .line 78
    iget-object v3, v0, Lr0/b0;->n:Lr0/a0;

    .line 79
    .line 80
    invoke-virtual {v2, v3}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :catchall_0
    move-exception p2

    .line 85
    goto :goto_2

    .line 86
    :cond_2
    :goto_1
    monitor-exit p1

    .line 87
    new-instance p1, Lr0/c0;

    .line 88
    .line 89
    const/4 v2, 0x0

    .line 90
    invoke-direct {p1, v0, v2, p2}, Lr0/c0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1, p1}, LM1/f;->t(Lkotlin/jvm/functions/Function1;)V

    .line 94
    .line 95
    .line 96
    goto :goto_3

    .line 97
    :goto_2
    monitor-exit p1

    .line 98
    throw p2

    .line 99
    :cond_3
    iget-object p1, p0, LG/l0;->e:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast p1, Landroid/view/Choreographer;

    .line 102
    .line 103
    invoke-virtual {p1, p2}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 104
    .line 105
    .line 106
    new-instance p1, Lr0/c0;

    .line 107
    .line 108
    const/4 v0, 0x1

    .line 109
    invoke-direct {p1, p0, v0, p2}, Lr0/c0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v1, p1}, LM1/f;->t(Lkotlin/jvm/functions/Function1;)V

    .line 113
    .line 114
    .line 115
    :goto_3
    invoke-virtual {v1}, LM1/f;->p()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    return-object p1

    .line 120
    :pswitch_0
    instance-of v0, p2, LG/k0;

    .line 121
    .line 122
    if-eqz v0, :cond_4

    .line 123
    .line 124
    move-object v0, p2

    .line 125
    check-cast v0, LG/k0;

    .line 126
    .line 127
    iget v1, v0, LG/k0;->k:I

    .line 128
    .line 129
    const/high16 v2, -0x80000000

    .line 130
    .line 131
    and-int v3, v1, v2

    .line 132
    .line 133
    if-eqz v3, :cond_4

    .line 134
    .line 135
    sub-int/2addr v1, v2

    .line 136
    iput v1, v0, LG/k0;->k:I

    .line 137
    .line 138
    goto :goto_4

    .line 139
    :cond_4
    new-instance v0, LG/k0;

    .line 140
    .line 141
    invoke-direct {v0, p0, p2}, LG/k0;-><init>(LG/l0;Lx1/c;)V

    .line 142
    .line 143
    .line 144
    :goto_4
    iget-object p2, v0, LG/k0;->i:Ljava/lang/Object;

    .line 145
    .line 146
    sget-object v1, Lw1/a;->d:Lw1/a;

    .line 147
    .line 148
    iget v2, v0, LG/k0;->k:I

    .line 149
    .line 150
    const/4 v3, 0x2

    .line 151
    const/4 v4, 0x1

    .line 152
    if-eqz v2, :cond_7

    .line 153
    .line 154
    if-eq v2, v4, :cond_6

    .line 155
    .line 156
    if-ne v2, v3, :cond_5

    .line 157
    .line 158
    invoke-static {p2}, LY/d;->o0(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    goto :goto_7

    .line 162
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 163
    .line 164
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 165
    .line 166
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    throw p1

    .line 170
    :cond_6
    iget-object p1, v0, LG/k0;->h:Lkotlin/jvm/functions/Function1;

    .line 171
    .line 172
    iget-object v2, v0, LG/k0;->g:LG/l0;

    .line 173
    .line 174
    invoke-static {p2}, LY/d;->o0(Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    goto :goto_6

    .line 178
    :cond_7
    invoke-static {p2}, LY/d;->o0(Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    iget-object p2, p0, LG/l0;->f:Ljava/lang/Object;

    .line 182
    .line 183
    check-cast p2, LG/S;

    .line 184
    .line 185
    iput-object p0, v0, LG/k0;->g:LG/l0;

    .line 186
    .line 187
    iput-object p1, v0, LG/k0;->h:Lkotlin/jvm/functions/Function1;

    .line 188
    .line 189
    iput v4, v0, LG/k0;->k:I

    .line 190
    .line 191
    iget-object v2, p2, LG/S;->a:Ljava/lang/Object;

    .line 192
    .line 193
    monitor-enter v2

    .line 194
    :try_start_1
    iget-boolean v5, p2, LG/S;->d:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 195
    .line 196
    monitor-exit v2

    .line 197
    if-eqz v5, :cond_8

    .line 198
    .line 199
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 200
    .line 201
    goto :goto_5

    .line 202
    :cond_8
    new-instance v2, LM1/f;

    .line 203
    .line 204
    invoke-static {v0}, LY/h;->w(Lv1/d;)Lv1/d;

    .line 205
    .line 206
    .line 207
    move-result-object v5

    .line 208
    invoke-direct {v2, v4, v5}, LM1/f;-><init>(ILv1/d;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v2}, LM1/f;->q()V

    .line 212
    .line 213
    .line 214
    iget-object v4, p2, LG/S;->a:Ljava/lang/Object;

    .line 215
    .line 216
    monitor-enter v4

    .line 217
    :try_start_2
    iget-object v5, p2, LG/S;->b:Ljava/util/ArrayList;

    .line 218
    .line 219
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 220
    .line 221
    .line 222
    monitor-exit v4

    .line 223
    new-instance v4, LA/y;

    .line 224
    .line 225
    const/4 v5, 0x5

    .line 226
    invoke-direct {v4, p2, v5, v2}, LA/y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v2, v4}, LM1/f;->t(Lkotlin/jvm/functions/Function1;)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v2}, LM1/f;->p()Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object p2

    .line 236
    if-ne p2, v1, :cond_9

    .line 237
    .line 238
    goto :goto_5

    .line 239
    :cond_9
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 240
    .line 241
    :goto_5
    if-ne p2, v1, :cond_a

    .line 242
    .line 243
    goto :goto_8

    .line 244
    :cond_a
    move-object v2, p0

    .line 245
    :goto_6
    iget-object p2, v2, LG/l0;->e:Ljava/lang/Object;

    .line 246
    .line 247
    check-cast p2, LG/X;

    .line 248
    .line 249
    const/4 v2, 0x0

    .line 250
    iput-object v2, v0, LG/k0;->g:LG/l0;

    .line 251
    .line 252
    iput-object v2, v0, LG/k0;->h:Lkotlin/jvm/functions/Function1;

    .line 253
    .line 254
    iput v3, v0, LG/k0;->k:I

    .line 255
    .line 256
    invoke-interface {p2, p1, v0}, LG/X;->v(Lkotlin/jvm/functions/Function1;Lx1/c;)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object p2

    .line 260
    if-ne p2, v1, :cond_b

    .line 261
    .line 262
    goto :goto_8

    .line 263
    :cond_b
    :goto_7
    move-object v1, p2

    .line 264
    :goto_8
    return-object v1

    .line 265
    :catchall_1
    move-exception p1

    .line 266
    monitor-exit v4

    .line 267
    throw p1

    .line 268
    :catchall_2
    move-exception p1

    .line 269
    monitor-exit v2

    .line 270
    throw p1

    .line 271
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
