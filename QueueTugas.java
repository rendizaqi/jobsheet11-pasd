public class QueueTugas {
    NodeTugas front, rear;
    int size, max;

    public QueueTugas(int max) {
        this.max = max;
        this.size = 0;
        this.front = this.rear = null;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == max;
    }

    public void enqueue(MahasiswaTugas mhs) {
        if (isFull()) {
            System.out.println("Antrian sudah penuh!");
            return;
        }
        NodeTugas newNode = new NodeTugas(mhs);
        if (isEmpty()) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
        System.out.println(mhs.nama + " berhasil masuk antrian.");
    }

    public void dequeue() {
        if (isEmpty()) {
            System.out.println("Antrian kosong!");
            return;
        }
        MahasiswaTugas mhs = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        System.out.println("Memanggil antrian: " + mhs.nama);
    }

    public void peek() {
        if (!isEmpty()) {
            System.out.println("Antrian terdepan: " + front.data);
        } else {
            System.out.println("Antrian kosong.");
        }
    }

    public void peekRear() {
        if (!isEmpty()) {
            System.out.println("Antrian terakhir: " + rear.data);
        } else {
            System.out.println("Antrian kosong.");
        }
    }

    public void clear() {
        front = rear = null;
        size = 0;
        System.out.println("Antrian telah dikosongkan.");
    }

    public void displayCount() {
        System.out.println("Jumlah mahasiswa dalam antrian: " + size);
    }
}