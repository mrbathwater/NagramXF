package org.telegram.messenger;

import android.app.Activity;
import android.graphics.Bitmap;

/**
 * Set by the standalone editor app (Glurp Edits) before anything else starts. The editor reuses the
 * photo and video editor of this tree with no account and no network: where the client would log
 * in, connect, register for pushes or load plugins, it checks this flag and does nothing.
 */
public final class EditorBuild {

    /** What the editor app plugs into the media editor's toolbar. */
    public interface Delegate {
        /** The text recognition button of a photo: `bitmap` is the picture as the viewer holds it, or null. */
        void onRecognizeText(Activity activity, Bitmap bitmap);

        /** A long press on Done. Run `done` to go on as if Done was pressed; return false to ignore the press. */
        boolean onDoneLongPress(Activity activity, android.view.View button, Runnable done);
    }

    public static volatile boolean ENABLED;

    /** Whether a photo gets the adjustments tool (a video always does). */
    public static boolean PHOTO_ADJUST = false;
    /** Whether the drawing screen offers stickers and the emoji keyboard, which need an account. */
    public static boolean PAINT_STICKERS = false;

    public static Delegate delegate;

    /** True when the drawing screen must stay clear of stickers, emoji packs and the emoji keyboard. */
    public static boolean plainPaint() {
        return ENABLED && !PAINT_STICKERS;
    }

    private EditorBuild() {
    }
}
