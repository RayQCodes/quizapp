let questions = [];
let currentIndex = 0;
let score = 0;
const topic = localStorage.getItem("topic");

fetchData();

async function fetchData() {
    try {
        const response = await fetch(`http://ec2-52-91-39-124.compute-1.amazonaws.com:8080/api/questions/${topic}`);
        if (!response.ok) throw new Error("failed to fetch");
        questions = await response.json();
        displayQuestions(questions[currentIndex]);
    } catch (error) {
        console.log("error getting questions");
    }
}

function displayQuestions(question) {
    document.getElementById("question-number").textContent = `Question ${currentIndex + 1} of ${questions.length}`;
    document.getElementById("question-text").textContent = question.questionText;

    const optionsContainer = document.getElementById("options");
    optionsContainer.innerHTML = "";

    for (let index = 0; index < question.options.length; index++) {
        const btn = document.createElement("button");
        btn.textContent = question.options[index];
        btn.className = "option-btn";
        btn.onclick = () => {
            document.querySelectorAll('.option-btn').forEach(b => {
                b.classList.remove('selected');
                b.disabled = true;
            });
            btn.classList.add('selected');
            submitAnswer(question.id, question.options[index]);
        };
        optionsContainer.appendChild(btn);
    }

    document.getElementById("next-btn").onclick = () => {
        currentIndex++;
        if (currentIndex < questions.length) {
            displayQuestions(questions[currentIndex]);
        } else {
            localStorage.setItem("score", score);
            window.location.href = "results.html";
        }
    }
}

async function submitAnswer(questionId, selectedAnswer) {
    try {
        const response = await fetch(`http://ec2-52-91-39-124.compute-1.amazonaws.com:8080/api/answer`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ id: questionId, selectedAnswer: selectedAnswer })
        });
        const data = await response.json();
        if (data.correct) score++;
    } catch (error) {
        console.log("error submitting answer");
    }
}