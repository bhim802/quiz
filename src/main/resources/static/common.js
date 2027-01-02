/* common.js: kode yang dipakai bersama oleh index.html, soal.html, dan rekap.html */

// ====== Konfigurasi ======
// Kosong = API di server yang sama (file HTML ada di src/main/resources/static/).
// Kalau membuka HTML dari Live Server, isi 'http://localhost:8080' dan aktifkan CORS di backend.
const API_BASE = '';
const LESSON_SIZE = 5;             // 5 soal per quest, sesuai DataSeeder
const QUEST_TITLES = ['Function', 'Sejarah JavaScript', 'Perulangan']; // sementara, belum ada API quest
const TOPIC_LABEL = 'JavaScript';  // label di kartu soal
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

// Sementara: bagi semua soal (urut id) jadi quest per LESSON_SIZE soal.
async function loadLessons() {
    const questions = (await getQuestions()).sort((a, b) => a.id - b.id);
    const lessons = [];
    for (let i = 0; i < questions.length; i += LESSON_SIZE) {
        const n = lessons.length;
        lessons.push({ title: QUEST_TITLES[n] || 'Quest ' + (n + 1), questions: questions.slice(i, i + LESSON_SIZE) });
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

// ====== Hasil quest dan skor terbaik ======
const RESULT_KEY = 'codeblox_result';
const BEST_KEY = 'codeblox_best';

function loadBest() {
    try { return JSON.parse(localStorage.getItem(BEST_KEY)) || {}; } catch (e) { return {}; }
}
function saveResult(result) {
    try {
        sessionStorage.setItem(RESULT_KEY, JSON.stringify(result));
        const best = loadBest();
        best[result.lessonIdx] = Math.max(best[result.lessonIdx] || 0, result.correct);
        localStorage.setItem(BEST_KEY, JSON.stringify(best));
    } catch (e) { /* abaikan */ }
}
function readResult() {
    try { return JSON.parse(sessionStorage.getItem(RESULT_KEY)); } catch (e) { return null; }
}