.class public final Ly/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LF0/t;


# instance fields
.field public a:Ly/u;

.field public b:LM1/k0;

.field public c:Ly/y;

.field public d:LP1/v;


# virtual methods
.method public final a(LY/e;)V
    .locals 5

    .line 1
    iget-object v0, p0, Ly/f;->c:Ly/y;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Landroid/graphics/Rect;

    .line 6
    .line 7
    iget v2, p1, LY/e;->a:F

    .line 8
    .line 9
    invoke-static {v2}, LF1/a;->a0(F)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    iget v3, p1, LY/e;->b:F

    .line 14
    .line 15
    invoke-static {v3}, LF1/a;->a0(F)I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    iget v4, p1, LY/e;->c:F

    .line 20
    .line 21
    invoke-static {v4}, LF1/a;->a0(F)I

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    iget p1, p1, LY/e;->d:F

    .line 26
    .line 27
    invoke-static {p1}, LF1/a;->a0(F)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    invoke-direct {v1, v2, v3, v4, p1}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 32
    .line 33
    .line 34
    iput-object v1, v0, Ly/y;->l:Landroid/graphics/Rect;

    .line 35
    .line 36
    iget-object p1, v0, Ly/y;->j:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_0

    .line 43
    .line 44
    iget-object p1, v0, Ly/y;->l:Landroid/graphics/Rect;

    .line 45
    .line 46
    if-eqz p1, :cond_0

    .line 47
    .line 48
    new-instance v1, Landroid/graphics/Rect;

    .line 49
    .line 50
    invoke-direct {v1, p1}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    .line 51
    .line 52
    .line 53
    iget-object p1, v0, Ly/y;->a:Landroid/view/View;

    .line 54
    .line 55
    invoke-virtual {p1, v1}, Landroid/view/View;->requestRectangleOnScreen(Landroid/graphics/Rect;)Z

    .line 56
    .line 57
    .line 58
    :cond_0
    return-void
.end method

.method public final b(LF0/y;LD/N;Lz0/D;Lr0/x0;LY/e;LY/e;)V
    .locals 1

    .line 1
    iget-object p4, p0, Ly/f;->c:Ly/y;

    .line 2
    .line 3
    if-eqz p4, :cond_2

    .line 4
    .line 5
    iget-object p4, p4, Ly/y;->m:Ly/v;

    .line 6
    .line 7
    iget-object v0, p4, Ly/v;->c:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v0

    .line 10
    :try_start_0
    iput-object p1, p4, Ly/v;->j:LF0/y;

    .line 11
    .line 12
    iput-object p2, p4, Ly/v;->l:LD/N;

    .line 13
    .line 14
    iput-object p3, p4, Ly/v;->k:Lz0/D;

    .line 15
    .line 16
    iput-object p5, p4, Ly/v;->m:LY/e;

    .line 17
    .line 18
    iput-object p6, p4, Ly/v;->n:LY/e;

    .line 19
    .line 20
    iget-boolean p1, p4, Ly/v;->e:Z

    .line 21
    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    iget-boolean p1, p4, Ly/v;->d:Z

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    :goto_0
    invoke-virtual {p4}, Ly/v;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    .line 34
    :cond_1
    monitor-exit v0

    .line 35
    goto :goto_2

    .line 36
    :goto_1
    monitor-exit v0

    .line 37
    throw p1

    .line 38
    :cond_2
    :goto_2
    return-void
.end method

