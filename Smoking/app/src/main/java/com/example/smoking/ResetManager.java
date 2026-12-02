package com.example.smoking;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.Toast;

public class ResetManager {

    private static final String PREF_NAME =
            MainActivity.PREFS_NAME;

    public static void showResetDialog(Activity activity) {

        String[] options = {
                "금연 시작 시간만 초기화",
                "처음부터 다시 설정"
        };

        new AlertDialog.Builder(activity)
                .setTitle("초기화")
                .setItems(options, (dialog, which) -> {
                    if (which == 0) {
                        resetStartTime(activity);
                    } else {
                        resetAllData(activity);
                    }
                })
                .setNegativeButton("취소", null)
                .show();
    }

    private static void resetStartTime(Activity activity) {

        SharedPreferences prefs =
                activity.getSharedPreferences(
                        PREF_NAME,
                        Activity.MODE_PRIVATE
                );

        prefs.edit()
                .putLong(
                        MainActivity.KEY_QUIT_START_TIME,
                        System.currentTimeMillis()
                )
                .putBoolean(
                        MainActivity.KEY_IS_STARTED,
                        true
                )
                .apply();

        Toast.makeText(
                activity,
                "금연 시작 시간이 초기화되었습니다.",
                Toast.LENGTH_SHORT
        ).show();

        activity.recreate();
    }

    private static void resetAllData(Activity activity) {

        SharedPreferences prefs =
                activity.getSharedPreferences(
                        PREF_NAME,
                        Activity.MODE_PRIVATE
                );

        prefs.edit().clear().apply();

        Toast.makeText(
                activity,
                "모든 정보가 초기화되었습니다.",
                Toast.LENGTH_SHORT
        ).show();

        Intent intent = new Intent(
                activity,
                MainActivity.class
        );

        intent.setFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK
                        | Intent.FLAG_ACTIVITY_CLEAR_TASK
        );

        activity.startActivity(intent);
    }
}
