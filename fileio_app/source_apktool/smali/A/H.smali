.class public final LA/H;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# static fields
.field public static final f:LA/H;

.field public static final g:LA/H;

.field public static final h:LA/H;


# instance fields
.field public final synthetic e:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LA/H;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, v1, v2}, LA/H;-><init>(II)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LA/H;->f:LA/H;

    .line 9
    .line 10
    new-instance v0, LA/H;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-direct {v0, v1, v2}, LA/H;-><init>(II)V

    .line 15
    .line 16
    .line 17
    sput-object v0, LA/H;->g:LA/H;

    .line 18
    .line 19
    new-instance v0, LA/H;

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    const/4 v2, 0x2

    .line 23
    invoke-direct {v0, v1, v2}, LA/H;-><init>(II)V

    .line 24
    .line 25
    .line 26
    sput-object v0, LA/H;->h:LA/H;

    .line 27
    .line 28
    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    .line 1
    iput p2, p0, LA/H;->e:I

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, LA/H;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LF0/y;

    .line 7
    .line 8
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 9
    .line 10
    return-object p1

    .line 11
    :pswitch_0
    check-cast p1, Lm/l;

    .line 12
    .line 13
    iget v0, p1, Lm/l;->a:F

    .line 14
    .line 15
    iget p1, p1, Lm/l;->b:F

    .line 16
    .line 17
    invoke-static {v0, p1}, LY/d;->z(FF)J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    new-instance p1, LY/c;

    .line 22
    .line 23
    invoke-direct {p1, v0, v1}, LY/c;-><init>(J)V

    .line 24
    .line 25
    .line 26
    return-object p1

    .line 27
    :pswitch_1
    check-cast p1, LY/c;

    .line 28
    .line 29
    iget-wide v0, p1, LY/c;->a:J

    .line 30
    .line 31
    invoke-static {v0, v1}, LY/d;->b0(J)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    new-instance p1, Lm/l;

    .line 38
    .line 39
    invoke-static {v0, v1}, LY/c;->d(J)F

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    invoke-static {v0, v1}, LY/c;->e(J)F

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    invoke-direct {p1, v2, v0}, Lm/l;-><init>(FF)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    sget-object p1, LA/O;->a:Lm/l;

    .line 52
    .line 53
    :goto_0
    return-object p1

    .line 54
    nop

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
