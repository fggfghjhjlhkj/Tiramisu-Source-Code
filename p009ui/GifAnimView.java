package tir.p008am.p009ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Movie;
import android.graphics.Paint;
import android.os.SystemClock;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Loading.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m71d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m72d2 = {"Ltir/am/ui/GifAnimView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "movie", "Landroid/graphics/Movie;", "<init>", "(Landroid/content/Context;Landroid/graphics/Movie;)V", "paint", "Landroid/graphics/Paint;", "start", "", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
final class GifAnimView extends View {
    private final Movie movie;
    private final Paint paint;
    private long start;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GifAnimView(Context context, Movie movie) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(movie, "movie");
        this.movie = movie;
        this.paint = new Paint(3);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        long now = SystemClock.uptimeMillis();
        if (this.start == 0) {
            this.start = now;
        }
        int dur = this.movie.duration() > 0 ? this.movie.duration() : 1000;
        this.movie.setTime((int) ((now - this.start) % ((long) dur)));
        float scale = Math.min(getWidth() / this.movie.width(), getHeight() / this.movie.height());
        canvas.save();
        canvas.translate((getWidth() - (this.movie.width() * scale)) / 2.0f, (getHeight() - (this.movie.height() * scale)) / 2.0f);
        canvas.scale(scale, scale);
        this.movie.draw(canvas, 0.0f, 0.0f, this.paint);
        canvas.restore();
        invalidate();
    }
}
