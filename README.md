NAMA : Azizah Nurul Indah Amriani
NIM : F1D02310004

Tugas Mobile 4 - Student Directory App

## Deskripsi Project
Aplikasi Student Directory adalah aplikasi Android yang mengimplementasikan ketiga metode penyimpanan data dalam satu project:
1. SharedPreferences - Untuk autentikasi login dan fitur Remember Me
2. Room Database - Untuk CRUD data mahasiswa
3. Internal Storage - Untuk menyimpan catatan per mahasiswa

## Fitur Utama

### 1. Autentikasi (SharedPreferences)
- Halaman login dengan validasi username dan password
- Fitur Remember Me - jika dicentang, user tidak perlu login ulang saat membuka app
- Tombol Logout yang menghapus session
- Username minimal 3 karakter, password minimal 4 karakter

### 2. Data Mahasiswa - CRUD (Room Database)
- Create: Form tambah mahasiswa baru (nama, NIM, prodi) dengan validasi input tidak boleh kosong
- Read: Daftar mahasiswa ditampilkan di RecyclerView
- Delete: Hapus data dengan konfirmasi AlertDialog
- Search: Pencarian berdasarkan nama atau NIM secara real-time

### 3. Catatan per Mahasiswa (Internal Storage)
- Di halaman detail mahasiswa, tersedia area untuk menulis catatan
- Catatan disimpan ke file dan otomatis dimuat saat halaman detail dibuka
- File catatan dihapus saat mahasiswa dihapus

### 4. Navigasi
- 4 halaman: MainActivity (entry point), Login, Daftar Mahasiswa, Detail Mahasiswa
- Back button di halaman detail
- Parent activity relationship di AndroidManifest

## Struktur Project
```
app/src/main/java/com/example/studentcontactapp/
├── MainActivity.kt                    
├── LoginActivity.kt                   
├── StudentListActivity.kt            
├── StudentDetailActivity.kt         
├── SharedPreferencesHelper.kt     
├── InternalStorageHelper.kt        
├── adapter/
│   └── StudentAdapter.kt       
└── data/
    ├── Student.kt                  
    ├── StudentDao.kt              
    ├── AppDatabase.kt               
    └── StudentRepository.kt        
```

Screenshot :
![alt text](image.png)
![alt text](image-1.png)
![alt text](image-2.png)
![alt text](image-3.png)
