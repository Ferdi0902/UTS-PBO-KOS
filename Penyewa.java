class Penyewa {
    private String nama;
    private double saldo;

    public Penyewa(String nama, double saldo) {
        this.nama = nama;
        this.saldo = saldo;
    }
    
    public String getNama() { return nama; }
    public double getSaldo() { return saldo; }
}

public class Main {
    public static void main(String[] args) {
        Penyewa penyewa1 = new Penyewa("Andi", 500000);
        System.out.println("Penyewa: " + penyewa1.getNama());
    }
}

// Tambahkan metode ini di dalam class Penyewa
public void bayarTagihan(double tagihan) {
    if (this.saldo >= tagihan) {
        this.saldo -= tagihan;
        System.out.println("Pembayaran berhasil! Sisa saldo: " + this.saldo);
    } else {
        System.out.println("Saldo tidak cukup!");
    }
}