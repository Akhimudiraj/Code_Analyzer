async function analyzeCode() {
    const code = document.getElementById("code").value;
    const language = document.getElementById("language").value;
    const resultBox = document.getElementById("result");

    if (!code.trim()) {
        alert("Please paste some code!");
        return;
    }

    resultBox.textContent = "Analyzing... ⏳";

    try {
        const response = await fetch("http://localhost:8080/api/analyze", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                language: language,
                code: code
            })
        });

        const data = await response.text();
        resultBox.textContent = data;

    } catch (error) {
        resultBox.textContent = "❌ Error connecting to server";
        console.error(error);
    }
}
