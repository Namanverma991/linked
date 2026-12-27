// Keeps the task parameter limited to a known demo identifier.
const params = new URLSearchParams(window.location.search);
const task = params.get("task") === "demo" ? "demo" : "demo";
const openApp = document.getElementById("open-app");
openApp.href = `https://YOUR_DOMAIN/action?task=${encodeURIComponent(task)}`;
