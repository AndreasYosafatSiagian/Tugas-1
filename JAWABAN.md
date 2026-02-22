# Jawaban Week 4 Lab

## Latihan 1

### Eksperimen 1: @Controller vs @RestController
Buka /test/view  → Apa yang muncul?   Yang muncul itu halaman web biasa (HTML), isinya tulisan “Ini dari @Controller”. Jadi tampilannya seperti halaman normal karena dia ambil dari file template.
Buka /test/text  → Apa yang muncul?   Yang muncul cuma tulisan langsung di browser, tanpa tampilan halaman HTML. Jadi cuma teks saja
Apa perbedaannya?                      Kalau /test/view dia menampilkan halaman dari file HTML (template).
Kalau /test/text dia tidak pakai template, tapi langsung menampilkan isi tulisannya saja.

### Eksperimen 2: Template Tidak Ada
Apakah berhasil?           [Ya/Tidak] Tidak
HTTP Status code:          500 (Internal Server Error)
Error message:             Whitelabel Error Page / Error resolving template product/halaman-tidak-ada (template tidak ditemukan)

### Eksperimen 3: @RequestParam vs @PathVariable
/greet	___  Selamat Pagi, Mahasiswa!
/greet?name=Budi	___ Selamat Pagi, Budi!
/greet?name=Budi&waktu=Siang	___ Selamat Siang, Budi!
/greet/Ani	___ Halo, Ani!
/greet/Ani/detail	___ Halo, Ani!
/greet/Ani/detail?lang=EN	___ Hello, Ani!

### Pertanyaan Refleksi
- URL mana yang pakai `@RequestParam`? Yang pakai @RequestParam itu yang ada tanda tanya ? di belakang URL, misalnya:
  /greet, /greet?name=Budi, dan /greet?name=Budi&waktu=Siang.
  Soalnya datanya diambil dari query string.
- URL mana yang pakai `@PathVariable`? Yang pakai @PathVariable itu yang namanya langsung ada di dalam URL, misalnya:
  /greet/Ani.
- URL mana yang pakai keduanya? Yang pakai dua-duanya itu:
  /greet/Ani/detail?lang=EN,
  karena namanya ambil dari URL (PathVariable), dan lang=EN ambil dari query parameter (RequestParam).

  ## Jawaban Pertanyaan Refleksi
- 1️ Apa beda @Controller dan @RestController?
  Kalau gampangnya:
  @Controller itu dipakai kalau kita mau nampilin halaman HTML.
  @RestController itu dipakai kalau kita mau kirim data langsung (biasanya JSON).
  Contoh di lab ini kita pakai @Controller karena kita mau buka halaman kayak /products terus keluar tampilan HTML.
  Kalau misalnya bikin API buat mobile app, baru biasanya pakai @RestController.
- 2️ Kenapa template product/list.html dipakai 3 endpoint?
  Karena lebih hemat dan rapi.
  Daripada bikin 3 file HTML yang isinya hampir sama, mending pakai satu template tapi datanya beda-beda.
  Keuntungannya:
  Kode lebih sedikit
  Gampang di-maintain
  Kalau mau ubah tampilan, cukup ubah satu file
  Jadi lebih efisien dan nggak ribet.
- 3️ Kenapa Controller inject ProductService, bukan langsung akses ArrayList?
  Biar tugasnya jelas.
  Controller itu tugasnya:
  ➡ nerima request
  ➡ kirim data ke view
  Service itu tugasnya:
  ➡ ngurus data / logika bisnis
  Kalau Controller langsung ngurus data juga, nanti kodenya jadi berantakan dan susah dikembangkan.
  Intinya biar rapi dan sesuai konsep MVC.
- 4️ Apa beda model.addAttribute("products", products) dengan return products langsung?
  Kalau pakai:
  model.addAttribute(...)
  Artinya kita kirim data ke HTML supaya bisa ditampilkan.
- Kalau langsung:
  return products;
  Itu biasanya di @RestController, dan datanya dikirim sebagai JSON, bukan HTML.
  Jadi bedanya:
  Yang satu buat tampilan web
  Yang satu buat API/data
- 5️ Kalau buka /products/abc apa yang terjadi?
  Bakalan error.
  Karena di controller kita tulis:
  @PathVariable Long id
  Artinya ID harus angka (Long).
  Kalau isi "abc", Spring nggak bisa ubah jadi angka, jadi muncul error 400 (Bad Request).
- 6️ Kenapa pakai @RequestMapping("/products") di level class?
  Supaya nggak nulis /products berulang-ulang di setiap method.
  Kalau nggak pakai itu, kita harus tulis:
  @GetMapping("/products")
  @GetMapping("/products/{id}")
  @GetMapping("/products/category/{category}")
  Capek dan nggak rapi.
  Dengan @RequestMapping("/products"), cukup tulis sekali di atas, jadi lebih bersih.
