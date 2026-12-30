.class public abstract LP1/w;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LR1/u;

.field public static final b:LR1/u;

.field public static final c:LR1/u;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LR1/u;

    .line 2
    .line 3
    const-string v1, "NO_VALUE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, LR1/u;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LP1/w;->a:LR1/u;

    .line 10
    .line 11
    new-instance v0, LR1/u;

    .line 12
    .line 13
    const-string v1, "NONE"

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-direct {v0, v1, v2}, LR1/u;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, LP1/w;->b:LR1/u;

    .line 20
    .line 21
    new-instance v0, LR1/u;

    .line 22
    .line 23
    const-string v1, "PENDING"

    .line 24
    .line 25
    invoke-direct {v0, v1, v2}, LR1/u;-><init>(Ljava/lang/String;I)V

    .line 26
    .line 27
    .line 28
    sput-object v0, LP1/w;->c:LR1/u;

    .line 29
    .line 30
    return-void
.end method

.method public static a(IIII)LP1/v;
    .locals 2

    .line 1
    and-int/lit8 v0, p3, 0x1

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move p0, v1

    .line 7
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 8
    .line 9
    if-eqz p3, :cond_1

    .line 10
    .line 11
    move p1, v1

    .line 12
    :cond_1
    if-ltz p0, :cond_6

    .line 13
    .line 14
    if-ltz p1, :cond_5

    .line 15
    .line 16
    if-gtz p0, :cond_3

    .line 17
    .line 18
    if-gtz p1, :cond_3

    .line 19
    .line 20
    const/4 p3, 0x1

    .line 21
    if-ne p2, p3, :cond_2

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    invoke-static {p2}, LA/m;->p(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const-string p1, "replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy "

    .line 29
    .line 30
    invoke-virtual {p1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 35
    .line 36
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p1

    .line 44
    :cond_3
    :goto_0
    add-int/2addr p1, p0

    .line 45
    if-gez p1, :cond_4

    .line 46
    .line 47
    const p1, 0x7fffffff

    .line 48
    .line 49
    .line 50
    :cond_4
    new-instance p3, LP1/v;

    .line 51
    .line 52
    invoke-direct {p3, p0, p1, p2}, LP1/v;-><init>(III)V

    .line 53
    .line 54
    .line 55
    return-object p3

    .line 56
    :cond_5
    const-string p0, "extraBufferCapacity cannot be negative, but was "

    .line 57
    .line 58
    invoke-static {p0, p1}, LA/m;->d(Ljava/lang/String;I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 63
    .line 64
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p1

    .line 72
    :cond_6
    const-string p1, "replay cannot be negative, but was "

    .line 73
    .line 74
    invoke-static {p1, p0}, LA/m;->d(Ljava/lang/String;I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 79
    .line 80
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    throw p1
.end method

.method public static final b([Ljava/lang/Object;JLjava/lang/Object;)V
    .locals 0

    .line 1
    long-to-int p1, p1

    .line 2
    array-length p2, p0

    .line 3
    add-int/lit8 p2, p2, -0x1

    .line 4
    .line 5
    and-int/2addr p1, p2

    .line 6
    aput-object p3, p0, p1

    .line 7
    .line 8
    return-void
.end method

.method public static final c(LP1/e;)LP1/e;
    .locals 1

    .line 1
    instance-of v0, p0, LP1/E;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    instance-of v0, p0, LP1/d;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    move-object v0, p0

    .line 11
    check-cast v0, LP1/d;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    new-instance v0, LP1/d;

    .line 18
    .line 19
    invoke-direct {v0, p0}, LP1/d;-><init>(LP1/e;)V

    .line 20
    .line 21
    .line 22
    move-object p0, v0

    .line 23
    :goto_0
    return-object p0
.end method

.method public static final d(LP1/f;LO1/n;ZLx1/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p3, LP1/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LP1/g;

    .line 7
    .line 8
    iget v1, v0, LP1/g;->l:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LP1/g;->l:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LP1/g;

    .line 21
    .line 22
    invoke-direct {v0, p3}, Lx1/c;-><init>(Lv1/d;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LP1/g;->k:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lw1/a;->d:Lw1/a;

    .line 28
    .line 29
    iget v2, v0, LP1/g;->l:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_4

    .line 35
    .line 36
    if-eq v2, v5, :cond_3

    .line 37
    .line 38
    if-ne v2, v4, :cond_2

    .line 39
    .line 40
    iget-boolean p2, v0, LP1/g;->j:Z

    .line 41
    .line 42
    iget-object p0, v0, LP1/g;->i:LO1/a;

    .line 43
    .line 44
    iget-object p1, v0, LP1/g;->h:LO1/p;

    .line 45
    .line 46
    iget-object v2, v0, LP1/g;->g:LP1/f;

    .line 47
    .line 48
    :try_start_0
    invoke-static {p3}, LY/d;->o0(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    .line 51
    :cond_1
    move-object v6, v2

    .line 52
    move-object v2, p0

    .line 53
    move-object p0, v6

    .line 54
    goto :goto_1

    .line 55
    :catchall_0
    move-exception p0

    .line 56
    goto :goto_3

    .line 57
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    .line 61
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p0

    .line 65
    :cond_3
    iget-boolean p2, v0, LP1/g;->j:Z

    .line 66
    .line 67
    iget-object p0, v0, LP1/g;->i:LO1/a;

    .line 68
    .line 69
    iget-object p1, v0, LP1/g;->h:LO1/p;

    .line 70
    .line 71
    iget-object v2, v0, LP1/g;->g:LP1/f;

    .line 72
    .line 73
    :try_start_1
    invoke-static {p3}, LY/d;->o0(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 74
    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_4
    invoke-static {p3}, LY/d;->o0(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    :try_start_2
    iget-object p3, p1, LO1/n;->g:LO1/b;

    .line 81
    .line 82
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    new-instance v2, LO1/a;

    .line 86
    .line 87
    invoke-direct {v2, p3}, LO1/a;-><init>(LO1/b;)V

    .line 88
    .line 89
    .line 90
    :goto_1
    iput-object p0, v0, LP1/g;->g:LP1/f;

    .line 91
    .line 92
    iput-object p1, v0, LP1/g;->h:LO1/p;

    .line 93
    .line 94
    iput-object v2, v0, LP1/g;->i:LO1/a;

    .line 95
    .line 96
    iput-boolean p2, v0, LP1/g;->j:Z

    .line 97
    .line 98
    iput v5, v0, LP1/g;->l:I

    .line 99
    .line 100
    invoke-virtual {v2, v0}, LO1/a;->b(Lx1/c;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p3

    .line 104
    if-ne p3, v1, :cond_5

    .line 105
    .line 106
    return-object v1

    .line 107
    :cond_5
    move-object v6, v2

    .line 108
    move-object v2, p0

    .line 109
    move-object p0, v6

    .line 110
    :goto_2
    check-cast p3, Ljava/lang/Boolean;

    .line 111
    .line 112
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 113
    .line 114
    .line 115
    move-result p3

    .line 116
    if-eqz p3, :cond_6

    .line 117
    .line 118
    invoke-virtual {p0}, LO1/a;->c()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p3

    .line 122
    iput-object v2, v0, LP1/g;->g:LP1/f;

    .line 123
    .line 124
    iput-object p1, v0, LP1/g;->h:LO1/p;

    .line 125
    .line 126
    iput-object p0, v0, LP1/g;->i:LO1/a;

    .line 127
    .line 128
    iput-boolean p2, v0, LP1/g;->j:Z

    .line 129
    .line 130
    iput v4, v0, LP1/g;->l:I

    .line 131
    .line 132
    invoke-interface {v2, p3, v0}, LP1/f;->a(Ljava/lang/Object;Lv1/d;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object p3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 136
    if-ne p3, v1, :cond_1

    .line 137
    .line 138
    return-object v1

    .line 139
    :cond_6
    if-eqz p2, :cond_7

    .line 140
    .line 141
    invoke-interface {p1, v3}, LO1/p;->a(Ljava/util/concurrent/CancellationException;)V

    .line 142
    .line 143
    .line 144
    :cond_7
    sget-object p0, Lr1/m;->a:Lr1/m;

    .line 145
    .line 146
    return-object p0

    .line 147
    :goto_3
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 148
    :catchall_1
    move-exception p3

    .line 149
    if-eqz p2, :cond_a

    .line 150
    .line 151
    instance-of p2, p0, Ljava/util/concurrent/CancellationException;

    .line 152
    .line 153
    if-eqz p2, :cond_8

    .line 154
    .line 155
    move-object v3, p0

    .line 156
    check-cast v3, Ljava/util/concurrent/CancellationException;

    .line 157
    .line 158
    :cond_8
    if-nez v3, :cond_9

    .line 159
    .line 160
    new-instance v3, Ljava/util/concurrent/CancellationException;

    .line 161
    .line 162
    const-string p2, "Channel was consumed, consumer had failed"

    .line 163
    .line 164
    invoke-direct {v3, p2}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v3, p0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 168
    .line 169
    .line 170
    :cond_9
    invoke-interface {p1, v3}, LO1/p;->a(Ljava/util/concurrent/CancellationException;)V

    .line 171
    .line 172
    .line 173
    :cond_a
    throw p3
.end method

.method public static final e(LP1/e;Lkotlin/jvm/functions/Function2;Lx1/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p2, LP1/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LP1/m;

    .line 7
    .line 8
    iget v1, v0, LP1/m;->k:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LP1/m;->k:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LP1/m;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lx1/c;-><init>(Lv1/d;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LP1/m;->j:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lw1/a;->d:Lw1/a;

    .line 28
    .line 29
    iget v2, v0, LP1/m;->k:I

    .line 30
    .line 31
    sget-object v3, LQ1/c;->b:LR1/u;

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v4, :cond_1

    .line 37
    .line 38
    iget-object p0, v0, LP1/m;->i:LA/M;

    .line 39
    .line 40
    iget-object p1, v0, LP1/m;->h:LD1/t;

    .line 41
    .line 42
    iget-object v0, v0, LP1/m;->g:Lkotlin/jvm/functions/Function2;

    .line 43
    .line 44
    :try_start_0
    invoke-static {p2}, LY/d;->o0(Ljava/lang/Object;)V
    :try_end_0
    .catch LQ1/a; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    .line 46
    .line 47
    goto :goto_2

    .line 48
    :catch_0
    move-exception p2

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p0

    .line 58
    :cond_2
    invoke-static {p2}, LY/d;->o0(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    new-instance p2, LD1/t;

    .line 62
    .line 63
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object v3, p2, LD1/t;->d:Ljava/lang/Object;

    .line 67
    .line 68
    new-instance v2, LA/M;

    .line 69
    .line 70
    invoke-direct {v2, p1, p2}, LA/M;-><init>(Lkotlin/jvm/functions/Function2;LD1/t;)V

    .line 71
    .line 72
    .line 73
    :try_start_1
    iput-object p1, v0, LP1/m;->g:Lkotlin/jvm/functions/Function2;

    .line 74
    .line 75
    iput-object p2, v0, LP1/m;->h:LD1/t;

    .line 76
    .line 77
    iput-object v2, v0, LP1/m;->i:LA/M;

    .line 78
    .line 79
    iput v4, v0, LP1/m;->k:I

    .line 80
    .line 81
    invoke-interface {p0, v2, v0}, LP1/e;->i(LP1/f;Lv1/d;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p0
    :try_end_1
    .catch LQ1/a; {:try_start_1 .. :try_end_1} :catch_1

    .line 85
    if-ne p0, v1, :cond_3

    .line 86
    .line 87
    goto :goto_3

    .line 88
    :cond_3
    move-object v0, p1

    .line 89
    move-object p1, p2

    .line 90
    goto :goto_2

    .line 91
    :catch_1
    move-exception p0

    .line 92
    move-object v0, p1

    .line 93
    move-object p1, p2

    .line 94
    move-object p2, p0

    .line 95
    move-object p0, v2

    .line 96
    :goto_1
    iget-object v1, p2, LQ1/a;->d:LA/M;

    .line 97
    .line 98
    if-ne v1, p0, :cond_5

    .line 99
    .line 100
    :goto_2
    iget-object v1, p1, LD1/t;->d:Ljava/lang/Object;

    .line 101
    .line 102
    if-eq v1, v3, :cond_4

    .line 103
    .line 104
    :goto_3
    return-object v1

    .line 105
    :cond_4
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 106
    .line 107
    new-instance p1, Ljava/lang/StringBuilder;

    .line 108
    .line 109
    const-string p2, "Expected at least one element matching the predicate "

    .line 110
    .line 111
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    throw p0

    .line 125
    :cond_5
    throw p2
.end method

.method public static final f(LA/Z;LR1/d;LP1/D;Ljava/lang/Float;)LP1/s;
    .locals 10

    .line 1
    const/4 v0, 0x7

    .line 2
    sget-object v1, LO1/f;->b:LO1/e;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    sget-object v1, LO1/e;->a:LO1/e;

    .line 8
    .line 9
    new-instance v1, Ly/s;

    .line 10
    .line 11
    sget-object v2, Lv1/j;->d:Lv1/j;

    .line 12
    .line 13
    invoke-direct {v1, p0, v0, v2}, Ly/s;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    new-instance p0, LP1/G;

    .line 17
    .line 18
    invoke-direct {p0, p3}, LP1/G;-><init>(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    sget-object v0, LP1/z;->a:LP1/A;

    .line 22
    .line 23
    invoke-virtual {p2, v0}, LP1/D;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v2, 0x1

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    move v0, v2

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v0, 0x4

    .line 33
    :goto_0
    new-instance v9, LP1/p;

    .line 34
    .line 35
    iget-object v3, v1, Ly/s;->e:Ljava/lang/Object;

    .line 36
    .line 37
    move-object v5, v3

    .line 38
    check-cast v5, LP1/e;

    .line 39
    .line 40
    const/4 v8, 0x0

    .line 41
    move-object v3, v9

    .line 42
    move-object v4, p2

    .line 43
    move-object v6, p0

    .line 44
    move-object v7, p3

    .line 45
    invoke-direct/range {v3 .. v8}, LP1/p;-><init>(LP1/D;LP1/e;LP1/G;Ljava/lang/Float;Lv1/d;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1}, LR1/d;->n()Lv1/i;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iget-object p2, v1, Ly/s;->f:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p2, Lv1/i;

    .line 55
    .line 56
    invoke-static {p1, p2, v2}, LM1/x;->g(Lv1/i;Lv1/i;Z)Lv1/i;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    sget-object p2, LM1/D;->a:LT1/d;

    .line 61
    .line 62
    if-eq p1, p2, :cond_1

    .line 63
    .line 64
    sget-object p3, Lv1/e;->d:Lv1/e;

    .line 65
    .line 66
    invoke-interface {p1, p3}, Lv1/i;->j(Lv1/h;)Lv1/g;

    .line 67
    .line 68
    .line 69
    move-result-object p3

    .line 70
    if-nez p3, :cond_1

    .line 71
    .line 72
    invoke-interface {p1, p2}, Lv1/i;->o(Lv1/i;)Lv1/i;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    :cond_1
    if-eqz v0, :cond_3

    .line 77
    .line 78
    const/4 p2, 0x2

    .line 79
    if-ne v0, p2, :cond_2

    .line 80
    .line 81
    new-instance p2, LM1/e0;

    .line 82
    .line 83
    invoke-direct {p2, p1, v9}, LM1/e0;-><init>(Lv1/i;Lkotlin/jvm/functions/Function2;)V

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_2
    new-instance p2, LM1/k0;

    .line 88
    .line 89
    invoke-direct {p2, p1, v2}, LM1/a;-><init>(Lv1/i;Z)V

    .line 90
    .line 91
    .line 92
    :goto_1
    invoke-virtual {p2, v0, p2, v9}, LM1/a;->g0(ILM1/a;Lkotlin/jvm/functions/Function2;)V

    .line 93
    .line 94
    .line 95
    new-instance p1, LP1/s;

    .line 96
    .line 97
    invoke-direct {p1, p0}, LP1/s;-><init>(LP1/G;)V

    .line 98
    .line 99
    .line 100
    return-object p1

    .line 101
    :cond_3
    const/4 p0, 0x0

    .line 102
    throw p0
.end method
