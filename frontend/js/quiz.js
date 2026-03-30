const params = new URLSearchParams(location.search);
const quizSetId = params.get("id");
const quizTitle = params.get("title");

let questions = [], current = 0, score = 0, answered = false;

document.addEventListener("DOMContentLoaded", async () => {
  document.getElementById("quizTitle").textContent = decodeURIComponent(quizTitle || "퀴즈");
  questions = await fetchQuestions(quizSetId);
  if (questions.length === 0) { document.getElementById("quizCard").innerHTML = "<p>문제가 없습니다.</p>"; return; }
  showQuestion();
  document.getElementById("answerInput").addEventListener("keydown", e => {
    if (e.key === "Enter" && !answered) submitAnswer();
  });
});

function showQuestion() {
  answered = false;
  const q = questions[current];
  document.getElementById("quizCard").classList.remove("hidden");
  document.getElementById("finishScreen").classList.add("hidden");
  document.getElementById("questionText").textContent = `Q${current + 1}. ${q.questionText}`;
  document.getElementById("hintText").textContent = q.hint ? `💡 힌트: ${q.hint}` : "";
  document.getElementById("answerInput").value = "";
  document.getElementById("answerInput").disabled = false;
  document.getElementById("submitBtn").disabled = false;
  document.getElementById("resultBox").className = "result-box hidden";
  document.getElementById("nextBtn").classList.add("hidden");
  updateProgress();
  document.getElementById("answerInput").focus();
}

function updateProgress() {
  const pct = (current / questions.length) * 100;
  document.getElementById("progressFill").style.width = pct + "%";
  document.getElementById("progressText").textContent = `${current} / ${questions.length}`;
}

async function submitAnswer() {
  if (answered) return;
  const userAnswer = document.getElementById("answerInput").value.trim();
  if (!userAnswer) return;
  answered = true;
  document.getElementById("answerInput").disabled = true;
  document.getElementById("submitBtn").disabled = true;
  const result = await submitAnswerApi(questions[current].id, userAnswer);
  const box = document.getElementById("resultBox");
  box.classList.remove("hidden", "correct", "wrong");
  if (result.correct) { score++; box.classList.add("correct"); box.textContent = result.message; }
  else { box.classList.add("wrong"); box.textContent = `${result.message} 정답: ${result.correctAnswer}`; }
  document.getElementById("nextBtn").classList.remove("hidden");
}

function nextQuestion() {
  current++;
  if (current >= questions.length) showFinish();
  else showQuestion();
}

function showFinish() {
  document.getElementById("quizCard").classList.add("hidden");
  document.getElementById("finishScreen").classList.remove("hidden");
  document.getElementById("scoreText").textContent = `${questions.length}문제 중 ${score}개 정답! (${Math.round(score/questions.length*100)}%)`;
  document.getElementById("progressFill").style.width = "100%";
  document.getElementById("progressText").textContent = `${questions.length} / ${questions.length}`;
}

function restartQuiz() { current = 0; score = 0; showQuestion(); }