- 7️ Kata "Model" muncul di beberapa tempat, bedanya apa?
  Ada beberapa arti:
  1️ Model di parameter method controller
  Itu wadah buat kirim data ke HTML.
  2️ Folder model/
  Itu tempat class data, misalnya Product.
  3 Class Product
  Itu representasi data produk (punya id, name, price, dll).
  Jadi walaupun namanya sama-sama "Model", konteksnya beda:
  Ada yang buat kirim data ke view
  Ada yang buat struktur data

## Latihan 2

### Eksperimen 1: Fragment Tidak Ada
Apakah error?              [Ya/Tidak] IYA
Error message:             An error happened during template parsing atau ada tulisan Error resolving fragment: "navbar-yang-salah". Pokoknya muncul halaman putih Whitelabel Error Page.

### Eksperimen 2: Static Resource
Jalankan dan buka halaman. Apakah CSS masih ter-load?
CSS masih bekerja?         [Ya/Tidak] YA
Sekarang coba path yang salah:
Apakah halaman error?      [Ya/Tidak] TIDAK (Halamannya tetep kebuka, nggak muncul error page warna putih kayak pas fragment tadi).
Apakah CSS diterapkan?     [Ya/Tidak] TIDAK (Tampilannya jadi berantakan atau balik ke HTML polos, soalnya browser nggak bisa nemuin file CSS-nya).

### Pertanyaan Refleksi
1. Keuntungan pakai Thymeleaf Fragment buat navbar dan footer? 
   ### Jawaban :
   Biar gak repot, sih. Jadi kita cuma perlu bikin satu file aja buat navbar sama footer, terus tinggal dipanggil di halaman lain. Keuntungannya, kalau nanti ada perubahan (misal mau ganti nama menu), kita cukup ubah di satu file fragment itu aja, otomatis semua halaman ikut berubah. Jadi kodenya lebih rapi dan gak perlu copy-paste berulang kali di setiap file HTML.
2. Apa bedanya file di static/ dan templates/? Kenapa CSS ada di static/ bukan templates/?
   ### Jawaban :
   Kalau templates/ itu isinya file HTML yang sifatnya dinamis (bisa berubah isinya tergantung data dari Controller), makanya diproses dulu sama Thymeleaf. Nah, kalau static/ itu isinya file yang sifatnya "tetap" dan gak butuh diproses sama server, kayak CSS, gambar, atau JavaScript. CSS ditaruh di static/ karena browser butuh baca file itu langsung apa adanya buat ngatur tampilan, gak perlu diolah lagi lewat mesin Thymeleaf.
3. Apa yang dimaksud dengan th:replace dan bagaimana bedanya dengan th:insert?
   ### Jawaban
   Dua-duanya buat manggil fragment, tapi beda hasilnya pas kita cek di inspect element:
th:replace: Dia bakal gantiin tag penampungnya sama isi fragment-nya. Jadi tag yang kita tulis di halaman utama bakal "ilang" dan diganti total sama isi dari file fragment.
th:insert: Kalau ini, dia bakal masukin isi fragment ke dalam tag penampungnya. Jadi tag aslinya tetap ada, tapi di dalamnya baru ada isi fragment.
Biasanya kita pakai th:replace biar struktur HTML-nya lebih bersih dan gak dobel-dobel tag-nya.
4. Kenapa kita pakai @{} untuk URL di Thymeleaf, bukan langsung tulis path?
   ### Jawaban :
   Supaya jalurnya (path) otomatis jadi fleksibel. Kalau kita pakai @{/}, Thymeleaf bakal otomatis nyesuaiin jalurnya sama context path aplikasi kita. Jadi kalau nanti aplikasinya dipindah-pindah atau di-deploy ke server, kita gak perlu pusing benerin link satu-satu karena Thymeleaf udah yang ngurusin biar link-nya gak mati/error.
5. Perhatikan bahwa ProductController inject ProductService melalui Constructor Injection (konsep dari Week 3). Apa jadinya kalau Controller tidak pakai DI dan langsung new ProductService() di dalam Controller?
   ### Jawaban
   Kalau kita pakai new ProductService() langsung di dalam Controller, jadinya tight coupling (ketergantungan banget). Efeknya, kodenya jadi susah dites (susah pakai Mocking) dan kalau ada perubahan di ProductService, kita harus ubah manual di setiap Controller yang pakai. Pakai DI itu jauh lebih bagus karena Controller tinggal "minta" aja lewat constructor, urusan cara bikin objeknya biar Spring Boot yang urusin. Jadi kodenya lebih gampang dikelola dan lebih profesional.