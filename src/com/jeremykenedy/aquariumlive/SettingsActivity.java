package com.jeremykenedy.aquariumlive;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.preference.PreferenceFragment;
import android.preference.PreferenceGroup;
import android.preference.SwitchPreference;

/** Options screen, opened from the app tile or the system screensaver settings. */
public final class SettingsActivity extends Activity {

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        if (state == null) {
            getFragmentManager().beginTransaction().replace(android.R.id.content, new Options()).commit();
        }
    }

    public static final class Options extends PreferenceFragment {
        @Override
        public void onCreate(Bundle state) {
            super.onCreate(state);
            wire();
        }

        private void wire() {
            setPreferenceScreen(null);
            addPreferencesFromResource(R.xml.settings);
            SwitchPreference mode = (SwitchPreference) findPreference(Config.FILMED);
            if (mode.isChecked()) {
                for (String key : new String[] {"cat_scene", "cat_fish", "cat_sea_life", Config.SURPRISE}) {
                    getPreferenceScreen().removePreference(findPreference(key));
                }
                PreferenceGroup display = (PreferenceGroup) findPreference("cat_display");
                display.removePreference(findPreference(Config.RESOLUTION));
                display.removePreference(findPreference(Config.FPS));
            } else {
                getPreferenceScreen().removePreference(findPreference(Config.OPENING));
                getPreferenceScreen().removePreference(findPreference("credits"));
            }
            mode.setOnPreferenceClickListener(p -> {
                wire();
                return true;
            });
            findPreference("preview").setOnPreferenceClickListener(p -> {
                startActivity(new Intent(getActivity(), PreviewActivity.class));
                return true;
            });
            findPreference("reset").setOnPreferenceClickListener(p -> {
                getPreferenceManager().getSharedPreferences().edit().clear().apply();
                wire();
                return true;
            });
        }
    }
}