.method public final c()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/f;->a:Ly/u;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Lr0/m0;->n:LG/T0;

    .line 6
    .line 7
    invoke-static {v0, v1}, Lq0/f;->i(Lq0/k;LG/p0;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lr0/S0;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    check-cast v0, Lr0/n0;

    .line 16
    .line 17
    invoke-virtual {v0}, Lr0/n0;->b()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final d(LF0/y;LF0/m;LP/h;Lw/r;)V
    .locals 8

    .line 1
    new-instance v7, LO0/g;

    .line 2
    .line 3
    const/4 v6, 0x3

    .line 4
    move-object v0, v7

    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p0

    .line 7
    move-object v3, p2

    .line 8
    move-object v4, p3

    .line 9
    move-object v5, p4

    .line 10
    invoke-direct/range {v0 .. v6}, LO0/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v7}, Ly/f;->j(LO0/g;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final e()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/f;->a:Ly/u;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Lr0/m0;->n:LG/T0;

    .line 6
    .line 7
    invoke-static {v0, v1}, Lq0/f;->i(Lq0/k;LG/p0;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lr0/S0;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    check-cast v0, Lr0/n0;

    .line 16
    .line 17
    invoke-virtual {v0}, Lr0/n0;->a()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final f()V
    .locals 12

    .line 1
    iget-object v0, p0, Ly/f;->b:LM1/k0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, v1}, LM1/d0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iput-object v1, p0, Ly/f;->b:LM1/k0;

    .line 10
    .line 11
    invoke-virtual {p0}, Ly/f;->i()LP1/q;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    check-cast v0, LP1/v;

    .line 18
    .line 19
    monitor-enter v0

    .line 20
    :try_start_0
    invoke-virtual {v0}, LP1/v;->o()J

    .line 21
    .line 22
    .line 23
    move-result-wide v1

    .line 24
    iget v3, v0, LP1/v;->n:I

    .line 25
    .line 26
    int-to-long v3, v3

    .line 27
    add-long v2, v1, v3

    .line 28
    .line 29
    iget-wide v4, v0, LP1/v;->m:J

    .line 30
    .line 31
    invoke-virtual {v0}, LP1/v;->o()J

    .line 32
    .line 33
    .line 34
    move-result-wide v6

    .line 35
    iget v1, v0, LP1/v;->n:I

    .line 36
    .line 37
    int-to-long v8, v1

    .line 38
    add-long/2addr v6, v8

    .line 39
    invoke-virtual {v0}, LP1/v;->o()J

    .line 40
    .line 41
    .line 42
    move-result-wide v8

    .line 43
    iget v1, v0, LP1/v;->n:I

    .line 44
    .line 45
    int-to-long v10, v1

    .line 46
    add-long/2addr v8, v10

    .line 47
    iget v1, v0, LP1/v;->o:I

    .line 48
    .line 49
    int-to-long v10, v1

    .line 50
    add-long/2addr v8, v10

    .line 51
    move-object v1, v0

    .line 52
    invoke-virtual/range {v1 .. v9}, LP1/v;->u(JJJJ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    .line 54
    .line 55
    monitor-exit v0

    .line 56
    goto :goto_0

    .line 57
    :catchall_0
    move-exception v1

    .line 58
    monitor-exit v0

    .line 59
    throw v1

    .line 60
    :cond_1
    :goto_0
    return-void
.end method

.method public final g(LF0/y;LF0/y;)V
    .locals 11

    .line 1
    iget-object v0, p0, Ly/f;->c:Ly/y;

    .line 2
    .line 3
    if-eqz v0, :cond_e

    .line 4
    .line 5
    iget-object v1, v0, Ly/y;->h:LF0/y;

    .line 6
    .line 7
    iget-wide v1, v1, LF0/y;->b:J

    .line 8
    .line 9
    iget-wide v3, p2, LF0/y;->b:J

    .line 10
    .line 11
    invoke-static {v1, v2, v3, v4}, Lz0/F;->a(JJ)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    iget-object v1, v0, Ly/y;->h:LF0/y;

    .line 19
    .line 20
    iget-object v1, v1, LF0/y;->c:Lz0/F;

    .line 21
    .line 22
    iget-object v3, p2, LF0/y;->c:Lz0/F;

    .line 23
    .line 24
    invoke-static {v1, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move v1, v2

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 34
    :goto_1
    iput-object p2, v0, Ly/y;->h:LF0/y;

    .line 35
    .line 36
    iget-object v3, v0, Ly/y;->j:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    move v4, v2

    .line 43
    :goto_2
    if-ge v4, v3, :cond_3

    .line 44
    .line 45
    iget-object v5, v0, Ly/y;->j:Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    check-cast v5, Ljava/lang/ref/WeakReference;

    .line 52
    .line 53
    invoke-virtual {v5}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    check-cast v5, Ly/A;

    .line 58
    .line 59
    if-nez v5, :cond_2

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_2
    iput-object p2, v5, Ly/A;->g:LF0/y;

    .line 63
    .line 64
    :goto_3
    add-int/lit8 v4, v4, 0x1

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_3
    iget-object v3, v0, Ly/y;->m:Ly/v;

    .line 68
    .line 69
    iget-object v4, v3, Ly/v;->c:Ljava/lang/Object;

    .line 70
    .line 71
    monitor-enter v4

    .line 72
    const/4 v5, 0x0

    .line 73
    :try_start_0
    iput-object v5, v3, Ly/v;->j:LF0/y;

    .line 74
    .line 75
    iput-object v5, v3, Ly/v;->l:LD/N;

    .line 76
    .line 77
    iput-object v5, v3, Ly/v;->k:Lz0/D;

    .line 78
    .line 79
    iput-object v5, v3, Ly/v;->m:LY/e;

    .line 80
    .line 81
    iput-object v5, v3, Ly/v;->n:LY/e;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    .line 83
    monitor-exit v4

    .line 84
    invoke-static {p1, p2}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    const/4 v4, -0x1

    .line 89
    if-eqz v3, :cond_6

    .line 90
    .line 91
    if-eqz v1, :cond_e

    .line 92
    .line 93
    iget-object p1, v0, Ly/y;->b:Ly/s;

    .line 94
    .line 95
    iget-wide v1, p2, LF0/y;->b:J

    .line 96
    .line 97
    invoke-static {v1, v2}, Lz0/F;->e(J)I

    .line 98
    .line 99
    .line 100
    move-result v7

    .line 101
    iget-wide v1, p2, LF0/y;->b:J

    .line 102
    .line 103
    invoke-static {v1, v2}, Lz0/F;->d(J)I

    .line 104
    .line 105
    .line 106
    move-result v8

    .line 107
    iget-object p2, v0, Ly/y;->h:LF0/y;

    .line 108
    .line 109
    iget-object p2, p2, LF0/y;->c:Lz0/F;

    .line 110
    .line 111
    if-eqz p2, :cond_4

    .line 112
    .line 113
    iget-wide v1, p2, Lz0/F;->a:J

    .line 114
    .line 115
    invoke-static {v1, v2}, Lz0/F;->e(J)I

    .line 116
    .line 117
    .line 118
    move-result p2

    .line 119
    move v9, p2

    .line 120
    goto :goto_4

    .line 121
    :cond_4
    move v9, v4

    .line 122
    :goto_4
    iget-object p2, v0, Ly/y;->h:LF0/y;

    .line 123
    .line 124
    iget-object p2, p2, LF0/y;->c:Lz0/F;

    .line 125
    .line 126
    if-eqz p2, :cond_5

    .line 127
    .line 128
    iget-wide v0, p2, Lz0/F;->a:J

    .line 129
    .line 130
    invoke-static {v0, v1}, Lz0/F;->d(J)I

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    :cond_5
    move v10, v4

    .line 135
    invoke-virtual {p1}, Ly/s;->t()Landroid/view/inputmethod/InputMethodManager;

    .line 136
    .line 137
    .line 138
    move-result-object v5

    .line 139
    iget-object p1, p1, Ly/s;->e:Ljava/lang/Object;

    .line 140
    .line 141
    move-object v6, p1

    .line 142
    check-cast v6, Landroid/view/View;

    .line 143
    .line 144
    invoke-virtual/range {v5 .. v10}, Landroid/view/inputmethod/InputMethodManager;->updateSelection(Landroid/view/View;IIII)V

    .line 145
    .line 146
    .line 147
    goto/16 :goto_9

    .line 148
    .line 149
    :cond_6
    if-eqz p1, :cond_8

    .line 150
    .line 151
    iget-object v1, p1, LF0/y;->a:Lz0/f;

    .line 152
    .line 153
    iget-object v1, v1, Lz0/f;->a:Ljava/lang/String;

    .line 154
    .line 155
    iget-object v3, p2, LF0/y;->a:Lz0/f;

    .line 156
    .line 157
    iget-object v3, v3, Lz0/f;->a:Ljava/lang/String;

    .line 158
    .line 159
    invoke-static {v1, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    if-eqz v1, :cond_7

    .line 164
    .line 165
    iget-wide v5, p1, LF0/y;->b:J

    .line 166
    .line 167
    iget-wide v7, p2, LF0/y;->b:J

    .line 168
    .line 169
    invoke-static {v5, v6, v7, v8}, Lz0/F;->a(JJ)Z

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    if-eqz v1, :cond_8

    .line 174
    .line 175
    iget-object p1, p1, LF0/y;->c:Lz0/F;

    .line 176
    .line 177
    iget-object p2, p2, LF0/y;->c:Lz0/F;

    .line 178
    .line 179
    invoke-static {p1, p2}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result p1

    .line 183
    if-nez p1, :cond_8

    .line 184
    .line 185
    :cond_7
    iget-object p1, v0, Ly/y;->b:Ly/s;

    .line 186
    .line 187
    invoke-virtual {p1}, Ly/s;->t()Landroid/view/inputmethod/InputMethodManager;

    .line 188
    .line 189
    .line 190
    move-result-object p2

    .line 191
    iget-object p1, p1, Ly/s;->e:Ljava/lang/Object;

    .line 192
    .line 193
    check-cast p1, Landroid/view/View;

    .line 194
    .line 195
    invoke-virtual {p2, p1}, Landroid/view/inputmethod/InputMethodManager;->restartInput(Landroid/view/View;)V

    .line 196
    .line 197
    .line 198
    goto/16 :goto_9

    .line 199
    .line 200
    :cond_8
    iget-object p1, v0, Ly/y;->j:Ljava/util/ArrayList;

    .line 201
    .line 202
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 203
    .line 204
    .line 205
    move-result p1

    .line 206
    :goto_5
    if-ge v2, p1, :cond_e

    .line 207
    .line 208
    iget-object p2, v0, Ly/y;->j:Ljava/util/ArrayList;

    .line 209
    .line 210
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object p2

    .line 214
    check-cast p2, Ljava/lang/ref/WeakReference;

    .line 215
    .line 216
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object p2

    .line 220
    check-cast p2, Ly/A;

    .line 221
    .line 222
    if-eqz p2, :cond_d

    .line 223
    .line 224
    iget-object v1, v0, Ly/y;->h:LF0/y;

    .line 225
    .line 226
    iget-object v3, v0, Ly/y;->b:Ly/s;

    .line 227
    .line 228
    iget-boolean v5, p2, Ly/A;->k:Z

    .line 229
    .line 230
    if-nez v5, :cond_9

    .line 231
    .line 232
    goto :goto_8

    .line 233
    :cond_9
    iput-object v1, p2, Ly/A;->g:LF0/y;

    .line 234
    .line 235
    iget-boolean v5, p2, Ly/A;->i:Z

    .line 236
    .line 237
    if-eqz v5, :cond_a

    .line 238
    .line 239
    iget p2, p2, Ly/A;->h:I

    .line 240
    .line 241
    invoke-static {v1}, LY/h;->f(LF0/y;)Landroid/view/inputmethod/ExtractedText;

    .line 242
    .line 243
    .line 244
    move-result-object v5

    .line 245
    invoke-virtual {v3}, Ly/s;->t()Landroid/view/inputmethod/InputMethodManager;

    .line 246
    .line 247
    .line 248
    move-result-object v6

    .line 249
    iget-object v7, v3, Ly/s;->e:Ljava/lang/Object;

    .line 250
    .line 251
    check-cast v7, Landroid/view/View;

    .line 252
    .line 253
    invoke-virtual {v6, v7, p2, v5}, Landroid/view/inputmethod/InputMethodManager;->updateExtractedText(Landroid/view/View;ILandroid/view/inputmethod/ExtractedText;)V

    .line 254
    .line 255
    .line 256
    :cond_a
    iget-object p2, v1, LF0/y;->c:Lz0/F;

    .line 257
    .line 258
    if-eqz p2, :cond_b

    .line 259
    .line 260
    iget-wide v5, p2, Lz0/F;->a:J

    .line 261
    .line 262
    invoke-static {v5, v6}, Lz0/F;->e(J)I

    .line 263
    .line 264
    .line 265
    move-result p2

    .line 266
    move v9, p2

    .line 267
    goto :goto_6

    .line 268
    :cond_b
    move v9, v4

    .line 269
    :goto_6
    iget-object p2, v1, LF0/y;->c:Lz0/F;

    .line 270
    .line 271
    if-eqz p2, :cond_c

    .line 272
    .line 273
    iget-wide v5, p2, Lz0/F;->a:J

    .line 274
    .line 275
    invoke-static {v5, v6}, Lz0/F;->d(J)I

    .line 276
    .line 277
    .line 278
    move-result p2

    .line 279
    move v10, p2

    .line 280
    goto :goto_7

    .line 281
    :cond_c
    move v10, v4

    .line 282
    :goto_7
    iget-wide v5, v1, LF0/y;->b:J

    .line 283
    .line 284
    invoke-static {v5, v6}, Lz0/F;->e(J)I

    .line 285
    .line 286
    .line 287
    move-result v7

    .line 288
    invoke-static {v5, v6}, Lz0/F;->d(J)I

    .line 289
    .line 290
    .line 291
    move-result v8

    .line 292
    invoke-virtual {v3}, Ly/s;->t()Landroid/view/inputmethod/InputMethodManager;

    .line 293
    .line 294
    .line 295
    move-result-object v5

    .line 296
    iget-object p2, v3, Ly/s;->e:Ljava/lang/Object;

    .line 297
    .line 298
    move-object v6, p2

    .line 299
    check-cast v6, Landroid/view/View;

    .line 300
    .line 301
    invoke-virtual/range {v5 .. v10}, Landroid/view/inputmethod/InputMethodManager;->updateSelection(Landroid/view/View;IIII)V

    .line 302
    .line 303
    .line 304
    :cond_d
    :goto_8
    add-int/lit8 v2, v2, 0x1

    .line 305
    .line 306
    goto :goto_5

    .line 307
    :catchall_0
    move-exception p1

    .line 308
    monitor-exit v4

    .line 309
    throw p1

    .line 310
    :cond_e
    :goto_9
    return-void
.end method

.method public final h()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Ly/f;->j(LO0/g;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final i()LP1/q;
    .locals 4

    .line 1
    iget-object v0, p0, Ly/f;->d:LP1/v;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    sget-boolean v0, Lx/d;->a:Z

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    return-object v0

    .line 12
    :cond_1
    const/4 v0, 0x1

    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x3

    .line 15
    const/4 v3, 0x2

    .line 16
    invoke-static {v0, v1, v2, v3}, LP1/w;->a(IIII)LP1/v;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Ly/f;->d:LP1/v;

    .line 21
    .line 22
    return-object v0
.end method

.method public final j(LO0/g;)V
    .locals 4

    .line 1
    iget-object v0, p0, Ly/f;->a:Ly/u;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v1, Ly/e;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v1, p1, p0, v0, v2}, Ly/e;-><init>(LO0/g;Ly/f;Ly/u;Lv1/d;)V

    .line 10
    .line 11
    .line 12
    iget-boolean p1, v0, LS/p;->p:Z

    .line 13
    .line 14
    if-nez p1, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    invoke-virtual {v0}, LS/p;->k0()LM1/w;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    new-instance v3, Ly/t;

    .line 22
    .line 23
    invoke-direct {v3, v0, v1, v2}, Ly/t;-><init>(Ly/u;Ly/e;Lv1/d;)V

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    const/4 v1, 0x4

    .line 28
    invoke-static {p1, v2, v1, v3, v0}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    :goto_0
    iput-object v2, p0, Ly/f;->b:LM1/k0;

    .line 33
    .line 34
    return-void
.end method

.method public final k(Ly/u;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/f;->a:Ly/u;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Ly/f;->a:Ly/u;

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v1, "Expected textInputModifierNode to be "

    .line 12
    .line 13
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string p1, " but was "

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Ly/f;->a:Ly/u;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw v0
.end method
