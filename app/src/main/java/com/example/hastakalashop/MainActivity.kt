package com.example.hastakalashop

import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    var totalIncome = 0
    var totalItems = 0

    var redBags = 0
    var blueBags = 0
    var keychains = 0

    lateinit var dashboardText: TextView
    lateinit var analyticsText: TextView
    lateinit var stockAlertText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scrollView = ScrollView(this)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER_HORIZONTAL
        layout.setPadding(40, 40, 40, 40)
        layout.setBackgroundColor(Color.parseColor("#FFF8E7"))

        // TITLE

        val title = TextView(this)
        title.text = "Hasta-Kala Shop"
        title.textSize = 30f
        title.setTextColor(Color.parseColor("#BF360C"))
        title.gravity = Gravity.CENTER
        layout.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "AI Micro Sales Analytics"
        subtitle.textSize = 18f
        subtitle.setPadding(0, 10, 0, 40)
        layout.addView(subtitle)

        // PRODUCT NAME

        val productInput = EditText(this)
        productInput.hint = "Product Name"
        layout.addView(productInput)

        // COLOR

        val colorInput = EditText(this)
        colorInput.hint = "Color (Red / Blue / Keychain)"
        layout.addView(colorInput)

        // QUANTITY

        val quantityInput = EditText(this)
        quantityInput.hint = "Quantity"
        layout.addView(quantityInput)

        // PRICE

        val priceInput = EditText(this)
        priceInput.hint = "Price"
        layout.addView(priceInput)

        // SAVE BUTTON

        val saveBtn = Button(this)
        saveBtn.text = "Save Sale"
        saveBtn.setBackgroundColor(Color.parseColor("#FB8C00"))
        saveBtn.setTextColor(Color.WHITE)
        layout.addView(saveBtn)

        // RESET BUTTON

        val resetBtn = Button(this)
        resetBtn.text = "Reset Analytics"
        resetBtn.setBackgroundColor(Color.parseColor("#D32F2F"))
        resetBtn.setTextColor(Color.WHITE)
        layout.addView(resetBtn)

        // DASHBOARD TITLE

        val dashboardTitle = TextView(this)
        dashboardTitle.text = "\nBusiness Dashboard"
        dashboardTitle.textSize = 24f
        dashboardTitle.setTextColor(Color.BLACK)
        layout.addView(dashboardTitle)

        // DASHBOARD TEXT

        dashboardText = TextView(this)
        dashboardText.textSize = 18f
        dashboardText.setPadding(0, 20, 0, 20)
        layout.addView(dashboardText)

        // ANALYTICS TITLE

        val analyticsTitle = TextView(this)
        analyticsTitle.text = "\nSales Analytics"
        analyticsTitle.textSize = 24f
        analyticsTitle.setTextColor(Color.BLACK)
        layout.addView(analyticsTitle)

        // ANALYTICS TEXT

        analyticsText = TextView(this)
        analyticsText.textSize = 18f
        analyticsText.setPadding(0, 20, 0, 20)
        layout.addView(analyticsText)

        // STOCK ALERT TITLE

        val stockTitle = TextView(this)
        stockTitle.text = "\nStock Alert"
        stockTitle.textSize = 24f
        stockTitle.setTextColor(Color.BLACK)
        layout.addView(stockTitle)

        // STOCK ALERT TEXT

        stockAlertText = TextView(this)
        stockAlertText.textSize = 18f
        stockAlertText.setTextColor(Color.RED)
        stockAlertText.setPadding(0, 20, 0, 20)
        layout.addView(stockAlertText)

        // SAVE BUTTON FUNCTION

        saveBtn.setOnClickListener {

            val product = productInput.text.toString()
            val color = colorInput.text.toString()
            val quantity = quantityInput.text.toString()
            val price = priceInput.text.toString()

            if (
                product.isEmpty() ||
                color.isEmpty() ||
                quantity.isEmpty() ||
                price.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Please Fill All Fields",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val qty = quantity.toInt()
                val prc = price.toInt()

                val income = qty * prc

                totalIncome += income
                totalItems += qty

                when (color.lowercase()) {

                    "red" -> redBags += qty

                    "blue" -> blueBags += qty

                    else -> keychains += qty
                }

                updateDashboard()

                Toast.makeText(
                    this,
                    "Sale Saved Successfully",
                    Toast.LENGTH_SHORT
                ).show()

                productInput.text.clear()
                colorInput.text.clear()
                quantityInput.text.clear()
                priceInput.text.clear()
            }
        }

        // RESET FUNCTION

        resetBtn.setOnClickListener {

            totalIncome = 0
            totalItems = 0

            redBags = 0
            blueBags = 0
            keychains = 0

            updateDashboard()

            Toast.makeText(
                this,
                "Analytics Reset Complete",
                Toast.LENGTH_SHORT
            ).show()
        }

        scrollView.addView(layout)

        setContentView(scrollView)

        updateDashboard()
    }

    fun updateDashboard() {

        val bestSeller =
            when {
                redBags > blueBags && redBags > keychains -> "Red Bags"
                blueBags > redBags && blueBags > keychains -> "Blue Bags"
                else -> "Keychains"
            }

        dashboardText.text =
            "Total Income : ₹$totalIncome\n\n" +
                    "Items Sold : $totalItems\n\n" +
                    "Best Seller : $bestSeller"

        val total = redBags + blueBags + keychains

        if (total > 0) {

            val redPercent = (redBags * 100) / total
            val bluePercent = (blueBags * 100) / total
            val keychainPercent = (keychains * 100) / total

            analyticsText.text =
                "Red Bags : $redPercent%\n\n" +
                        "Blue Bags : $bluePercent%\n\n" +
                        "Keychains : $keychainPercent%"
        }

        // STOCK ALERT

        stockAlertText.text =
            when {
                redBags >= 10 -> "⚠ Red Bags Stock Running Low"
                blueBags >= 10 -> "⚠ Blue Bags Stock Running Low"
                keychains >= 10 -> "⚠ Keychains Stock Running Low"
                else -> "Stock Levels Normal"
            }
    }
}