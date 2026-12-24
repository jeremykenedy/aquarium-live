package com.jeremykenedy.aquariumlive;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.service.dreams.DreamService;
import android.view.Surface;
import android.view.TextureView;
import android.widget.Toast;

import java.io.IOException;

/** The filmed reef uses one silent local decoder, only while both view and surface are active. */
final class ReefView extends TextureView implements TextureView.SurfaceTextureListener {
    private final int firstFrameMs;
    private boolean active;
    private Surface surface;
    private MediaPlayer player;

    ReefView(Context context, int firstFrameMs) {
        super(context);
        this.firstFrameMs = firstFrameMs;
        setSurfaceTextureListener(this);
    }

    @Override public void onSurfaceTextureAvailable(SurfaceTexture texture, int width, int height) {
        surface = new Surface(texture);
        open();
    }

    @Override public void onSurfaceTextureSizeChanged(SurfaceTexture texture, int width, int height) {}

    @Override public void onSurfaceTextureUpdated(SurfaceTexture texture) {}

    @Override public boolean onSurfaceTextureDestroyed(SurfaceTexture texture) {
        close();
        surface.release();
        surface = null;
        return true;
    }

    void resume() {
        active = true;
        open();
    }

    void pause() {
        active = false;
        close();
    }

    private void open() {
        if (surface == null || !active || player != null) return;
        MediaPlayer next = new MediaPlayer();
        player = next;
        next.setOnErrorListener((source, what, extra) -> {
            failed(source);
            return true;
        });
        try (AssetFileDescriptor file = getResources().openRawResourceFd(R.raw.reef)) {
            if (file == null) throw new IOException("Reef asset is compressed");
            next.setDataSource(file.getFileDescriptor(), file.getStartOffset(), file.getLength());
            next.setSurface(surface);
            next.setLooping(true);
            next.setOnPreparedListener(source -> {
                if (source != player) return;
                try {
                    source.setVideoScalingMode(MediaPlayer.VIDEO_SCALING_MODE_SCALE_TO_FIT_WITH_CROPPING);
                    if (firstFrameMs > 0) {
                        source.setOnSeekCompleteListener(this::play);
                        source.seekTo(firstFrameMs);
                    } else {
                        play(source);
                    }
                } catch (RuntimeException e) {
                    failed(source);
                }
            });
            next.prepareAsync();
        } catch (IOException | RuntimeException e) {
            failed(next);
        }
    }

    private void play(MediaPlayer source) {
        if (source != player) return;
        try {
            source.setOnSeekCompleteListener(null);
            source.start();
        } catch (IllegalStateException e) {
            failed(source);
        }
    }

    private void failed(MediaPlayer source) {
        if (source != player) return;
        pause();
        Context context = getContext();
        if (context instanceof DreamService) {
            ((DreamService) context).finish();
        } else if (context instanceof Activity) {
            Toast.makeText(context, R.string.reef_failed, Toast.LENGTH_LONG).show();
            ((Activity) context).finish();
        }
    }

    private void close() {
        MediaPlayer old = player;
        player = null;
        if (old != null) old.release();
    }
}
