package com.EdS.LeanKeyboardF.addons.keyboards.intkeyboards;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import com.EdS.LeanKeyboardF.addons.keyboards.KeyboardInfo;
import com.EdS.LeanKeyboardF.R;

import java.util.ArrayList;
import java.util.List;

public class ResKeyboardInfo implements KeyboardInfo {
    private static boolean sNeedUpdate;
    private static final String DEFAULT_LAYOUTS_INITIALIZED = "defaultLayoutsInitialized";
    private boolean mEnabled;
    private String mLangCode;
    private String mLangName;
    private boolean mIsAzerty;
    private boolean mIsAbc;

    public static List<KeyboardInfo> getAllKeyboardInfos(Context ctx) {
        List<KeyboardInfo> result = new ArrayList<>();
        String[] langs = ctx.getResources().getStringArray(R.array.additional_languages);
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(ctx);
        boolean initializeDefaults = !preferences.getBoolean(DEFAULT_LAYOUTS_INITIALIZED, false);
        for (final String langPair : langs) {
            String[] pairs = langPair.split("\\|");
            final String langName = pairs[0];
            final String langCode = pairs[1];
            final boolean isAzerty = pairs.length >= 3 && "azerty".equals(pairs[2]);
            final boolean isAbc = pairs.length >= 3 && "abc".equals(pairs[2]);
            KeyboardInfo info = new ResKeyboardInfo();
            info.setLangName(langName);
            info.setLangCode(langCode);
            info.setIsAzerty(isAzerty);
            info.setIsAbc(isAbc);
            // On the first run, enable the standard English, Russian and Ukrainian layouts by default.
            // Existing explicitly enabled layouts are preserved.
            if (initializeDefaults && (("en_us".equals(langCode) && !isAzerty && !isAbc)
                    || ("ru".equals(langCode) && !isAzerty && !isAbc)\n                    || ("uk".equals(langCode) && !isAzerty && !isAbc))) {
                info.setEnabled(true);
            } else {
                syncWithPrefs(ctx, info);
            }
            result.add(info);
        }
        if (initializeDefaults) {
            for (KeyboardInfo info : result) {
                if (info.isEnabled()) {
                    updatePrefs(ctx, info);
                }
            }
            preferences.edit().putBoolean(DEFAULT_LAYOUTS_INITIALIZED, true).apply();
        }
        sNeedUpdate = false;
        return result;
    }

    public static void updateAllKeyboardInfos(Context ctx, List<KeyboardInfo> infos) {
        for (KeyboardInfo info : infos) {
            // update prefs
            updatePrefs(ctx, info);
        }
        sNeedUpdate = true;
    }

    private static void syncWithPrefs(Context ctx, KeyboardInfo info) {
        final SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(ctx);
        final String uniqueKey = info.toString();
        final String legacyKey = String.format("{Name: %s, Code: %s, IsAzerty: %b}",
                info.getLangName(), info.getLangCode(), info.isAzerty());
        final boolean defaultEnabled = false;
        final boolean kbdEnabled;
        if (sharedPreferences.contains(uniqueKey)) {
            kbdEnabled = sharedPreferences.getBoolean(uniqueKey, defaultEnabled);
        } else if (!info.isAbc() && sharedPreferences.contains(legacyKey)) {
            kbdEnabled = sharedPreferences.getBoolean(legacyKey, defaultEnabled);
        } else {
            kbdEnabled = defaultEnabled;
        }
        info.setEnabled(kbdEnabled);
    }

    private static void updatePrefs(Context ctx, KeyboardInfo info) {
        final SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(ctx);

        final SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(info.toString(), info.isEnabled());
        editor.apply();
    }

    public static boolean needUpdate() {
        return sNeedUpdate;
    }

    @Override
    public boolean isEnabled() {
        return mEnabled;
    }

    @Override
    public String getLangCode() {
        return mLangCode;
    }

    @Override
    public String getLangName() {
        return mLangName;
    }

    @Override
    public void setLangName(String langName) {
        mLangName = langName;
    }

    @Override
    public void setLangCode(String langCode) {
        mLangCode = langCode;
    }

    @Override
    public void setEnabled(boolean enabled) {
        mEnabled = enabled;
    }

    @Override
    public boolean isAzerty() {
        return mIsAzerty;
    }

    @Override
    public void setIsAzerty(boolean isAzerty) {
        mIsAzerty = isAzerty;
    }

    @Override
    public boolean isAbc() {
        return mIsAbc;
    }

    @Override
    public void setIsAbc(boolean isAbc) {
        mIsAbc = isAbc;
    }

    @NonNull
    @Override
    public String toString() {
        // Include IsAbc so standard and ABC variants do not overwrite each
        // other's enabled state. syncWithPrefs() migrates the old non-ABC key.
        return String.format("{Name: %s, Code: %s, IsAzerty: %b, IsAbc: %b}",
                mLangName, mLangCode, mIsAzerty, mIsAbc);
    }
}
