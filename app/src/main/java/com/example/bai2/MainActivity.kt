package com.example.bai2

import android.os.Bundle
import android.widget.TextView
import androidx.activity.ComponentActivity

// ======================
// LỚP TRỪU TƯỢNG
// ======================

abstract class Dwelling(
    private var residents: Int
) {

    abstract val buildingMaterial: String

    abstract val capacity: Int

    fun hasRoom(): Boolean {
        return residents < capacity
    }

    abstract fun floorArea(): Double
}


// ======================
// NHÀ HÌNH VUÔNG
// ======================

class SquareCabin(
    residents: Int,
    val length: Double
) : Dwelling(residents) {

    override val buildingMaterial = "Gỗ"

    override val capacity = 6

    override fun floorArea(): Double {
        return length * length
    }
}


// ======================
// NHÀ HÌNH TRÒN
// ======================

open class RoundHut(
    residents: Int,
    val radius: Double
) : Dwelling(residents) {

    override val buildingMaterial = "Rơm"

    override val capacity = 4

    override fun floorArea(): Double {
        return Math.PI * radius * radius
    }
}


// ======================
// THÁP TRÒN
// ======================

class RoundTower(
    residents: Int,
    radius: Double,
    val floors: Int = 2
) : RoundHut(residents, radius) {

    override val capacity = 4 * floors

    override fun floorArea(): Double {
        return super.floorArea() * floors
    }
}


// ======================
// MAIN ACTIVITY
// ======================

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        // Tạo object

        val squareCabin = SquareCabin(4, 50.0)

        val roundHut = RoundHut(3, 10.0)

        val roundTower = RoundTower(4, 15.5)

        // Nội dung hiển thị

        val text = """

======== NHÀ HÌNH VUÔNG ========

Sức chứa: ${squareCabin.capacity}

Vật liệu: ${squareCabin.buildingMaterial}

Còn phòng: ${squareCabin.hasRoom()}

Diện tích: ${squareCabin.floorArea()}


======== NHÀ HÌNH TRÒN ========

Sức chứa: ${roundHut.capacity}

Vật liệu: ${roundHut.buildingMaterial}

Còn phòng: ${roundHut.hasRoom()}

Diện tích: ${roundHut.floorArea()}


======== THÁP TRÒN ========

Sức chứa: ${roundTower.capacity}

Vật liệu: ${roundTower.buildingMaterial}

Còn phòng: ${roundTower.hasRoom()}

Diện tích: ${roundTower.floorArea()}

        """.trimIndent()

        // Hiển thị lên màn hình

        val textView = TextView(this)

        textView.text = text

        textView.textSize = 18f

        setContentView(textView)
    }
}