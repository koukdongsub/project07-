const API_BASE = "http://localhost:8081/api";

async function fetchQuizSets(category = null) {
  const url = category && category !== "all"
    ? `${API_BASE}/quizsets/category/${encodeURIComponent(category)}`
    : `${API_BASE}/quizsets`;
  const res = await fetch(url);
  return res.json();
}

async function fetchQuestions(quizSetId) {
  const res = await fetch(`${API_BASE}/quizsets/${quizSetId}/questions`);
  return res.json();
}

async function submitAnswerApi(questionId, userAnswer) {
  const res = await fetch(`${API_BASE}/answer`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ questionId, userAnswer })
  });
  return res.json();
}
