.class public final Ll/B;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ll/C;


# direct methods
.method public synthetic constructor <init>(Ll/C;I)V
    .locals 0

    .line 1
    iput p2, p0, Ll/B;->e:I

    iput-object p1, p0, Ll/B;->f:Ll/C;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Ll/B;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lm/b0;

    .line 7
    .line 8
    sget-object v0, Ll/u;->d:Ll/u;

    .line 9
    .line 10
    sget-object v1, Ll/u;->e:Ll/u;

    .line 11
    .line 12
    invoke-interface {p1, v0, v1}, Lm/b0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v2, p0, Ll/B;->f:Ll/C;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object p1, v2, Ll/C;->r:Ll/D;

    .line 21
    .line 22
    iget-object p1, p1, Ll/D;->a:Ll/L;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    sget-object p1, Ll/z;->c:Lm/Q;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    sget-object v0, Ll/u;->f:Ll/u;

    .line 31
    .line 32
    invoke-interface {p1, v1, v0}, Lm/b0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_1

    .line 37
    .line 38
    iget-object p1, v2, Ll/C;->s:Ll/E;

    .line 39
    .line 40
    iget-object p1, p1, Ll/E;->a:Ll/L;

    .line 41
    .line 42
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    sget-object p1, Ll/z;->c:Lm/Q;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    sget-object p1, Ll/z;->c:Lm/Q;

    .line 49
    .line 50
    :goto_0
    return-object p1

    .line 51
    :pswitch_0
    check-cast p1, Lm/b0;

    .line 52
    .line 53
    sget-object v0, Ll/u;->d:Ll/u;

    .line 54
    .line 55
    sget-object v1, Ll/u;->e:Ll/u;

    .line 56
    .line 57
    invoke-interface {p1, v0, v1}, Lm/b0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    const/4 v2, 0x0

    .line 62
    iget-object v3, p0, Ll/B;->f:Ll/C;

    .line 63
    .line 64
    if-eqz v0, :cond_2

    .line 65
    .line 66
    iget-object p1, v3, Ll/C;->r:Ll/D;

    .line 67
    .line 68
    iget-object p1, p1, Ll/D;->a:Ll/L;

    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_2
    sget-object v0, Ll/u;->f:Ll/u;

    .line 75
    .line 76
    invoke-interface {p1, v1, v0}, Lm/b0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    if-eqz p1, :cond_3

    .line 81
    .line 82
    iget-object p1, v3, Ll/C;->s:Ll/E;

    .line 83
    .line 84
    iget-object p1, p1, Ll/E;->a:Ll/L;

    .line 85
    .line 86
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_3
    sget-object v2, Ll/z;->d:Lm/Q;

    .line 91
    .line 92
    :goto_1
    if-nez v2, :cond_4

    .line 93
    .line 94
    sget-object v2, Ll/z;->d:Lm/Q;

    .line 95
    .line 96
    :cond_4
    return-object v2

    .line 97
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
