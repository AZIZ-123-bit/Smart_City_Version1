async function showTickets() {
  var list = await call("GET", "/api/reservations");
  var html = "";
  for (var i = 0; i < list.length; i++) {
    var r = list[i];
    html += '<div class="card"><span class="type">' + esc(r.status) + "</span><h3>" + esc(r.title) + "</h3>" +
      "<p>" + esc(r.date) + " - " + esc(r.place) + '</p><p class="small">' + r.quantity + " ticket(s) - code " + esc(r.code) + "</p>";
    if (r.status === "CONFIRMED") {
      html += '<button class="red" onclick="cancelTicket(\'' + r._id + '\')">Cancel</button>';
    }
    html += "</div>";
  }
  if (list.length === 0) {
    html = '<p class="empty">You have no reservations yet.</p>';
  }
  document.getElementById("list").innerHTML = html;
}
async function cancelTicket(id) {
  try {
    await call("DELETE", "/api/reservations/" + id);
    showMessage("Reservation cancelled.", "ok");
  } catch (error) {
    showMessage(error.message, "error");
  }
  showTickets();
}
async function init() {
  await start();
  if (!user) {
    window.location = "login.html";
    return;
  }
  showTickets();
}
init();
