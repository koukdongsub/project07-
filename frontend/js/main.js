document.addEventListener("DOMContentLoaded", () => {
  loadQuizSets("all");
  document.querySelectorAll(".cat-btn").forEach(btn => {
    btn.addEventListener("click", () => {
      document.querySelectorAll(".cat-btn").forEach(b => b.classList.remove("active"));
      btn.classList.add("active");
      loadQuizSets(btn.dataset.cat);
    });
  });
});

async function loadQuizSets(category) {
  const list = document.getElementById("quizList");
  list.innerHTML = "<p style='color:#666;padding:20px'>불러오는 중...</p>";
  try {
    const sets = await fetchQuizSets(category);
    if (sets.length === 0) { list.innerHTML = "<p style='color:#666;padding:20px'>퀴즈가 없습니다.</p>"; return; }
    list.innerHTML = sets.map(s => `
      <div class="quiz-card-item" onclick="location.href='quiz.html?id=${s.id}&title=${encodeURIComponent(s.title)}'">
        <div class="quiz-thumb">${s.thumbnail || "❓"}</div>
        <h3>${s.title}</h3>
        <p>${s.description}</p>
        <div class="quiz-meta">
          <span class="tag">${s.category}</span>
          <span class="tag">${s.questionCount}문제</span>
          <span class="tag">주관식</span>
        </div>
      </div>
    `).join("");
  } catch(e) {
    list.innerHTML = "<p style='color:#e74c3c;padding:20px'>서버 연결 실패. 백엔드가 실행 중인지 확인하세요.</p>";
  }
}
