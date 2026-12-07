package com.EdS.LeanKeyboardF.fragments.settings;

import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.InputType;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.leanback.widget.GuidanceStylist.Guidance;

import com.EdS.LeanKeyboardF.R;
import com.EdS.LeanKeyboardF.utils.LeanKeyPreferences;

public class KbAccentFragment extends BaseSettingsFragment {
    private static final String[][] PALETTE = {
            {"Бирюзовый", "#30C6B4"},
            {"Синий", "#448AFF"},
            {"Голубой", "#03A9F4"},
            {"Фиолетовый", "#AB47BC"},
            {"Розовый", "#EC407A"},
            {"Красный", "#EF5350"},
            {"Оранжевый", "#FF9800"},
            {"Зелёный", "#66BB6A"},
            {"Жёлтый", "#FBC02D"},
            {"Белый", "#FFFFFF"}
    };

    private LeanKeyPreferences prefs;

    @Override
    public void onAttach(android.content.Context context) {
        super.onAttach(context);
        prefs = LeanKeyPreferences.instance(context);

        for (String[] color : PALETTE) {
            final String value = color[1];
            String label = "●  " + color[0];
            SpannableString coloredLabel = new SpannableString(label);
            coloredLabel.setSpan(new ForegroundColorSpan(Color.parseColor(value)), 0, 1, 0);
            String description = color == PALETTE[0]
                    ? getString(R.string.accent_color_limit_desc) : null;
            addRadioAction(coloredLabel, description,
                    () -> value.equalsIgnoreCase(prefs.getCustomAccentColor()),
                    checked -> {
                        if (checked) {
                            prefs.setCustomAccentColor(value);
                            refreshActions();
                        }
                    });
        }

        addInfoAction(getString(R.string.accent_color_limit_title),\n                getString(R.string.accent_color_limit_desc));\n\n        addNextAction(R.string.accent_custom_hex, this::showHexDialog);
        addNextAction(R.string.accent_reset, () -> {
            prefs.setCustomAccentColor(null);
            refreshActions();
        });
    }

    @NonNull
    @Override
    public Guidance onCreateGuidance(Bundle savedInstanceState) {
        Drawable icon = ContextCompat.getDrawable(requireContext(), R.drawable.ic_launcher);
        return new Guidance(getString(R.string.accent_color),
                getString(R.string.accent_color_desc), "", icon);
    }

    private void showHexDialog() {
        EditText input = new EditText(requireContext());
        input.setSingleLine(true);
        input.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS);
        input.setHint(R.string.accent_hex_hint);
        String current = prefs.getCustomAccentColor();
        if (current != null) input.setText(current);
        input.setSelection(input.length());
        int pad = (int) (24 * getResources().getDisplayMetrics().density);
        input.setPadding(pad, pad / 2, pad, pad / 2);

        new AlertDialog.Builder(requireContext())
                .setTitle(R.string.accent_hex_title)
                .setView(input)
                .setNegativeButton(android.R.string.cancel, null)
                .setPositiveButton(android.R.string.ok, (dialog, which) -> {
                    String value = input.getText().toString().trim();
                    if (!value.startsWith("#")) value = "#" + value;
                    try {
                        if (!value.matches("#([0-9a-fA-F]{6}|[0-9a-fA-F]{8})")) {
                            throw new IllegalArgumentException("Invalid hex");
                        }
                        Color.parseColor(value);
                        prefs.setCustomAccentColor(value.toUpperCase(java.util.Locale.ROOT));
                        refreshActions();
                    } catch (IllegalArgumentException e) {
                        Toast.makeText(requireContext(), R.string.accent_hex_invalid, Toast.LENGTH_LONG).show();
                        showHexDialog();
                    }
                })
                .show();
    }
}
