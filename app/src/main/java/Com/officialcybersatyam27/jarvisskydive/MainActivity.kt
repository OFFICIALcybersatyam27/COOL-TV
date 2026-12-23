package com.officialcybersatyam27.jarvisskydive

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.KeyEvent
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : Activity() {
    private lateinit var root: LinearLayout
    private lateinit var appRow: LinearLayout
    private val blue = Color.rgb(128, 195, 255)
    private val textColor = Color.rgb(235, 244, 255)
    private val muted = Color.rgb(153, 176, 205)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.decorView.systemUiVisibility = (View.SYSTEM_UI_FLAG_FULLSCREEN or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY)
        buildHome()
    }

    private fun buildHome() {
        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(54), dp(32), dp(54), dp(24))
            background = GradientDrawable(GradientDrawable.Orientation.TL_BR,
                intArrayOf(Color.rgb(5, 13, 29), Color.rgb(13, 28, 56), Color.rgb(31, 24, 68)))
        }

        val header = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL }
        val brand = TextView(this).apply {
            text = "JARVIS  /  SKYDIVE"
            setTextColor(textColor); textSize = 25f; typeface = Typeface.create("sans-serif-medium", Typeface.BOLD)
        }
        val spacer = View(this)
        val clock = TextView(this).apply {
            setTextColor(muted); textSize = 16f; text = SimpleDateFormat("EEE, d MMM   •   h:mm a", Locale.getDefault()).format(Date())
        }
        header.addView(brand); header.addView(spacer, LinearLayout.LayoutParams(0, 1, 1f)); header.addView(clock)
        root.addView(header)

        val hero = TextView(this).apply {
            text = "A calmer space for everything you watch.\n\nChoose an app to begin."
            setTextColor(textColor); textSize = 29f; typeface = Typeface.create("sans-serif-light", Typeface.NORMAL)
            setPadding(dp(4), dp(52), 0, dp(34))
        }
        root.addView(hero)

        val label = TextView(this).apply { text = "YOUR APPS"; setTextColor(blue); textSize = 13f; letterSpacing = 0.18f; setPadding(0, dp(4), 0, dp(14)) }
        root.addView(label)
        val scroll = ScrollView(this).apply { isHorizontalScrollBarEnabled = false; isFocusable = false }
        appRow = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL }
        scroll.addView(appRow)
        root.addView(scroll, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(142)))

        val footer = TextView(this).apply {
            text = "SKYDIVE   •   REMOTE-READY INTERFACE\nCreated by OFFICIAL_cyber_satyam27"
            setTextColor(muted); textSize = 12f; setLineSpacing(dp(5).toFloat(), 1f); setPadding(0, dp(28), 0, 0)
        }
        root.addView(footer)
        setContentView(root)
        loadApps()
    }

    private fun loadApps() {
        appRow.removeAllViews()
        val intent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LEANBACK_LAUNCHER)
        val leanback = packageManager.queryIntentActivities(intent, 0)
        val candidates = if (leanback.isNotEmpty()) leanback else packageManager.queryIntentActivities(
            Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER), 0)
        val unique = candidates.distinctBy { it.activityInfo.packageName }
            .filter { it.activityInfo.packageName != packageName }
            .sortedBy { it.loadLabel(packageManager).toString().lowercase(Locale.getDefault()) }

        if (unique.isEmpty()) {
            appRow.addView(makeTile("No launchable apps", "Check app visibility"))
            return
        }
        unique.take(18).forEach { info ->
            val title = info.loadLabel(packageManager).toString()
            val tile = makeTile(title, "OPEN")
            tile.setOnClickListener {
                val launch = packageManager.getLaunchIntentForPackage(info.activityInfo.packageName)
                if (launch != null) startActivity(launch)
                else Toast.makeText(this, "This app does not expose a launch action.", Toast.LENGTH_SHORT).show()
            }
            tile.setOnFocusChangeListener { v, focused ->
                v.scaleX = if (focused) 1.06f else 1f
                v.scaleY = if (focused) 1.06f else 1f
                v.alpha = if (focused) 1f else 0.88f
            }
            appRow.addView(tile)
        }
        appRow.getChildAt(0)?.requestFocus()
    }

    private fun makeTile(title: String, sub: String): TextView = TextView(this).apply {
        text = "$title\n\n$sub"
        setTextColor(textColor); textSize = 17f; gravity = Gravity.CENTER_VERTICAL
        typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
        setPadding(dp(18), dp(12), dp(18), dp(12))
        background = GradientDrawable().apply {
            setColor(Color.argb(185, 29, 48, 79)); cornerRadius = dp(17).toFloat()
            setStroke(dp(1), Color.argb(110, 142, 196, 255))
        }
        isFocusable = true; isFocusableInTouchMode = true
        foreground = null
        layoutParams = LinearLayout.LayoutParams(dp(205), dp(116)).apply { rightMargin = dp(14) }
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        if (keyCode == KeyEvent.KEYCODE_MENU) {
            Toast.makeText(this, "JARVIS SKYDIVE TV • Created by OFFICIAL_cyber_satyam27", Toast.LENGTH_LONG).show()
            return true
        }
        return super.onKeyDown(keyCode, event)
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
