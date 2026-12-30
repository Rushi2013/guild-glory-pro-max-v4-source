.class public final Lm/J;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:I

.field public final b:Lj/r;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x12c

    .line 5
    .line 6
    iput v0, p0, Lm/J;->a:I

    .line 7
    .line 8
    sget-object v0, Lj/j;->a:Lj/r;

    .line 9
    .line 10
    new-instance v0, Lj/r;

    .line 11
    .line 12
    invoke-direct {v0}, Lj/r;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lm/J;->b:Lj/r;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Float;I)Lm/I;
    .locals 2

    .line 1
    new-instance v0, Lm/I;

    .line 2
    .line 3
    sget-object v1, Lm/x;->c:LA/s;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Lm/I;-><init>(Ljava/lang/Float;Lm/w;)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput p1, v0, Lm/I;->c:I

    .line 10
    .line 11
    iget-object p1, p0, Lm/J;->b:Lj/r;

    .line 12
    .line 13
    invoke-virtual {p1, p2, v0}, Lj/r;->h(ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method
