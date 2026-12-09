async function showJobs() {
  var word = document.getElementById("search").value;
  var jobs = await call("GET", "/api/jobs?q=" + encodeURIComponent(word));
  var html = "";
  for (var i = 0; i < jobs.length; i++) {
    var j = jobs[i];
    html += '<div class="card"><span class="type">' + esc(j.field) + "</span><h3>" + esc(j.title) + "</h3>" +
      "<p>" + esc(j.employer) + '</p><p class="small">Apply before ' + esc(j.closingDate) + "</p>";
    if (user && user.role === "ADMIN") {
      html += '<button class="red" onclick="removeJob(\'' + j._id + '\')">Delete</button>';
    }
    html += "</div>";
  }
  if (jobs.length === 0) {
    html = '<p class="empty">No jobs found.</p>';
  }
  document.getElementById("list").innerHTML = html;
}
async function removeJob(id) {
  await call("DELETE", "/api/jobs/" + id);
  showJobs();
}
async function init() {
  await start();
  showJobs();
}
init();
