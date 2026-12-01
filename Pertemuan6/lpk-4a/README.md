# LKP 4A — RESTful API Sederhana dengan Express

# LKP 4A — RESTful API Sederhana dengan Express

**Nama:** Ifan Mukhamad Juniawan  
**NIM:** 240511062  
**Program Studi:** Teknik Informatika - Universitas Muhammadiyah Cirebon  
**Mata Kuliah:** Pemrograman Berbasis Platform (Pertemuan 6)



Proyek praktikum Pertemuan 6 mata kuliah Pemrograman Berbasis Platform.

## Cara menjalankan

```bash
npm install
npm run dev        # mode development (nodemon)
# atau
npm start          # node server.js
```

Server berjalan di http://localhost:3000

## Dokumentasi Endpoint

Base URL: `http://localhost:3000`

| Method | Endpoint | Deskripsi | Status sukses |
|--------|----------|-----------|---------------|
| GET | `/api/items` | Ambil semua item | 200 |
| GET | `/api/items/:id` | Ambil satu item berdasarkan id | 200 |
| POST | `/api/items` | Tambah item baru | 201 |
| PUT | `/api/items/:id` | Update item (nama dan/atau harga) | 200 |
| DELETE | `/api/items/:id` | Hapus item | 200 |

### Contoh request/response

**GET semua item**

```bash
curl http://localhost:3000/api/items
```

**GET item by id**

```bash
curl http://localhost:3000/api/items/1
```

**POST item baru**

```bash
curl -X POST http://localhost:3000/api/items \
  -H "Content-Type: application/json" \
  -d '{"nama": "Keyboard", "harga": 300000}'
```

Body wajib memuat `nama` (string) dan `harga` (angka). Jika kosong, server
mengembalikan status **400** dengan pesan `nama dan harga wajib diisi`.

**PUT update item**

```bash
curl -X PUT http://localhost:3000/api/items/1 \
  -H "Content-Type: application/json" \
  -d '{"harga": 7500000}'
```

Field yang tidak dikirim tidak akan diubah. Id tidak ditemukan mengembalikan **404**.

**DELETE item**

```bash
curl -X DELETE http://localhost:3000/api/items/2
```

## Catatan

Data disimpan in-memory (array di server), sehingga data akan kembali ke
kondisi awal (Laptop dan Mouse) setiap kali server di-restart. Penyimpanan
permanen dibahas pada praktikum Pertemuan 7 (MongoDB).
