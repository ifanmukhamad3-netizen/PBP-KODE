# LKP 4B — Integrasi API dengan MongoDB Atlas

Proyek praktikum Pertemuan 7 mata kuliah Pemrograman Berbasis Platform.
Express + Mongoose terhubung ke database MongoDB.

## Konfigurasi MongoDB Atlas

1. Daftar di https://www.mongodb.com/cloud/atlas (gratis, cluster M0).
2. Buat cluster Free Tier (M0).
3. Buat database user dan password (Database Access).
4. Whitelist IP: Network Access → Add IP Address → `0.0.0.0/0` (untuk development).
5. Salin connection string, contoh:
   `mongodb+srv://<user>:<pass>@cluster.mongodb.net/pbp_db`

Alternatif tanpa Atlas: install MongoDB Community Server di komputer sendiri
(opsi Lokal), lalu gunakan connection string `mongodb://localhost:27017/pbp_db`.

## Setup .env

Salin `.env.example` menjadi `.env`, lalu isi connection string dan password
Anda sendiri:

```bash
cp .env.example .env
```

```
MONGODB_URI=mongodb+srv://user:pass@cluster.mongodb.net/pbp_db
PORT=3000
```

File `.env` sudah masuk `.gitignore` dan TIDAK ikut di-commit karena
berisi kredensial database.

## Cara menjalankan

```bash
npm install
npm run dev        # mode development (nodemon)
# atau
npm start
```

Jika koneksi berhasil akan muncul:

```
✅ MongoDB terhubung
🚀 Server: http://localhost:3000
```

## Struktur Project

```
lpk-4b/
├── .env              # kredensial (tidak di-commit)
├── .env.example      # contoh format konfigurasi
├── .gitignore
├── package.json
├── server.js
├── models/
│   └── Item.js       # schema & model Mongoose
└── routes/
    └── items.js      # router CRUD /api/items
```

## Endpoint

Base URL: `http://localhost:3000/api/items`

| Method | Endpoint | Deskripsi | Status sukses |
|--------|----------|-----------|---------------|
| GET | `/` | Ambil semua item (sort terbaru) | 200 |
| GET | `/:id` | Ambil item by _id | 200 |
| POST | `/` | Tambah item (validasi schema) | 201 |
| PUT | `/:id` | Update item (runValidators) | 200 |
| DELETE | `/:id` | Hapus item | 200 |

Contoh: `curl -X POST http://localhost:3000/api/items -H "Content-Type: application/json" -d '{"nama": "Laptop", "harga": 8000000, "kategori": "elektronik"}'`

## Catatan

- `_id` dihasilkan otomatis oleh MongoDB.
- `createdAt` dan `updatedAt` otomatis ditambahkan Mongoose (timestamps).
- Data tersimpan permanen di database; tetap ada walau server di-restart.
- Validasi schema: `nama` wajib diisi, `harga` tidak boleh negatif,
  `kategori` default `umum`.
