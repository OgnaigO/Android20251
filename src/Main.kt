import kotlin.math.abs

// ===== LOP PHAN SO =====
class PhanSo(private var tu: Int, private var mau: Int) : Comparable<PhanSo> {

    init {
        require(mau != 0) { "Mau so khong duoc bang 0" }
        toiGian()
    }

    // Phuong thuc in phan so
    fun inPhanSo() = println(this.toString())

    // Phuong thuc toi gian va chuan hoa dau (mau duong)
    fun toiGian() {
        if (mau < 0) { tu = -tu; mau = -mau }
        val g = gcd(abs(tu), abs(mau))
        tu /= g
        mau /= g
    }

    // Phuong thuc so sanh: tra ve -1, 0, 1
    override fun compareTo(other: PhanSo): Int {
        val left = tu.toLong() * other.mau.toLong()
        val right = other.tu.toLong() * mau.toLong()
        return when {
            left < right -> -1
            left > right -> 1
            else -> 0
        }
    }
    fun soSanh(other: PhanSo): Int = compareTo(other)

    // Phuong thuc cong voi mot phan so khac (tra ve phan so moi)
    fun cong(other: PhanSo): PhanSo {
        val tuMoi = tu.toLong() * other.mau + other.tu.toLong() * mau
        val mauMoi = mau.toLong() * other.mau
        return PhanSo(tuMoi.toInt(), mauMoi.toInt())
    }

    override fun toString(): String = "$tu/$mau"

    private fun gcd(a: Int, b: Int): Int {
        var x = a; var y = b
        while (y != 0) { val r = x % y; x = y; y = r }
        return if (x == 0) 1 else x
    }

    companion object {
        // Phuong thuc nhap phan so tu ban phim
        // Yeu cau: dung readln().toInt(); neu tu==0 hoac mau==0 thi nhap lai
        fun nhap(): PhanSo {
            while (true) {
                val tu = readInt("  Nhap tu so : ")
                val mau = readInt("  Nhap mau so (khac 0): ")
                if (tu == 0 || mau == 0) {
                    println("    Loi: Mau dang bang 0. Nhap lai!\n")
                    continue
                }
                return PhanSo(tu, mau)
            }
        }
    }
}

// ===== HAM Tien ich =====
fun readInt(prompt: String): Int {
    while (true) {
        print(prompt)
        try {
            // Dung dung theo yeu cau: readln().toInt()
            return readln().trim().toInt()
        } catch (_: Exception) {
            println("    Loi: hay nhap SO NGUYEN hop le!")
        }
    }
}

fun inMang(ds: List<PhanSo>) {
    if (ds.isEmpty()) println("(mang rong)") else println(ds.joinToString(", "))
}

// ===== CHUONG TRINH CHINH (dung thu tu de bai) =====
fun main() {
    println("=== CHUONG TRINH LAM VIEC VOI MANG PHAN SO ===")

    // 1) Nhap 1 mang phan so tu ban phim
    val n = run {
        var k: Int
        while (true) {
            k = readInt("Nhap so luong phan so (n > 0): ")
            if (k > 0) break
            println("  Loi: n phai > 0!")
        }
        k
    }

    val arr = ArrayList<PhanSo>(n)
    println("\n-- Nhap $n phan so --")
    for (i in 1..n) {
        println("Phan so thu $i:")
        arr.add(PhanSo.nhap())
    }

    // 2) In ra mang phan so vua nhap
    println("\n[2] Mang phan so vua nhap:")
    inMang(arr)

    // 3) Toi gian cac phan tu va in ket qua
    arr.forEach { it.toiGian() }
    println("\n[3] Mang sau khi toi gian:")
    inMang(arr)

    // 4) Tinh tong cac phan so va in ket qua
    var tong = arr[0]
    for (i in 1 until arr.size) tong = tong.cong(arr[i])
    print("\n[4] Tong tat ca phan so: ")
    tong.inPhanSo()

    // 5) Tim phan so co gia tri lon nhat va in ket qua
    val maxPs = arr.maxOrNull()!!
    print("[5] Phan so lon nhat: ")
    maxPs.inPhanSo()

    // 6) Sap xep mang theo thu tu giam dan va in ra ket qua
    val giamDan = arr.sortedDescending()
    println("\n[6] Mang sap xep giam dan:")
    inMang(giamDan)

    println("\n=== KET THUC ===")
}
