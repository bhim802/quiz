/* common.js: kode yang dipakai bersama oleh index.html, soal.html, dan rekap.html */

// ====== Konfigurasi ======
// Kosong = API di server yang sama (file HTML ada di src/main/resources/static/).
// Kalau membuka HTML dari Live Server, isi 'http://localhost:8080' dan aktifkan CORS di backend.
const API_BASE = '';
const LESSON_SIZE = 10;            // soal per lesson (sementara, sampai ada model Lesson di backend)
const TOPIC_LABEL = 'Java Basic';  // label di kartu soal (sementara, backend belum punya topik)
const XP_PER_CORRECT = 10;         // sementara dihitung di frontend

const $ = (s) => document.querySelector(s);
const pad = (n) => String(n).padStart(2, '0');

// ====== API: semua pemanggilan ke backend ada di sini ======
async function api(path, options = {}) {
    const res = await fetch(API_BASE + path, {
        headers: { 'Content-Type': 'application/json' },
        ...options
    });
    let body = null;
    try { body = await res.json(); } catch (e) { /* respons tanpa JSON */ }
    if (!res.ok) {
        throw new Error((body && (body.message || body.error)) || 'Permintaan gagal (kode ' + res.status + ')');
    }
    return body;
}
const getQuestions = () => api('/api/questions');
const postAnswer = (id, option) =>
    api('/api/questions/' + id + '/answer', { method: 'POST', body: JSON.stringify({ selectedOption: option }) });

// Sementara: bagi semua soal jadi lesson per LESSON_SIZE soal.
// Nanti ganti dengan GET /api/lessons saat Fase 3 selesai.
async function loadLessons() {
    const questions = await getQuestions();
    const lessons = [];
    for (let i = 0; i < questions.length; i += LESSON_SIZE) {
        lessons.push({ title: 'Lesson ' + (lessons.length + 1), questions: questions.slice(i, i + LESSON_SIZE) });
    }
    return lessons;
}

// Pesan error + tombol "Coba Lagi" di dalam elemen container
function showLoadError(container, err) {
    container.innerHTML = '';
    const box = document.createElement('div');
    box.className = 'notice';
    const p = document.createElement('p');
    p.textContent = 'Soal tidak bisa dimuat. Pastikan backend berjalan (gradlew bootRun) dan alamat API benar. Detail: ' + err.message;
    const retry = document.createElement('button');
    retry.className = 'cta';
    retry.textContent = 'Coba Lagi';
    retry.onclick = () => location.reload();
    box.append(p, retry);
    container.append(box);
}

// ====== Data pemain (DUMMY, disimpan di browser lewat localStorage) ======
// Login dan progres per user baru dikerjakan di Fase 4.
// Untuk mengulang dari awal: jalankan localStorage.removeItem('codeblox_player') di Console browser.
const PLAYER_KEY = 'codeblox_player';
const DEFAULT_PLAYER = { name: 'Adika Sigma', level: 67, xp: 1250, xpMax: 1500 };

function loadPlayer() {
    try {
        const raw = localStorage.getItem(PLAYER_KEY);
        if (raw) return { ...DEFAULT_PLAYER, ...JSON.parse(raw) };
    } catch (e) { /* storage tidak tersedia */ }
    return { ...DEFAULT_PLAYER };
}
function savePlayer(p) {
    try { localStorage.setItem(PLAYER_KEY, JSON.stringify(p)); } catch (e) { /* abaikan */ }
}
function renderPlayer(p) {
    $('#p-name').textContent = p.name;
    $('#p-level').textContent = 'Lv : ' + p.level;
    $('#p-fill').style.width = Math.min(100, (p.xp / p.xpMax) * 100) + '%';
    $('#p-xp').textContent = p.xp.toLocaleString('id-ID') + ' / ' + p.xpMax.toLocaleString('id-ID') + ' XP';
}
function gainXp(p, amount) {
    p.xp += amount;
    while (p.xp >= p.xpMax) { p.xp -= p.xpMax; p.level++; }
    savePlayer(p);
    renderPlayer(p);
}

// ====== Hasil lesson: dikirim dari soal.html ke rekap.html lewat sessionStorage ======
const RESULT_KEY = 'codeblox_result';

function saveResult(result) {
    try { sessionStorage.setItem(RESULT_KEY, JSON.stringify(result)); } catch (e) { /* abaikan */ }
}
function readResult() {
    try { return JSON.parse(sessionStorage.getItem(RESULT_KEY)); } catch (e) { return null; }
}