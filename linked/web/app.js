const params = new URLSearchParams(window.location.search);
const task = params.get("task") || "demo";
const knownTasks = new Map([
  ["demo", "Demo action"],
]);

const heading = document.getElementById("heading");
const details = document.getElementById("details");
const openApp = document.getElementById("open-app");

if (!knownTasks.has(task)) {
  heading.textContent = "Unknown action";
  details.textContent = "This link requested an action that Linked does not recognize. Nothing will run.";
  openApp.hidden = true;
} else {
  details.textContent = `This link requests “${knownTasks.get(task)}” in the Linked Android app. The app will show the details and ask you to confirm. Nothing executes silently.`;
  openApp.href = `/action?task=${encodeURIComponent(task)}`;
}
