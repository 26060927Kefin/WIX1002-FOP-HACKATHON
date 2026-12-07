const button = document.getElementById("testButton");
const result = document.getElementById("result");

button.addEventListener("click", async function () {

    result.textContent = "Connecting...";

    try {

        const response = await fetch(
            "http://127.0.0.1:8080/health"
        );

        if (!response.ok) {
            throw new Error("Connection failed");
        }

        const message = await response.text();

        result.textContent = message;
        result.style.color = "green";

    } catch (error) {

        result.textContent =
            "Connection failed. Is Java running?";

        result.style.color = "red";
    }
});