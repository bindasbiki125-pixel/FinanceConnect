package com.financeconnect.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private val blue = Color.rgb(21, 101, 192)
    private val dark = Color.rgb(25, 45, 75)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun showHome() {
        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setBackgroundColor(Color.rgb(245, 248, 255))

        val header = LinearLayout(this)
        header.orientation = LinearLayout.VERTICAL
        header.gravity = Gravity.CENTER
        header.setPadding(20, 45, 20, 35)
        header.setBackgroundColor(blue)

        val title = TextView(this)
        title.text = "FINANCE CONNECT"
        title.textSize = 27f
        title.setTextColor(Color.WHITE)
        title.setTypeface(null, Typeface.BOLD)
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "Your Finance, Our Connection"
        subtitle.textSize = 15f
        subtitle.setTextColor(Color.WHITE)
        subtitle.gravity = Gravity.CENTER

        header.addView(title)
        header.addView(subtitle)
        root.addView(header)

        val scroll = ScrollView(this)
        val content = LinearLayout(this)
        content.orientation = LinearLayout.VERTICAL
        content.setPadding(22, 25, 22, 25)

        val welcome = TextView(this)
        welcome.text = "Welcome!"
        welcome.textSize = 25f
        welcome.setTextColor(dark)
        welcome.setTypeface(null, Typeface.BOLD)
        welcome.gravity = Gravity.CENTER
        content.addView(welcome)

        val choose = TextView(this)
        choose.text = "Choose your account type"
        choose.textSize = 15f
        choose.setTextColor(Color.GRAY)
        choose.gravity = Gravity.CENTER
        choose.setPadding(0, 8, 0, 25)
        content.addView(choose)

        addLoginCard(content, "Customer Login",
            "Loan services and application tracking", "USER")

        addLoginCard(content, "Admin Login",
            "Complete application management", "ADMIN")

        addLoginCard(content, "Employee Login",
            "Customer entry and follow-up", "EMPLOYEE")

        addLoginCard(content, "Agent Login",
            "Lead entry and customer support", "AGENT")

        val register = TextView(this)
        register.text = "New Customer? Register Here"
        register.textSize = 16f
        register.setTextColor(blue)
        register.gravity = Gravity.CENTER
        register.setPadding(10, 25, 10, 20)
        content.addView(register)

        val language = TextView(this)
        language.text = "বাংলা  |  English"
        language.textSize = 15f
        language.setTextColor(dark)
        language.gravity = Gravity.CENTER
        content.addView(language)

        scroll.addView(content)
        root.addView(scroll)
        setContentView(root)
    }

    private fun addLoginCard(
        parent: LinearLayout,
        heading: String,
        description: String,
        role: String
    ) {
        val card = LinearLayout(this)
        card.orientation = LinearLayout.VERTICAL
        card.setPadding(20, 18, 20, 18)
        card.setBackgroundColor(Color.WHITE)
        card.elevation = 5f

        val title = TextView(this)
        title.text = heading
        title.textSize = 20f
        title.setTextColor(blue)
        title.setTypeface(null, Typeface.BOLD)

        val desc = TextView(this)
        desc.text = description
        desc.textSize = 13f
        desc.setTextColor(Color.DKGRAY)
        desc.setPadding(0, 5, 0, 12)

        val button = Button(this)
        button.text = "Continue"
        button.setBackgroundColor(blue)
        button.setTextColor(Color.WHITE)

        button.setOnClickListener {
            showLogin(role)
        }

        card.addView(title)
        card.addView(desc)
        card.addView(button)

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        params.bottomMargin = 18
        parent.addView(card, params)
    }

    private fun showLogin(role: String) {
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(25, 35, 25, 25)
        layout.setBackgroundColor(Color.rgb(245, 248, 255))

        val heading = TextView(this)
        heading.text = "$role LOGIN"
        heading.textSize = 26f
        heading.setTextColor(blue)
        heading.setTypeface(null, Typeface.BOLD)
        heading.gravity = Gravity.CENTER
        layout.addView(heading)

        val mobile = EditText(this)
        mobile.hint = "Mobile Number"
        mobile.inputType = 3
        layout.addView(mobile)

        val password = EditText(this)
        password.hint = "Password"
        password.inputType = 129
        layout.addView(password)

        val login = Button(this)
        login.text = "Login"
        login.setOnClickListener {
            Toast.makeText(
                this,
                "Login system will be connected next.",
                Toast.LENGTH_LONG
            ).show()
        }
        layout.addView(login)

        val back = Button(this)
        back.text = "Back to Home"
        back.setOnClickListener { showHome() }
        layout.addView(back)

        setContentView(layout)
    }
}
