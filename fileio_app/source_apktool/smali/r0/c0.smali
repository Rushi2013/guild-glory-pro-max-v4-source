.class public final Lr0/c0;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lr0/c0;->e:I

    iput-object p1, p0, Lr0/c0;->g:Ljava/lang/Object;

    iput-object p3, p0, Lr0/c0;->f:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Lr0/c0;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LG/I;

    .line 7
    .line 8
    new-instance p1, Lm/H;

    .line 9
    .line 10
    iget-object v0, p0, Lr0/c0;->g:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, LG/c0;

    .line 13
    .line 14
    iget-object v1, p0, Lr0/c0;->f:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v1, Lq/i;

    .line 17
    .line 18
    const/16 v2, 0x9

    .line 19
    .line 20
    invoke-direct {p1, v0, v2, v1}, Lm/H;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-object p1

    .line 24
    :pswitch_0
    check-cast p1, Li0/b;

    .line 25
    .line 26
    iget-object p1, p1, Li0/b;->a:Landroid/view/KeyEvent;

    .line 27
    .line 28
    invoke-virtual {p1}, Landroid/view/InputEvent;->getDevice()Landroid/view/InputDevice;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const/4 v1, 0x0

    .line 33
    if-nez v0, :cond_0

    .line 34
    .line 35
    goto/16 :goto_0

    .line 36
    .line 37
    :cond_0
    const/16 v2, 0x201

    .line 38
    .line 39
    invoke-virtual {v0, v2}, Landroid/view/InputDevice;->supportsSource(I)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-nez v2, :cond_1

    .line 44
    .line 45
    goto/16 :goto_0

    .line 46
    .line 47
    :cond_1
    invoke-virtual {v0}, Landroid/view/InputDevice;->isVirtual()Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_2

    .line 52
    .line 53
    goto/16 :goto_0

    .line 54
    .line 55
    :cond_2
    invoke-static {p1}, Li0/c;->A(Landroid/view/KeyEvent;)I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    const/4 v2, 0x2

    .line 60
    invoke-static {v0, v2}, LY/h;->o(II)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-nez v0, :cond_3

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_3
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getSource()I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    const/16 v2, 0x101

    .line 72
    .line 73
    if-ne v0, v2, :cond_4

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_4
    const/16 v0, 0x13

    .line 77
    .line 78
    invoke-static {p1, v0}, Lw/N;->i(Landroid/view/KeyEvent;I)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    iget-object v2, p0, Lr0/c0;->g:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v2, LX/h;

    .line 85
    .line 86
    if-eqz v0, :cond_5

    .line 87
    .line 88
    const/4 p1, 0x5

    .line 89
    check-cast v2, Landroidx/compose/ui/focus/b;

    .line 90
    .line 91
    invoke-virtual {v2, p1}, Landroidx/compose/ui/focus/b;->d(I)Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    goto :goto_0

    .line 96
    :cond_5
    const/16 v0, 0x14

    .line 97
    .line 98
    invoke-static {p1, v0}, Lw/N;->i(Landroid/view/KeyEvent;I)Z

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    if-eqz v0, :cond_6

    .line 103
    .line 104
    const/4 p1, 0x6

    .line 105
    check-cast v2, Landroidx/compose/ui/focus/b;

    .line 106
    .line 107
    invoke-virtual {v2, p1}, Landroidx/compose/ui/focus/b;->d(I)Z

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    goto :goto_0

    .line 112
    :cond_6
    const/16 v0, 0x15

    .line 113
    .line 114
    invoke-static {p1, v0}, Lw/N;->i(Landroid/view/KeyEvent;I)Z

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-eqz v0, :cond_7

    .line 119
    .line 120
    const/4 p1, 0x3

    .line 121
    check-cast v2, Landroidx/compose/ui/focus/b;

    .line 122
    .line 123
    invoke-virtual {v2, p1}, Landroidx/compose/ui/focus/b;->d(I)Z

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    goto :goto_0

    .line 128
    :cond_7
    const/16 v0, 0x16

    .line 129
    .line 130
    invoke-static {p1, v0}, Lw/N;->i(Landroid/view/KeyEvent;I)Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-eqz v0, :cond_8

    .line 135
    .line 136
    const/4 p1, 0x4

    .line 137
    check-cast v2, Landroidx/compose/ui/focus/b;

    .line 138
    .line 139
    invoke-virtual {v2, p1}, Landroidx/compose/ui/focus/b;->d(I)Z

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    goto :goto_0

    .line 144
    :cond_8
    const/16 v0, 0x17

    .line 145
    .line 146
    invoke-static {p1, v0}, Lw/N;->i(Landroid/view/KeyEvent;I)Z

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    if-eqz p1, :cond_a

    .line 151
    .line 152
    iget-object p1, p0, Lr0/c0;->f:Ljava/lang/Object;

    .line 153
    .line 154
    check-cast p1, Lw/Q;

    .line 155
    .line 156
    iget-object p1, p1, Lw/Q;->c:Lr0/S0;

    .line 157
    .line 158
    if-eqz p1, :cond_9

    .line 159
    .line 160
    check-cast p1, Lr0/n0;

    .line 161
    .line 162
    invoke-virtual {p1}, Lr0/n0;->b()V

    .line 163
    .line 164
    .line 165
    :cond_9
    const/4 v1, 0x1

    .line 166
    :cond_a
    :goto_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    return-object p1

    .line 171
    :pswitch_1
    check-cast p1, Li0/b;

    .line 172
    .line 173
    iget-object p1, p1, Li0/b;->a:Landroid/view/KeyEvent;

    .line 174
    .line 175
    iget-object v0, p0, Lr0/c0;->g:Ljava/lang/Object;

    .line 176
    .line 177
    check-cast v0, Lw/Q;

    .line 178
    .line 179
    invoke-virtual {v0}, Lw/Q;->a()Lw/G;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    sget-object v1, Lw/G;->e:Lw/G;

    .line 184
    .line 185
    if-ne v0, v1, :cond_b

    .line 186
    .line 187
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 188
    .line 189
    .line 190
    move-result v0

    .line 191
    const/4 v1, 0x4

    .line 192
    if-ne v0, v1, :cond_b

    .line 193
    .line 194
    invoke-static {p1}, Li0/c;->A(Landroid/view/KeyEvent;)I

    .line 195
    .line 196
    .line 197
    move-result p1

    .line 198
    const/4 v0, 0x1

    .line 199
    invoke-static {p1, v0}, LY/h;->o(II)Z

    .line 200
    .line 201
    .line 202
    move-result p1

    .line 203
    if-eqz p1, :cond_b

    .line 204
    .line 205
    iget-object p1, p0, Lr0/c0;->f:Ljava/lang/Object;

    .line 206
    .line 207
    check-cast p1, LA/b0;

    .line 208
    .line 209
    const/4 v1, 0x0

    .line 210
    invoke-virtual {p1, v1}, LA/b0;->e(LY/c;)V

    .line 211
    .line 212
    .line 213
    goto :goto_1

    .line 214
    :cond_b
    const/4 v0, 0x0

    .line 215
    :goto_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    return-object p1

    .line 220
    :pswitch_2
    check-cast p1, LG/I;

    .line 221
    .line 222
    iget-object p1, p0, Lr0/c0;->g:Ljava/lang/Object;

    .line 223
    .line 224
    check-cast p1, Lt/I;

    .line 225
    .line 226
    iget-object v0, p1, Lt/I;->c:Ljava/util/LinkedHashSet;

    .line 227
    .line 228
    iget-object v1, p0, Lr0/c0;->f:Ljava/lang/Object;

    .line 229
    .line 230
    invoke-interface {v0, v1}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    new-instance v0, Lm/H;

    .line 234
    .line 235
    const/16 v2, 0x8

    .line 236
    .line 237
    invoke-direct {v0, p1, v2, v1}, Lm/H;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 238
    .line 239
    .line 240
    return-object v0

    .line 241
    :pswitch_3
    check-cast p1, Lr0/l;

    .line 242
    .line 243
    iget-object v0, p0, Lr0/c0;->g:Ljava/lang/Object;

    .line 244
    .line 245
    check-cast v0, Lr0/s1;

    .line 246
    .line 247
    iget-boolean v1, v0, Lr0/s1;->f:Z

    .line 248
    .line 249
    if-nez v1, :cond_d

    .line 250
    .line 251
    iget-object p1, p1, Lr0/l;->a:Landroidx/lifecycle/u;

    .line 252
    .line 253
    invoke-interface {p1}, Landroidx/lifecycle/u;->getLifecycle()Landroidx/lifecycle/p;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    iget-object v1, p0, Lr0/c0;->f:Ljava/lang/Object;

    .line 258
    .line 259
    check-cast v1, LO/o;

    .line 260
    .line 261
    iput-object v1, v0, Lr0/s1;->h:LO/o;

    .line 262
    .line 263
    iget-object v2, v0, Lr0/s1;->g:Landroidx/lifecycle/p;

    .line 264
    .line 265
    if-nez v2, :cond_c

    .line 266
    .line 267
    iput-object p1, v0, Lr0/s1;->g:Landroidx/lifecycle/p;

    .line 268
    .line 269
    invoke-virtual {p1, v0}, Landroidx/lifecycle/p;->a(Landroidx/lifecycle/t;)V

    .line 270
    .line 271
    .line 272
    goto :goto_2

    .line 273
    :cond_c
    check-cast p1, Landroidx/lifecycle/w;

    .line 274
    .line 275
    iget-object p1, p1, Landroidx/lifecycle/w;->c:Landroidx/lifecycle/o;

    .line 276
    .line 277
    sget-object v2, Landroidx/lifecycle/o;->f:Landroidx/lifecycle/o;

    .line 278
    .line 279
    invoke-virtual {p1, v2}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 280
    .line 281
    .line 282
    move-result p1

    .line 283
    if-ltz p1, :cond_d

    .line 284
    .line 285
    new-instance p1, Lr0/r1;

    .line 286
    .line 287
    const/4 v2, 0x1

    .line 288
    invoke-direct {p1, v0, v1, v2}, Lr0/r1;-><init>(Lr0/s1;LO/o;I)V

    .line 289
    .line 290
    .line 291
    new-instance v1, LO/o;

    .line 292
    .line 293
    const v2, -0x773f589e

    .line 294
    .line 295
    .line 296
    const/4 v3, 0x1

    .line 297
    invoke-direct {v1, v2, p1, v3}, LO/o;-><init>(ILjava/lang/Object;Z)V

    .line 298
    .line 299
    .line 300
    iget-object p1, v0, Lr0/s1;->e:LG/u;

    .line 301
    .line 302
    invoke-virtual {p1, v1}, LG/u;->j(LO/o;)V

    .line 303
    .line 304
    .line 305
    :cond_d
    :goto_2
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 306
    .line 307
    return-object p1

    .line 308
    :pswitch_4
    check-cast p1, Ljava/lang/Throwable;

    .line 309
    .line 310
    iget-object p1, p0, Lr0/c0;->g:Ljava/lang/Object;

    .line 311
    .line 312
    check-cast p1, LG/l0;

    .line 313
    .line 314
    iget-object p1, p1, LG/l0;->e:Ljava/lang/Object;

    .line 315
    .line 316
    check-cast p1, Landroid/view/Choreographer;

    .line 317
    .line 318
    iget-object v0, p0, Lr0/c0;->f:Ljava/lang/Object;

    .line 319
    .line 320
    check-cast v0, LG/C;

    .line 321
    .line 322
    invoke-virtual {p1, v0}, Landroid/view/Choreographer;->removeFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 323
    .line 324
    .line 325
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 326
    .line 327
    return-object p1

    .line 328
    :pswitch_5
    check-cast p1, Ljava/lang/Throwable;

    .line 329
    .line 330
    iget-object p1, p0, Lr0/c0;->g:Ljava/lang/Object;

    .line 331
    .line 332
    check-cast p1, Lr0/b0;

    .line 333
    .line 334
    iget-object v0, p0, Lr0/c0;->f:Ljava/lang/Object;

    .line 335
    .line 336
    check-cast v0, LG/C;

    .line 337
    .line 338
    iget-object v1, p1, Lr0/b0;->h:Ljava/lang/Object;

    .line 339
    .line 340
    monitor-enter v1

    .line 341
    :try_start_0
    iget-object p1, p1, Lr0/b0;->j:Ljava/util/ArrayList;

    .line 342
    .line 343
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 344
    .line 345
    .line 346
    monitor-exit v1

    .line 347
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 348
    .line 349
    return-object p1

    .line 350
    :catchall_0
    move-exception p1

    .line 351
    monitor-exit v1

    .line 352
    throw p1

    .line 353
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
